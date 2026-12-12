const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_student_1";
const BOB_UID = "bob_student_2";
const ADMIN_UID = "admin_bootstrap_1";
const ADMIN_EMAIL = "goluvishwakarma384@gmail.com";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function pastDate(msOffset = 2000) {
  return new Date(Date.now() - msOffset);
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

// 1. Unauthenticated access denied everywhere
test("Unauthenticated users are blocked from all collections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("chapters").where("published", "==", true).get());
  await assertFails(unauthDb.collection("questions").where("published", "==", true).get());
  await assertFails(unauthDb.collection("examScores").where("published", "==", true).get());
});

// 2. User profiles: owner create/update, cross-user PII isolation, role escalation blocked
test("User profile lifecycle, PII isolation, and role escalation prevention", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, {
    email: "alice@example.com",
    email_verified: true,
  }).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID, {
    email: "bob@example.com",
    email_verified: true,
  }).firestore();

  const created = pastDate(5000);

  // Student cannot self-assign admin role
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      email: "alice@example.com",
      role: "admin",
      targetExam: "MP_GROUP_5",
      dailyMcqGoal: 50,
      dailyStudyMinutes: 60,
      streakDays: 1,
      completedChapterIds: [],
      createdAt: created,
      updatedAt: created,
    })
  );

  // Valid student profile creation succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice Verma",
      email: "alice@example.com",
      role: "student",
      targetExam: "MP_GROUP_5",
      dailyMcqGoal: 50,
      dailyStudyMinutes: 60,
      streakDays: 1,
      lastStudyDate: "2026-12-10",
      completedChapterIds: ["biochem_carbs"],
      totalMcqsAnswered: 0,
      totalMcqsCorrect: 0,
      reminderEnabled: true,
      reminderTime: "08:00",
      createdAt: created,
      updatedAt: created,
    })
  );

  // Valid partial update of study target and completed chapters succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyMcqGoal: 100,
      completedChapterIds: ["biochem_carbs", "heme_cbc"],
      updatedAt: pastDate(1000),
    })
  );

  // Owner cannot escalate own role on update
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      role: "admin",
      updatedAt: pastDate(1000),
    })
  );

  // Owner cannot mutate createdAt or inject ghost field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: pastDate(500),
      updatedAt: pastDate(500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      ghostField: true,
      updatedAt: pastDate(500),
    })
  );

  // Cross-user PII read & write blocked
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      displayName: "Hacked",
      updatedAt: pastDate(500),
    })
  );
});

// 3. User-scoped subcollections: bookmarks, wrongAnswers, flashcardProgress, testAttempts, timetable
test("User subcollections allow owner CRUD and isolate other users", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = pastDate(2000);

  // Bookmark
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("bm_1").set({
      userId: ALICE_UID,
      itemId: "q_001",
      itemType: "mcq",
      subjectId: "hematology",
      titleEn: "Normal Hb range in adult male",
      titleHi: "वयस्क पुरुष में सामान्य हीमोग्लोबिन स्तर",
      createdAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("bookmarks").get()
  );

  // Wrong answer notebook
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("wrongAnswers").doc("q_001").set({
      userId: ALICE_UID,
      questionId: "q_001",
      subjectId: "hematology",
      chapterId: "heme_cbc",
      questionEn: "Which anticoagulant is preferred for CBC?",
      questionHi: "CBC के लिए कौन सा एंटीकोआगुलेंट उपयुक्त है?",
      selectedIndex: 1,
      correctIndex: 0,
      wrongCount: 1,
      mastered: false,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("wrongAnswers").doc("q_001").update({
      mastered: true,
      updatedAt: pastDate(500),
    })
  );

  // Flashcard progress (spaced repetition)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("flashcardProgress").doc("fc_1").set({
      userId: ALICE_UID,
      cardId: "fc_1",
      status: "known",
      repetitions: 1,
      intervalDays: 3,
      easeFactor: 2.5,
      nextReviewEpochMs: Date.now() + 86400000,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Test attempt
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("testAttempts").doc("att_1").set({
      userId: ALICE_UID,
      examCode: "MP_GROUP_5",
      mode: "mock",
      totalQuestions: 20,
      attempted: 18,
      correct: 15,
      wrong: 3,
      score: 14.25,
      maxScore: 20,
      accuracyPercent: 83.3,
      negativeMarking: 0.25,
      durationSec: 600,
      subjectAccuracy: { hematology: 90, biochemistry: 75 },
      createdAt: now,
    })
  );

  // Timetable slot
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("timetable").doc("slot_1").set({
      userId: ALICE_UID,
      dayOfWeek: "Monday",
      timeSlot: "07:00 - 08:30",
      subjectId: "clinical_biochemistry",
      topicTitle: "LFT & KFT Normal Ranges",
      completed: false,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("timetable").doc("slot_1").update({
      completed: true,
      updatedAt: pastDate(500),
    })
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("timetable").doc("slot_1").get()
  );
});

// 4. Shared content collections: Admin write + Email spoofing guard + Student published-only queries
test("Admin RBAC, email verification guard, and student published-only queries", async () => {
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: true,
  }).firestore();
  const spoofedAdminDb = testEnv.authenticatedContext("spoof_uid", {
    email: ADMIN_EMAIL,
    email_verified: false,
  }).firestore();
  const studentDb = testEnv.authenticatedContext(ALICE_UID, {
    email: "alice@example.com",
    email_verified: true,
  }).firestore();

  const now = pastDate(2000);
  const questionPayload = {
    subjectId: "hematology",
    chapterId: "heme_cbc",
    examCode: "MP_GROUP_5",
    examYear: 2023,
    verificationStatus: "memory_based",
    sourceLabel: "Student Recall Bank",
    difficulty: "moderate",
    questionEn: "Which anticoagulant is preferred for CBC estimation?",
    questionHi: "CBC जांच के लिए कौन सा एंटीकोआगुलेंट सर्वोत्तम है?",
    optionsEn: ["EDTA", "Sodium Fluoride", "Heparin", "Double Oxalate"],
    optionsHi: ["EDTA", "सोडियम फ्लोराइड", "हेपरिन", "डबल ऑक्सालेट"],
    correctIndex: 0,
    explanationEn: "K2/K3 EDTA preserves cellular morphology best.",
    explanationHi: "K2/K3 EDTA रक्त कोशिकाओं की आकृति को सुरक्षित रखता है।",
    optionNotesEn: ["Correct", "For glucose", "For ABG", "Causes shrinkage"],
    published: true,
    createdBy: ADMIN_UID,
    createdAt: now,
    updatedAt: now,
  };

  // Spoofed unverified email admin is rejected!
  await assertFails(
    spoofedAdminDb.collection("questions").doc("q_spoof").set({
      ...questionPayload,
      createdBy: "spoof_uid",
    })
  );

  // Regular student cannot create questions
  await assertFails(
    studentDb.collection("questions").doc("q_student").set({
      ...questionPayload,
      createdBy: ALICE_UID,
    })
  );

  // Verified bootstrap admin can create published and unpublished questions
  await assertSucceeds(
    adminDb.collection("questions").doc("q_pub").set(questionPayload)
  );
  await assertSucceeds(
    adminDb.collection("questions").doc("q_draft").set({
      ...questionPayload,
      published: false,
    })
  );

  // Future timestamp rejected
  await assertFails(
    adminDb.collection("questions").doc("q_future").set({
      ...questionPayload,
      createdAt: new Date(Date.now() + 60000),
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Student filtered query (published == true) succeeds
  await assertSucceeds(
    studentDb.collection("questions").where("published", "==", true).get()
  );

  // Student unfiltered list query fails (rules are not filters)
  await assertFails(studentDb.collection("questions").get());

  // Student cannot get unpublished draft directly
  await assertFails(studentDb.collection("questions").doc("q_draft").get());

  // Bootstrap admin can list all questions & users
  await assertSucceeds(adminDb.collection("questions").get());
  await assertSucceeds(adminDb.collection("users").get());
});

// 5. Exam scores for real peer rank/percentile
test("Exam scores allow owner create and published list query", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = pastDate(2000);

  await assertSucceeds(
    aliceDb.collection("examScores").doc("score_1").set({
      userId: ALICE_UID,
      examCode: "AIIMS_CRE",
      score: 76.5,
      maxScore: 100,
      accuracyPercent: 82.0,
      published: true,
      createdAt: now,
    })
  );

  // Cannot forge another user's score
  await assertFails(
    bobDb.collection("examScores").doc("score_fake").set({
      userId: ALICE_UID,
      examCode: "AIIMS_CRE",
      score: 99,
      maxScore: 100,
      accuracyPercent: 99,
      published: true,
      createdAt: now,
    })
  );

  // Filtered published peer score query succeeds
  await assertSucceeds(
    bobDb
      .collection("examScores")
      .where("published", "==", true)
      .where("examCode", "==", "AIIMS_CRE")
      .get()
  );

  // Unfiltered query rejected
  await assertFails(bobDb.collection("examScores").get());
});

// 6. Scalable Syllabus Hierarchy: /subjects, /chapters, and /chapters/{chapterId}/topics
test("Syllabus hierarchy supports admin CRUD and published-only student queries", async () => {
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: true,
  }).firestore();
  const studentDb = testEnv.authenticatedContext(ALICE_UID, {
    email: "alice@example.com",
    email_verified: true,
  }).firestore();
  const now = pastDate(2000);

  // Admin creates subject
  await assertSucceeds(
    adminDb.collection("subjects").doc("clinical_biochemistry").set({
      nameEn: "Clinical Biochemistry",
      nameHi: "क्लिनिकल बायोकेमिस्ट्री",
      category: "Core MLT",
      weightageHint: "High Weightage",
      iconName: "science",
      orderIndex: 1,
      examCodes: ["MP_GROUP_5", "AIIMS_CRE", "RRB_LAB_TECH"],
      syllabusScope: "common_mlt",
      verificationStatus: "unverified_standard",
      sourceName: "Standard DMLT/BMLT Curriculum",
      examYear: 2025,
      published: true,
      createdBy: ADMIN_UID,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Student cannot create subject
  await assertFails(
    studentDb.collection("subjects").doc("fake_subj").set({
      nameEn: "Fake",
      nameHi: "नकली",
      category: "Core MLT",
      published: true,
      createdBy: ALICE_UID,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Admin creates expanded chapter with peripheral smear findings & structured tables
  await assertSucceeds(
    adminDb.collection("chapters").doc("heme_08_iron_deficiency").set({
      subjectId: "hematology",
      unitName: "Unit 2: Erythrocytes, Hemoglobin & Anemias",
      orderIndex: 8,
      titleEn: "Iron Metabolism and Iron Deficiency Anemia",
      titleHi: "आयरन चयापचय एवं आयरन की कमी से होने वाला एनीमिया",
      summaryEn: "Iron absorption, transferrin transport, ferritin storage, and stages of iron deficiency anemia.",
      summaryHi: "आयरन अवशोषण, ट्रांसफेरिन परिवहन, फेरिटिन संग्रहण और आयरन की कमी से एनीमिया के चरण।",
      principleEn: "Decreased body iron stores impair heme synthesis leading to microcytic hypochromic erythropoiesis.",
      principleHi: "शरीर में आयरन की कमी से हीम संश्लेषण बाधित होता है और माइक्रोसाइटिक हाइपोक्रोमिक एनीमिया होता है।",
      procedureEn: "Perform CBC, peripheral smear, serum iron, TIBC, transferrin saturation, and serum ferritin.",
      procedureHi: "CBC, पेरिफेरल स्मीयर, सीरम आयरन, TIBC और सीरम फेरिटिन की जांच करें।",
      normalRanges: ["Serum Ferritin (Male)|30-400 ng/mL|Best indicator of body iron stores"],
      tableHeaders: ["Parameter", "IDA", "Thalassemia Trait"],
      tableRows: ["RDW|Increased (>14.5%)|Normal (<14.5%)"],
      flowchartSteps: ["Iron Depletion", "Iron-Deficient Erythropoiesis", "Microcytic Hypochromic Anemia"],
      peripheralSmearEn: "Microcytic hypochromic RBCs with anisopoikilocytosis, pencil cells (elliptocytes), and target cells.",
      peripheralSmearHi: "माइक्रोसाइटिक हाइपोक्रोमिक RBC, पेंसिल कोशिकाएं और टारगेट कोशिकाएं।",
      highYieldPointsEn: ["Serum ferritin is the earliest and most sensitive indicator of iron deficiency."],
      highYieldPointsHi: ["सीरम फेरिटिन आयरन की कमी का सबसे संवेदनशील सूचक है।"],
      revisionNotesEn: ["Mentzer Index > 13 favors IDA; < 13 favors Thalassemia trait."],
      revisionNotesHi: ["मेंट्ज़र इंडेक्स > 13 = IDA।"],
      examCodes: ["MP_GROUP_5", "AIIMS_CRE", "RRB_LAB_TECH", "ESIC_MLT", "NHM_STATE"],
      syllabusScope: "common_mlt",
      verificationStatus: "unverified_standard",
      sourceName: "Standard DMLT/BMLT Curriculum",
      sourceYear: 2025,
      published: true,
      createdBy: ADMIN_UID,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Admin updates chapter while preserving createdBy/createdAt
  await assertSucceeds(
    adminDb.collection("chapters").doc("heme_08_iron_deficiency").update({
      peripheralSmearEn: "Microcytic hypochromic RBCs with pencil cells, target cells, and reactive thrombocytosis.",
      updatedAt: pastDate(500),
    })
  );

  // Admin creates nested topic with subtopics under chapter
  await assertSucceeds(
    adminDb
      .collection("chapters")
      .doc("heme_08_iron_deficiency")
      .collection("topics")
      .doc("topic_ida_stages")
      .set({
        chapterId: "heme_08_iron_deficiency",
        orderIndex: 1,
        titleEn: "Stages of Iron Deficiency",
        titleHi: "आयरन की कमी के चरण",
        summaryEn: "Iron depletion, iron-deficient erythropoiesis, and overt microcytic anemia.",
        summaryHi: "आयरन की कमी के तीन चरण।",
        subtopics: ["Stage 1|चरण 1|Decreased serum ferritin, absent marrow iron|सीरम फेरिटिन में कमी"],
        published: true,
        createdBy: ADMIN_UID,
        createdAt: now,
        updatedAt: now,
      })
  );

  // Student reads published subjects, chapters, and nested topics
  await assertSucceeds(studentDb.collection("subjects").where("published", "==", true).get());
  await assertSucceeds(studentDb.collection("chapters").where("published", "==", true).get());
  await assertSucceeds(
    studentDb
      .collection("chapters")
      .doc("heme_08_iron_deficiency")
      .collection("topics")
      .where("published", "==", true)
      .get()
  );

  // Student cannot write topics
  await assertFails(
    studentDb
      .collection("chapters")
      .doc("heme_08_iron_deficiency")
      .collection("topics")
      .doc("topic_hack")
      .set({
        chapterId: "heme_08_iron_deficiency",
        titleEn: "Hack",
        titleHi: "हैक",
        published: true,
        createdBy: ALICE_UID,
        createdAt: now,
        updatedAt: now,
      })
  );
});

// 7. Topic-linked Diagrams & Topic Bookmarks
test("Topic-linked diagrams enforce admin write, valid topic linkage, and published-only student queries", async () => {
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: true,
  }).firestore();
  const studentDb = testEnv.authenticatedContext(ALICE_UID, {
    email: "alice@example.com",
    email_verified: true,
  }).firestore();
  const now = pastDate(2000);

  const diagramPayload = {
    subjectId: "clinical_biochemistry",
    chapterId: "biochem_glycolysis",
    topicId: "biochem_glyc_t1",
    titleEn: "Glycolysis Pathway (Embden-Meyerhof)",
    titleHi: "ग्लाइकोलाइसिस पथ (एम्ब्डेन-मेयरहॉफ)",
    category: "Biochemistry",
    captionEn: "Fig 1.1: Cytoplasmic glucose breakdown highlighting PFK-1 rate-limiting step and NaF inhibition of Enolase.",
    captionHi: "चित्र 1.1: साइटोप्लाज्म में ग्लूकोज का विघटन — PFK-1 दर-सीमित चरण और NaF द्वारा एनोलेज अवरोध।",
    visualKey: "glycolysis_pathway",
    explanationEn: "Glucose (6C) is converted into 2 Pyruvate (3C) in cytosol yielding 2 net ATP in anaerobic and 7 ATP in aerobic glycolysis.",
    explanationHi: "साइटोप्लाज्म में ग्लूकोज 2 पायरुवेट में बदलता है।",
    labels: ["1. PFK-1 — Rate-limiting enzyme", "2. Enolase — Inhibited by Sodium Fluoride"],
    flowSteps: ["Glucose (6C) -> Glucose-6-P", "Fructose-6-P -> Fructose-1,6-BP (PFK-1)", "PEP -> Pyruvate"],
    mcqIds: ["diag_mcq_glyc_1"],
    published: true,
    createdBy: ADMIN_UID,
    createdAt: now,
    updatedAt: now,
  };

  // Admin creates topic-linked diagram
  await assertSucceeds(adminDb.collection("diagrams").doc("diag_glycolysis").set(diagramPayload));

  // Admin updates diagram caption & flowSteps while keeping createdBy/createdAt immutable
  await assertSucceeds(
    adminDb.collection("diagrams").doc("diag_glycolysis").update({
      captionEn: "Fig 1.1 (Updated): Embden-Meyerhof Pathway with NaF grey-top tube clinical correlation.",
      updatedAt: pastDate(500),
    })
  );

  // Student reads published diagrams filtered by published == true
  await assertSucceeds(
    studentDb.collection("diagrams").where("published", "==", true).get()
  );

  // Student cannot create or update diagrams
  await assertFails(
    studentDb.collection("diagrams").doc("diag_fake").set({
      ...diagramPayload,
      createdBy: ALICE_UID,
    })
  );

  // Student can bookmark a topic
  await assertSucceeds(
    studentDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("bm_topic_1").set({
      userId: ALICE_UID,
      itemId: "biochem_glycolysis::biochem_glyc_t1",
      itemType: "topic",
      subjectId: "clinical_biochemistry",
      titleEn: "Glycolysis Pathway & Rate-Limiting Enzymes",
      titleHi: "ग्लाइकोलाइसिस पथ और प्रमुख एंजाइम",
      createdAt: now,
    })
  );
});


