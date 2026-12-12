package com.example.data.curriculum

import com.example.data.curriculum.SyllabusCompScienceGkData.nonTechChapter
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope

/**
 * Complete expanded syllabus for Non-Technical Subjects 16 and 17:
 * - Subject 16: Reasoning & Mathematics (9 chapters)
 * - Subject 17: English & Hindi (8 chapters)
 */
object SyllabusMathLanguageData {

    val chapters: List<SyllabusChapter> = listOf(
        // ================= SUBJECT 16: REASONING & MATHEMATICS (9 CHAPTERS) =================
        nonTechChapter(
            id = "math_number_system_simplification",
            subjectId = "reasoning_math",
            unitName = "Unit 1: Quantitative Aptitude (Mathematics)",
            order = 1,
            titleEn = "Number System, HCF/LCM, BODMAS & Simplification",
            titleHi = "संख्या पद्धति, म.स.प./ल.स.प. (HCF/LCM), BODMAS एवं सरलीकरण",
            summaryEn = "Natural, Whole, Integers, Prime numbers (2 is only even prime; 25 primes from 1 to 100), Divisibility rules (2,3,4,5,6,8,9,11), HCF & LCM (Product of 2 numbers = HCF x LCM), VBODMAS order, Squares/Cubes, and Fractions/Decimals.",
            summaryHi = "प्राकृत/पूर्ण/अभाज्य संख्याएं (2 एकमात्र सम अभाज्य), विभाज्यता नियम, HCF व LCM (पहली x दूसरी संख्या = HCF x LCM), BODMAS एवं भिन्न।",
            principleEn = "Always follow VBODMAS: Vinculum (bar) -> Bracket -> Of -> Division -> Multiplication -> Addition -> Subtraction. For any two positive integers a and b: a x b = HCF(a,b) x LCM(a,b).",
            principleHi = "गणना में सदैव BODMAS क्रम अपनाएं। दो संख्याओं का गुणनफल उनके HCF और LCM के गुणनफल के बराबर होता है।",
            procedureEn = "For fractions: HCF = HCF(Numerators)/LCM(Denominators); LCM = LCM(Numerators)/HCF(Denominators). Check divisibility by 9 by summing digits.",
            procedureHi = "भिन्नों का LCM = अंशों का LCM / हरों का HCF; 9 से विभाज्यता हेतु अंकों का योग 9 से विभाज्य होना चाहिए।",
            topicPairs = listOf(
                Triple("Prime Numbers, Divisibility & HCF/LCM", "अभाज्य संख्याएं, विभाज्यता एवं HCF/LCM", listOf("Smallest prime = 2 (only even prime); 1 is neither prime nor composite" to "सबसे छोटी अभाज्य संख्या = 2; 1 न अभाज्य है न भाज्य", "a x b = HCF x LCM; Divisible by 11 -> Alt digit sum diff = 0 or 11" to "a x b = HCF x LCM; 11 से विभाज्यता नियम")),
                Triple("VBODMAS & Algebraic Identities", "VBODMAS एवं बीजगणितीय सर्वसमिकाएं", listOf("(a+b)^2 = a^2 + 2ab + b^2 | a^2 - b^2 = (a+b)(a-b)" to "(a+b)^2 व a^2 - b^2 सर्वसमिकाएं", "Unit digit cyclicity (repeat every 4 powers)" to "इकाई अंक ज्ञात करने की चक्रीयता विधि"))
            ),
            hyEn = listOf("2 is the smallest and the ONLY even prime number; 1 is neither prime nor composite.", "Product of two numbers = HCF x LCM.", "There are exactly 25 prime numbers between 1 and 100."),
            hyHi = listOf("2 सबसे छोटी और एकमात्र सम अभाज्य संख्या है (1 से 100 तक कुल 25 अभाज्य संख्याएं हैं)।", "दो संख्याओं का गुणनफल = HCF x LCM।"),
            revEn = listOf("Memorize squares up to 30 and cubes up to 15 for fast CBT mental math.", "Sum of first n natural numbers = n(n+1)/2."),
            revHi = listOf("प्रथम n प्राकृत संख्याओं का योग = n(n+1)/2।")
        ),
        nonTechChapter(
            id = "math_ratio_percent_logic",
            subjectId = "reasoning_math",
            unitName = "Unit 1: Quantitative Aptitude (Mathematics)",
            order = 2,
            titleEn = "Percentage, Ratio & Proportion, Mixtures & Lab Dilutions",
            titleHi = "प्रतिशत, अनुपात-समानुपात, मिश्रण एवं लैब तनुकरण गणित",
            summaryEn = "Fraction-to-Percentage conversions (1/2=50%, 1/4=25%, 1/5=20%, 1/8=12.5%, 1/3=33.33%), Successive % change (x + y + xy/100), Ratio & Proportion (Mean proportional = sqrt(ab)), Mixture & Alligation rule, and direct MLT Dilution math (C1V1 = C2V2, 1:10 dilution factor).",
            summaryHi = "प्रतिशत-भिन्न तालिका, क्रमिक प्रतिशत परिवर्तन, अनुपात-समानुपात, मिश्रण (एलीगेशन) नियम तथा लैब तनुकरण (1:10 डाइल्यूशन) गणना।",
            principleEn = "Successive percentage change = x + y + (xy/100). If A is R% more than B, then B is [R/(100+R)] x 100 % less than A. Alligation cross-method solves solution mixing problems in seconds.",
            principleHi = "क्रमिक प्रतिशत परिवर्तन = x + y + (xy/100)। एलीगेशन नियम से किसी भी सांद्रता के दो विलयनों को मिलाने का अनुपात तुरंत निकलता है।",
            procedureEn = "For a 1:10 serum dilution, mix 1 part serum + 9 parts diluent (total 10 parts) -> multiply analyzer result by 10.",
            procedureHi = "1:10 तनुकरण में 1 भाग सीरम + 9 भाग डाइल्यूएंट (कुल 10 भाग) मिलाकर परिणाम को 10 से गुणा करते हैं।",
            topicPairs = listOf(
                Triple("Percentages & Successive Change", "प्रतिशत एवं क्रमिक परिवर्तन", listOf("Key fractions: 1/6=16.67%, 1/8=12.5%, 1/12=8.33%, 3/8=37.5%" to "प्रमुख भिन्न-प्रतिशत मान याद रखें", "Net % change = x + y + (xy/100)" to "कुल प्रतिशत बदलाव = x + y + (xy/100)")),
                Triple("Ratio, Proportion & Alligation", "अनुपात-समानुपात एवं एलीगेशन", listOf("a:b :: c:d => a*d = b*c; Mean proportional of a,b = sqrt(a*b)" to "समानुपात: बाह्य पदों का गुणनफल = मध्य पदों का गुणनफल", "Alligation rule finds mixing ratio of two solution concentrations" to "एलीगेशन नियम से दो विलयनों का मिश्रण अनुपात निकालें"))
            ),
            hyEn = listOf("Net change for +x% followed by -x% is always a LOSS of (x^2 / 100)%.", "Mean proportional between a and b = sqrt(a x b); Third proportional = b^2 / a.", "1:10 lab dilution = 1 part sample + 9 parts diluent (Dilution Factor = 10)."),
            hyHi = listOf("+x% और -x% क्रमिक बदलाव में हमेशा (x^2/100)% की कमी होती है।", "a और b का मध्यानुपाती = sqrt(a x b) होता है।"),
            revEn = listOf("Percentage increase = [(New - Old) / Old] x 100.", "Invert ratio when time & speed or workers & days are inversely proportional."),
            revHi = listOf("प्रतिशत वृद्धि = [(नया - पुराना) / पुराना] x 100।")
        ),
        nonTechChapter(
            id = "math_profit_interest_avg",
            subjectId = "reasoning_math",
            unitName = "Unit 1: Quantitative Aptitude (Mathematics)",
            order = 3,
            titleEn = "Profit & Loss, Discount, Simple & Compound Interest & Averages",
            titleHi = "लाभ-हानि, बट्टा (छूट), साधारण व चक्रवृद्धि ब्याज एवं औसत",
            summaryEn = "Cost Price (CP), Selling Price (SP), Marked Price (MP), Profit%/Loss% (always on CP), Discount% (always on MP), Simple Interest (SI = PRT/100), Compound Interest (A = P(1+R/100)^n, 2-year CI - SI = P(R/100)^2), and Averages & Ages.",
            summaryHi = "क्रय/विक्रय/अंकित मूल्य, लाभ-हानि%, छूट%, साधारण ब्याज (PRT/100), चक्रवृद्धि ब्याज (2 वर्ष अंतर = P(R/100)^2) एवं औसत/आयु।",
            principleEn = "Profit% and Loss% are ALWAYS calculated on Cost Price (CP); Discount% is ALWAYS calculated on Marked Price (MP). Difference between CI and SI for 2 years = P(R/100)^2.",
            principleHi = "लाभ/हानि% हमेशा क्रय मूल्य (CP) पर और छूट% हमेशा अंकित मूल्य (MP) पर निकाली जाती है।",
            procedureEn = "Use equivalent single discount formula for two successive discounts d1 & d2: D = d1 + d2 - (d1*d2/100).",
            procedureHi = "दो क्रमिक छूटों (d1, d2) के समतुल्य एकल छूट = d1 + d2 - (d1*d2/100)।",
            topicPairs = listOf(
                Triple("Profit, Loss & Successive Discount", "लाभ-हानि एवं क्रमिक बट्टा", listOf("Profit% = (SP-CP)/CP x 100; SP = CP x (100+P%)/100" to "लाभ% = (लाभ/क्रय मूल्य) x 100", "Equivalent discount of d1 & d2 = d1 + d2 - (d1*d2/100)" to "एकल समतुल्य बट्टा = d1 + d2 - (d1*d2/100)")),
                Triple("SI, CI & Averages", "साधारण व चक्रवृद्धि ब्याज एवं औसत", listOf("SI = (P x R x T)/100 | 2-yr (CI - SI) = P x (R/100)^2" to "2 वर्ष के लिए CI - SI = P(R/100)^2", "Average = Sum of observations / Count; Consecutive avg = (First+Last)/2" to "औसत = योग / संख्या"))
            ),
            hyEn = listOf("Difference between Compound Interest and Simple Interest for 2 years = P x (R/100)^2.", "Profit/Loss % is always on CP; Discount % is always on Marked Price (MP).", "When a new person enters/replaces in a group: Change in total = n x change in average."),
            hyHi = listOf("2 वर्ष के लिए चक्रवृद्धि व साधारण ब्याज का अंतर = P(R/100)^2 होता है।", "छूट प्रतिशत सदैव अंकित मूल्य (MP) पर निकाला जाता है।"),
            revEn = listOf("Half-yearly compounding: Rate = R/2, Time = 2n.", "Age difference between two people NEVER changes with time."),
            revHi = listOf("किन्हीं भी दो व्यक्तियों की आयु का अंतर समय के साथ कभी नहीं बदलता।")
        ),
        nonTechChapter(
            id = "math_time_work_speed",
            subjectId = "reasoning_math",
            unitName = "Unit 1: Quantitative Aptitude (Mathematics)",
            order = 4,
            titleEn = "Time & Work, Pipes & Cisterns, Time-Speed-Distance & Trains",
            titleHi = "समय एवं कार्य, नल-टंकी, समय-चाल-दूरी एवं रेलगाड़ी",
            summaryEn = "LCM Total-Work method (Efficiency = Work/Time), Chain Rule (M1*D1*H1 / W1 = M2*D2*H2 / W2), Pipes & Cisterns (inlet + vs outlet -), Speed = Distance/Time, km/hr to m/s (x 5/18) and m/s to km/hr (x 18/5), Average speed = 2xy/(x+y), Trains & Boats/Streams.",
            summaryHi = "LCM कार्य विधि, M1D1H1/W1 = M2D2H2/W2, नल-टंकी, चाल = दूरी/समय, km/hr से m/s (x 5/18), औसत चाल 2xy/(x+y) एवं रेलगाड़ी प्रश्न।",
            principleEn = "To convert km/hr to m/s multiply by 5/18; m/s to km/hr multiply by 18/5. For equal distances at speeds x and y, Average Speed = 2xy / (x + y) (Harmonic mean, NOT arithmetic average!).",
            principleHi = "km/hr को m/s में बदलने हेतु 5/18 से गुणा करें। समान दूरी के लिए औसत चाल = 2xy/(x+y) होती है।",
            procedureEn = "For two trains moving in OPPOSITE directions, Relative Speed = S1 + S2; in SAME direction, Relative Speed = |S1 - S2|. Total distance = Length1 + Length2.",
            procedureHi = "विपरीत दिशा में सापेक्ष चाल = S1 + S2; समान दिशा में = |S1 - S2|।",
            topicPairs = listOf(
                Triple("Time & Work (LCM & MDH Method)", "समय-कार्य (LCM एवं MDH सूत्र)", listOf("If A does in x days, B in y days -> Together = xy / (x + y)" to "A व B मिलकर = xy / (x + y) दिन में कार्य करेंगे", "Chain Rule: (M1 x D1 x H1) / W1 = (M2 x D2 x H2) / W2" to "MDH सूत्र: (M1*D1*H1)/W1 = (M2*D2*H2)/W2")),
                Triple("Speed, Trains & Boats", "चाल-दूरी, रेलगाड़ी एवं नाव-धारा", listOf("km/hr -> m/s (x 5/18) | m/s -> km/hr (x 18/5)" to "km/hr से m/s (x 5/18) एवं m/s से km/hr (x 18/5)", "Downstream = Boat + Stream (u+v); Upstream = u-v" to "धारा के अनुकूल = u+v; प्रतिकूल = u-v"))
            ),
            hyEn = listOf("km/hr to m/s: multiply by 5/18; m/s to km/hr: multiply by 18/5.", "Average speed for equal to-and-fro distances at speeds x & y = 2xy / (x + y).", "Relative speed in opposite directions = S1 + S2; same direction = |S1 - S2|."),
            hyHi = listOf("km/hr को m/s में बदलने के लिए 5/18 से गुणा करते हैं।", "समान दूरी हेतु औसत चाल 2xy/(x+y) होती है।"),
            revEn = listOf("Train crossing a pole/man covers its own length; crossing a platform covers Train + Platform length.", "Boat speed in still water = (Downstream + Upstream) / 2."),
            revHi = listOf("खंभे को पार करने में ट्रेन अपनी लंबाई और प्लेटफॉर्म हेतु दोनों की कुल लंबाई चलती है।")
        ),
        nonTechChapter(
            id = "math_mensuration_di",
            subjectId = "reasoning_math",
            unitName = "Unit 1: Quantitative Aptitude (Mathematics)",
            order = 5,
            titleEn = "Mensuration (2D/3D Area & Volume) & Data Interpretation (Tables/Charts)",
            titleHi = "क्षेत्रमिति (2D/3D क्षेत्रफल व आयतन) एवं आंकड़ा निर्वचन (DI)",
            summaryEn = "2D Areas & Perimeters (Triangle, Equilateral sqrt(3)/4 a^2, Rectangle, Square, Circle pi*r^2, Rhombus 1/2 d1*d2), 3D Volumes & Surface Areas (Cube, Cuboid, Cylinder pi*r^2*h, Cone 1/3 pi*r^2*h, Sphere 4/3 pi*r^3), and Data Interpretation (Bar Graph, Pie Chart 360 deg = 100%, Line Graph, Tables).",
            summaryHi = "त्रिभुज, वर्ग, आयत, वृत्त, घन, घनाभ, बेलन, शंकु, गोला के क्षेत्रफल-आयतन सूत्र तथा पाई चार्ट (360 डिग्री = 100%) व बार ग्राफ DI।",
            principleEn = "In Pie Charts, 100% equals 360 degrees -> 1% = 3.6 degrees (10% = 36 degrees). Cylinder volume = pi*r^2*h; Cone is exactly 1/3rd of a cylinder with same radius & height.",
            principleHi = "पाई चार्ट में 100% = 360 डिग्री (1% = 3.6 डिग्री) होता है। शंकु का आयतन समान त्रिज्या/ऊंचाई के बेलन का एक-तिहाई होता है।",
            procedureEn = "For DI questions, read chart units carefully (thousands/lakhs/percentage) and use approximation ratios before exact calculation.",
            procedureHi = "DI प्रश्नों में चार्ट की इकाइयों को ध्यान से पढ़ें और तेज गणना हेतु प्रतिशत-भिन्न का उपयोग करें।",
            topicPairs = listOf(
                Triple("2D & 3D Mensuration Formulas", "2D एवं 3D क्षेत्रमिति सूत्र", listOf("Circle: Area pi*r^2, Circumference 2*pi*r | Diagonal of Square = a*sqrt(2)" to "वृत्त क्षेत्रफल = pi*r^2, परिधि = 2*pi*r", "Cylinder = pi*r^2*h | Cone = (1/3)*pi*r^2*h | Sphere = (4/3)*pi*r^3" to "बेलन, शंकु (1/3) एवं गोले (4/3) का आयतन")),
                Triple("Pie Chart & Data Interpretation", "पाई चार्ट एवं आंकड़ा निर्वचन (DI)", listOf("Pie Chart: 100% = 360 deg => 1% = 3.6 deg" to "पाई चार्ट: 1% = 3.6 डिग्री (25% = 90 डिग्री)", "Pythagorean triplets: (3,4,5), (5,12,13), (8,15,17), (7,24,25)" to "पाइथागोरस त्रिक: (3,4,5), (5,12,13), (8,15,17)"))
            ),
            hyEn = listOf("In Pie Chart DI, 1% corresponds to 3.6 degrees (360 / 100).", "Volume of Cone = (1/3) x Volume of Cylinder of same base radius and height.", "Common right-triangle triplets: (3,4,5), (5,12,13), (8,15,17)."),
            hyHi = listOf("पाई चार्ट में 1% का मान 3.6 डिग्री के बराबर होता है।", "शंकु का आयतन समान आधार व ऊंचाई के बेलन का 1/3 होता है।"),
            revEn = listOf("1 Liter = 1000 cm^3 (1000 mL); 1 m^3 = 1000 Liters.", "If radius doubles, area becomes 4x and volume becomes 8x."),
            revHi = listOf("त्रिज्या दोगुनी करने पर क्षेत्रफल 4 गुना और आयतन 8 गुना हो जाता है।")
        ),
        nonTechChapter(
            id = "reason_series_coding_analogy",
            subjectId = "reasoning_math",
            unitName = "Unit 2: Verbal & Logical Reasoning",
            order = 6,
            titleEn = "Number/Alphabet Series, Coding-Decoding, Analogy & Odd One Out",
            titleHi = "संख्या/अक्षर श्रृंखला, कोडिंग-डिकोडिंग, सादृश्यता एवं विषम छाँटना",
            summaryEn = "Alphabet positional values (EJOTY = 5,10,15,20,25), Reverse opposite letter pairs (A-Z, B-Y, C-X ... sum = 27), Number series patterns (Difference, Double-diff, Squares/Cubes +/- n, Prime, Alternate), Letter/Number/Chinese Coding, Word Analogy, and Classification (Odd One Out).",
            summaryHi = "वर्णमाला क्रमांक (EJOTY: 5,10,15,20,25), विपरीत अक्षर युग्म (योग = 27), संख्या श्रृंखला, कोडिंग-डिकोडिंग, सादृश्यता एवं वर्गीकरण।",
            principleEn = "Master EJOTY (E=5, J=10, O=15, T=20, Y=25) and Opposite Letter sum = 27 (e.g., A=1 + Z=26 = 27; G=7 + T=20 = 27) to solve coding-decoding in under 20 seconds.",
            principleHi = "EJOTY (5,10,15,20,25) तथा विपरीत अक्षर योग = 27 (A-Z, G-T, M-N) याद रखने से कोडिंग प्रश्न 20 सेकंड में हल होते हैं।",
            procedureEn = "For unknown number series: 1. Check sudden jump (multiply/square/cube), 2. Check smooth rise (take 1st & 2nd differences), 3. Check alternating odd/even positions.",
            procedureHi = "संख्या श्रृंखला में पहले अंतर, फिर वर्ग/घन व गुणा और अंत में एकांतर (Alternate) पैटर्न जांचें।",
            topicPairs = listOf(
                Triple("Alphabet Positions & Coding-Decoding", "वर्णमाला क्रमांक एवं कोडिंग-डिकोडिंग", listOf("EJOTY = 5, 10, 15, 20, 25 | Opposite letter = 27 - position" to "EJOTY = 5,10,15,20,25 | विपरीत अक्षर = 27 - स्थान", "Forward shift, Reverse shift, Cross-pair & Direct substitution coding" to "फॉरवर्ड, रिवर्स व क्रॉस-पेयर कोडिंग")),
                Triple("Number Series, Analogy & Classification", "श्रृंखला, सादृश्यता एवं वर्गीकरण", listOf("Series clues: n^2 +/- 1, n^3 +/- 1, Primes, Fibonacci (sum of prev 2)" to "श्रृंखला पैटर्न: वर्ग/घन +/- 1, अभाज्य, फिबोनाची", "Analogy: Disease:Organ, Instrument:Measure, State:Capital" to "सादृश्यता: रोग:अंग, यंत्र:मापन"))
            ),
            hyEn = listOf("EJOTY gives instant alphabet ranks: E=5, J=10, O=15, T=20, Y=25.", "Opposite alphabet pairs ALWAYS sum to 27 (A+Z=27, D+W=27, M+N=27).", "When a number series grows rapidly, test multiplication or squares/cubes first."),
            hyHi = listOf("EJOTY से वर्णमाला क्रम (5,10,15,20,25) और विपरीत अक्षरों का योग हमेशा 27 होता है।"),
            revEn = listOf("Write A-M top row and N-Z reverse bottom row on exam rough sheet before starting CBT.", "Check Prime numbers carefully in Odd One Out questions."),
            revHi = listOf("परीक्षा शुरू होने से पहले रफ शीट पर A-M व विपरीत N-Z लिख लेना बहुत सहायक होता है।")
        ),
        nonTechChapter(
            id = "reason_blood_direction_ranking",
            subjectId = "reasoning_math",
            unitName = "Unit 2: Verbal & Logical Reasoning",
            order = 7,
            titleEn = "Blood Relations, Direction Sense, Order & Ranking & Seating Arrangement",
            titleHi = "रक्त संबंध, दिशा परीक्षण, क्रम व्यवस्था एवं बैठक व्यवस्था",
            summaryEn = "Family Tree symbols (+ Male, - Female, = Married couple, vertical line generation), Pointing-to-photo blood relations, 8 Compass Directions (N, S, E, W, NE, NW, SE, SW), Pythagoras shortest distance, Morning/Evening Shadow rules, Ranking formula (Total = Left + Right - 1), and Linear/Circular Seating.",
            summaryHi = "वंश-वृक्ष द्वारा रक्त संबंध, 8 दिशाएं व पाइथागोरस न्यूनतम दूरी, परछाई के नियम, क्रम व्यवस्था (कुल = बाएं + दाएं - 1) एवं रैखिक/वृत्ताकार बैठक।",
            principleEn = "In Ranking: Total persons = (Rank from Left/Top) + (Rank from Right/Bottom) - 1. Morning sun is in East -> Shadow falls WEST; Evening sun in West -> Shadow falls EAST.",
            principleHi = "पंक्ति में कुल व्यक्ति = बाएं से स्थान + दाएं से स्थान - 1। सुबह परछाई पश्चिम में व शाम को पूर्व में बनती है।",
            procedureEn = "For Circular Seating facing center: Right = Counter-clockwise, Left = Clockwise. Start placing from the person with maximum fixed clues.",
            procedureHi = "केंद्र की ओर मुख कर गोले में बैठने पर दायां = वामावर्त (Anti-clockwise) और बायां = दक्षिणावर्त (Clockwise) होता है।",
            topicPairs = listOf(
                Triple("Blood Relations & Order Ranking", "रक्त संबंध एवं क्रम व्यवस्था", listOf("Total = Left + Right - 1 | Position from other end = (Total + 1) - Given" to "कुल = बायां + दायां - 1", "Draw generation tree (never guess gender from a person's name!)" to "नाम से कभी लिंग का अनुमान न लगाएं; पीढ़ी आरेख बनाएं")),
                Triple("Direction Sense, Shadows & Seating", "दिशा परीक्षण, परछाई एवं बैठक व्यवस्था", listOf("Shortest distance = sqrt(East-West^2 + North-South^2)" to "न्यूनतम दूरी = पाइथागोरस प्रमेय", "Sunrise shadow -> West | Sunset shadow -> East" to "सूर्योदय परछाई पश्चिम में | सूर्यास्त परछाई पूर्व में"))
            ),
            hyEn = listOf("Ranking formula: Total = Left + Right - 1.", "NEVER assume gender from a name in Blood Relation questions unless explicitly stated.", "In Direction questions, consecutive Right + Left turns cancel each other out (4 Right turns = same direction)."),
            hyHi = listOf("कुल संख्या = बायां स्थान + दायां स्थान - 1।", "रक्त संबंध में नाम देखकर कभी लिंग (पुरुष/महिला) न मानें।"),
            revEn = listOf("If facing North at Sunrise, your shadow falls to your LEFT (West).", "Two right turns (180 deg) reverse your facing direction completely."),
            revHi = listOf("सुबह उत्तर की ओर मुंह करने पर परछाई बाईं ओर (पश्चिम) बनती है।")
        ),
        nonTechChapter(
            id = "reason_syllogism_venn_logic",
            subjectId = "reasoning_math",
            unitName = "Unit 2: Verbal & Logical Reasoning",
            order = 8,
            titleEn = "Syllogism, Venn Diagrams, Statement-Conclusion & Mathematical Operations",
            titleHi = "न्याय निगमन (Syllogism), वेन आरेख, कथन-निष्कर्ष एवं गणितीय संक्रियाएं",
            summaryEn = "Syllogism Venn diagrams (All A are B, Some A are B, No A is B, Some A are not B, Either-Or complementary pair rules), Logical Venn diagrams (3-circle relationships), Statement & Assumptions/Conclusions, Inequality (> < =), and Symbol-substitution BODMAS.",
            summaryHi = "वेन आरेख द्वारा न्याय निगमन (सभी, कुछ, कोई नहीं, या तो/या नियम), तार्किक वेन आरेख, कथन-पूर्वधारणा, असमानता एवं चिह्न प्रतिस्थापन।",
            principleEn = "In Syllogism, accept given statements as 100% TRUE even if absurd in real life; a definite conclusion is valid ONLY if it holds in ALL possible diagrams. Complementary 'Either-Or' requires both individual conclusions false + same subject/predicate + (Some + No) or (Some + Some not).",
            principleHi = "न्याय निगमन में दिए गए कथनों को 100% सत्य मानें। निश्चित निष्कर्ष तभी सही होता है जब वह सभी संभावित वेन आरेखों में सत्य हो।",
            procedureEn = "For Mathematical Operations (e.g., '+' means 'x'), first rewrite the entire equation with real operators, then strictly apply BODMAS.",
            procedureHi = "चिह्न प्रतिस्थापन प्रश्नों में पहले सभी चिह्न बदलकर लिखें और फिर BODMAS लागू करें।",
            topicPairs = listOf(
                Triple("Syllogism & Logical Venn Diagrams", "न्याय निगमन एवं वेन आरेख", listOf("All A are B => Some B are A (Always True), NOT All B are A" to "सभी A, B हैं => कुछ B, A हैं (सदैव सत्य)", "Either-Or conditions: Both false + Same elements + (Some & No)" to "या तो-या नियम: दोनों गलत + समान तत्व + (कुछ व कोई नहीं)")),
                Triple("Inequalities & Symbol Operations", "असमानता एवं गणितीय संक्रियाएं", listOf("Priority chain: > over >= over =; opposite signs (> and <) break relation" to "असमानता में विपरीत चिह्न (> व <) संबंध तोड़ देते हैं", "Always apply BODMAS after substituting symbols" to "चिह्न बदलने के बाद BODMAS लागू करें"))
            ),
            hyEn = listOf("From 'All A are B', 'Some B are A' always follows, whereas 'All B are A' does NOT definitely follow.", "Two negative statements (No + No) yield NO definite conclusion.", "In coded inequalities, opposite signs (> and <) between two elements mean no definite relation can be established."),
            hyHi = listOf("'सभी A, B हैं' से 'कुछ B, A हैं' सदैव सही होता है।", "दो नकारात्मक कथनों से कोई निश्चित निष्कर्ष नहीं निकलता।"),
            revEn = listOf("Draw the minimum-overlap Venn diagram first for Syllogism.", "Never bring outside real-world assumptions into Statement-Conclusion questions."),
            revHi = listOf("कथन-निष्कर्ष में केवल दिए गए कथन की जानकारी का ही प्रयोग करें।")
        ),
        nonTechChapter(
            id = "reason_calendar_clock_nonverbal",
            subjectId = "reasoning_math",
            unitName = "Unit 2: Verbal & Logical Reasoning",
            order = 9,
            titleEn = "Clock, Calendar, Dice/Cube & Non-Verbal Reasoning (Mirror/Water/Figures)",
            titleHi = "घड़ी, कैलेंडर, पासा (Dice) एवं नॉन-वर्बल रीजनिंग (दर्पण/जल प्रतिबिंब)",
            summaryEn = "Clock angle formula theta = |30H - 5.5M|, Mirror time (subtract from 11:60), Calendar Odd Days (Normal yr = 1, Leap yr = 2; Century leap yr divisible by 400), Standard Dice (opposite faces sum to 7) & Open Dice folding, Mirror vs Water Image, Paper Folding, and Counting Figures.",
            summaryHi = "घड़ी कोण सूत्र |30H - 5.5M|, दर्पण समय (11:60 से घटाएं), कैलेंडर विषम दिन, मानक पासा (विपरीत योग 7), दर्पण/जल प्रतिबिंब एवं आकृति गणना।",
            principleEn = "Clock angle between hour & minute hands = |30H - 5.5M|. Mirror image flips LEFT <-> RIGHT (top/bottom unchanged); Water image flips TOP <-> BOTTOM (left/right unchanged).",
            principleHi = "घड़ी की सुइयों का कोण = |30H - 5.5M|। दर्पण प्रतिबिंब में बायां-दायां बदलता है और जल प्रतिबिंब में ऊपर-नीचे बदलता है।",
            procedureEn = "For 2 dice showing 1 common face, rotate CLOCKWISE from the common face in both dice to pair opposite faces instantly.",
            procedureHi = "दो पासों में 1 सतह समान होने पर वहां से दक्षिणावर्त (Clockwise) घूमकर विपरीत सतहें तुरंत निकालें।",
            topicPairs = listOf(
                Triple("Clock & Calendar Shortcuts", "घड़ी एवं कैलेंडर शॉर्टकट", listOf("Angle = |30H - 5.5M| | Mirror time = 11:60 - Given time" to "कोण = |30H - 5.5M| | दर्पण समय = 11:60 - दिया समय", "Normal year = 1 odd day | Leap year = 2 odd days | 100 yr = 5, 400 yr = 0" to "साधारण वर्ष = 1 विषम दिन | लीप वर्ष = 2 विषम दिन")),
                Triple("Dice & Non-Verbal Visuals", "पासा (Dice) एवं दर्पण/जल प्रतिबिंब", listOf("Standard Dice: Opposite faces sum to 7 (1-6, 2-5, 3-4)" to "मानक पासा: विपरीत सतहों का योग = 7", "Mirror Image (Left <-> Right) vs Water Image (Top <-> Bottom)" to "दर्पण (बायां-दायां) बनाम जल प्रतिबिंब (ऊपर-नीचे)"))
            ),
            hyEn = listOf("Clock angle between hands at H:M = |30H - 5.5M| (reflex angle = 360 - theta).", "Mirror time of a clock = subtract given time from 11:60 (or 23:60).", "A century year is a Leap Year ONLY if divisible by 400 (e.g., 2000 is leap, 1900 is NOT)."),
            hyHi = listOf("घड़ी की दोनों सुइयों के बीच कोण = |30H - 5.5M| और दर्पण समय = 11:60 - समय।", "शताब्दी वर्ष केवल 400 से विभाज्य होने पर ही लीप वर्ष होता है (2000 लीप है, 1900 नहीं)।"),
            revEn = listOf("Hands coincide (0 deg) 11 times in 12 hours (22 times in 24 hours).", "Opposite faces can NEVER be seen adjacent to each other in a dice view."),
            revHi = listOf("12 घंटे में घड़ी की सुइयां 11 बार (24 घंटे में 22 बार) मिलती हैं।")
        ),

        // ================= SUBJECT 17: ENGLISH & HINDI (8 CHAPTERS) =================
        nonTechChapter(
            id = "lang_english_hindi_grammar",
            subjectId = "english_hindi",
            unitName = "Unit 1: General English",
            order = 1,
            titleEn = "English Parts of Speech, Articles (A/An/The) & Subject-Verb Agreement",
            titleHi = "अंग्रेजी ग्रामर: पार्ट्स ऑफ स्पीच, आर्टिकल्स (A/An/The) एवं सब्जेक्ट-वर्ब एग्रीमेंट",
            summaryEn = "8 Parts of Speech (Noun, Pronoun, Verb, Adjective, Adverb, Preposition, Conjunction, Interjection), Indefinite Articles (A consonant sound vs An vowel sound — 'an hour', 'a university') & Definite Article (The), and golden Subject-Verb Agreement rules (Neither-Nor, Each/Every, Collective nouns, As well as).",
            summaryHi = "पार्ट्स ऑफ स्पीच, आर्टिकल्स (A, An ध्वनि आधारित, The) एवं सब्जेक्ट-वर्ब एग्रीमेंट के प्रमुख परीक्षा नियम।",
            principleEn = "Use 'An' before VOWEL SOUND (an honest man, an M.Sc., an hour) and 'A' before CONSONANT SOUND (a university, a European, a one-rupee coin). 'Each/Every/Either/Neither' take a SINGULAR verb.",
            principleHi = "'An' स्वर ध्वनि (an hour, an honest) और 'A' व्यंजन ध्वनि (a university, a union) के पहले लगता है। Each/Every के साथ एकवचन क्रिया आती है।",
            procedureEn = "For 'as well as / along with / together with', match the verb to the FIRST subject; for 'either...or / neither...nor', match the verb to the NEAREST subject.",
            procedureHi = "'As well as' में पहले कर्ता के अनुसार तथा 'Neither...nor' में नजदीकी कर्ता के अनुसार क्रिया लगाएं।",
            topicPairs = listOf(
                Triple("Articles (A, An, The) Sound Rules", "आर्टिकल्स (A, An, The) के ध्वनि नियम", listOf("An hour, An M.L.T., An honest | A university, A one-eyed man, A useful tool" to "An hour / An MLT | A university / A useful", "'The' before unique objects, rivers, superlatives, specific nouns" to "नदियों, सुपरलेटिव व विशिष्ट संज्ञा से पहले 'The'")),
                Triple("Subject-Verb Agreement Golden Rules", "सब्जेक्ट-वर्ब एग्रीमेंट के स्वर्णिम नियम", listOf("Each/Every/Everyone/One of the + Plural Noun + SINGULAR Verb" to "One of the + बहुवचन संज्ञा + एकवचन क्रिया", "Neither...nor / Either...or -> Verb agrees with nearest subject" to "Neither...nor में निकटतम कर्ता के अनुसार क्रिया"))
            ),
            hyEn = listOf("'An' depends on VOWEL SOUND, not spelling: 'an hour', 'an MLT', 'a university', 'a one-rupee note'.", "'One of the + Plural Noun' always takes a SINGULAR verb (e.g., One of the students IS absent).", "'With / Along with / As well as': verb agrees with the FIRST subject."),
            hyHi = listOf("'An' स्वर ध्वनि (an hour, an MLT) और 'A' व्यंजन ध्वनि (a university) पर निर्भर करता है।", "'One of the + बहुवचन संज्ञा' के साथ सदैव एकवचन क्रिया लगती है।"),
            revEn = listOf("Uncountable nouns (information, advice, equipment, furniture, news) take singular verbs and NO 's'.", "'Scarcely/Hardly' pairs with 'when'; 'No sooner' pairs with 'than'."),
            revHi = listOf("'No sooner' के साथ 'than' और 'Hardly/Scarcely' के साथ 'when' आता है।")
        ),
        nonTechChapter(
            id = "lang_eng_tenses_voice_narration",
            subjectId = "english_hindi",
            unitName = "Unit 1: General English",
            order = 2,
            titleEn = "English Tenses, Active-Passive Voice & Direct-Indirect Narration",
            titleHi = "अंग्रेजी टेंस, एक्टिव-पैसिव वॉइस एवं डायरेक्ट-इनडायरेक्ट नरेशन",
            summaryEn = "12 Tenses (Simple, Continuous, Perfect, Perfect Continuous; Since = point of time vs For = duration), Active to Passive transformation rules (Object -> Subject, always V3 past participle, 'being' in continuous, 'been' in perfect), and Direct to Indirect speech tense backshift & pronoun changes.",
            summaryHi = "12 टेंस (Since बनाम For), एक्टिव से पैसिव वॉइस (सदैव V3 क्रिया, being/been नियम) तथा डायरेक्ट से इनडायरेक्ट स्पीच परिवर्तन।",
            principleEn = "In EVERY Passive Voice sentence, the main verb MUST be in Past Participle (V3) form. 'Since' marks a specific starting point (since 2020, since Monday); 'For' marks duration (for 3 hours, for 5 years).",
            principleHi = "प्रत्येक पैसिव वॉइस में मुख्य क्रिया का तीसरा रूप (V3) अनिवार्य है। Since निश्चित समय बिंदु और For समयावधि के लिए आता है।",
            procedureEn = "In Indirect Speech when reporting verb is Past ('said'): Simple Present -> Simple Past; Present Cont -> Past Cont; Will -> Would; Universal truths DO NOT change tense.",
            procedureHi = "इनडायरेक्ट स्पीच में सार्वभौमिक सत्य (Universal truth) का टेंस कभी नहीं बदलता।",
            topicPairs = listOf(
                Triple("Tenses, Since vs For & Conditionals", "टेंस, Since/For एवं कंडीशनल वाक्य", listOf("Since = Point of time (since 9 AM) | For = Duration (for 2 hours)" to "Since = निश्चित समय | For = समयावधि", "Past Perfect (had+V3) for the earlier of two past events" to "दो भूतकाल घटनाओं में पहले घटी घटना हेतु Past Perfect")),
                Triple("Active-Passive & Direct-Indirect", "एक्टिव-पैसिव एवं डायरेक्ट-इनडायरेक्ट", listOf("Passive always uses V3: Continuous -> is/was being + V3; Perfect -> has/had been + V3" to "पैसिव में सदैव V3; Continuous में being और Perfect में been", "Universal truth in Indirect Speech stays in Simple Present" to "सार्वभौमिक सत्य का टेंस इनडायरेक्ट में नहीं बदलता"))
            ),
            hyEn = listOf("Passive Voice ALWAYS requires the Past Participle (V3) form of the verb.", "Use 'Since' for a fixed starting point (since Monday) and 'For' for a period/duration (for 4 days).", "Universal truths and scientific facts remain in Simple Present tense in Indirect Speech."),
            hyHi = listOf("पैसिव वॉइस में मुख्य क्रिया का V3 रूप अनिवार्य है।", "Since निश्चित बिंदु के लिए और For अवधि (जैसे 2 घंटे) के लिए उपयोग होता है।"),
            revEn = listOf("Intransitive verbs (sleep, go, arrive) have NO passive voice.", "In 'Who wrote this?', Passive starts with 'By whom was this written?'."),
            revHi = listOf("अकर्मक क्रियाओं (Intransitive verbs) का पैसिव वॉइस नहीं बनता।")
        ),
        nonTechChapter(
            id = "lang_eng_prepositions_errors",
            subjectId = "english_hindi",
            unitName = "Unit 1: General English",
            order = 3,
            titleEn = "Prepositions, Conjunctions, Modals & Error Spotting",
            titleHi = "प्रीपोजिशन, कंजंक्शन, मॉडल्स एवं त्रुटि पहचान (Error Spotting)",
            summaryEn = "Fixed Prepositions (in/on/at, between 2 vs among >2, beside next to vs besides in addition to, suffer FROM, senior TO, abstain FROM, good AT), Correlative Conjunctions (Not only...but also, Both...and, Lest...should), Modals (can, may, must, should), and Exam Error Spotting drills.",
            summaryHi = "प्रीपोजिशन (Between बनाम Among, Senior to, Suffer from), कंजंक्शन जोड़े (Lest...should, Both...and), मॉडल्स एवं एरर स्पॉटिंग।",
            principleEn = "Latin comparatives (Senior, Junior, Superior, Inferior, Prior, Prefer) ALWAYS take 'TO', never 'than'. 'Between' is used for 2 items; 'Among' for more than 2. 'Lest' is ALWAYS followed by 'should' (no 'not').",
            principleHi = "Senior, Junior, Prefer के साथ सदैव 'to' आता है ('than' नहीं)। Between दो के लिए और Among दो से अधिक के लिए उपयोग होता है।",
            procedureEn = "Check Error Spotting sentences systematically in 4 passes: 1. Subject-Verb agreement, 2. Tense consistency, 3. Fixed Preposition, 4. Pronoun/Article accuracy.",
            procedureHi = "एरर स्पॉटिंग में 4 जांच करें: 1. कर्ता-क्रिया, 2. टेंस, 3. प्रीपोजिशन, 4. आर्टिकल/सर्वनाम।",
            topicPairs = listOf(
                Triple("High-Frequency Preposition Pairs", "प्रमुख प्रीपोजिशन नियम", listOf("Senior/Junior/Prefer + TO (never than); Die OF disease / FROM wound" to "Senior/Prefer + to; बीमारी से मृत्यु -> Die of", "Between (2) vs Among (>2); Beside (by side) vs Besides (in addition)" to "Between (2) बनाम Among (>2); Beside बनाम Besides")),
                Triple("Conjunctions & Common Traps", "कंजंक्शन एवं सामान्य त्रुटियाँ", listOf("Lest -> should (never 'not'); Although/Though -> yet (never 'but')" to "Lest के साथ should; Although के साथ yet (but नहीं)", "'Discuss', 'Enter', 'Comprise' do NOT take extra prepositions (about/into/of)" to "Discuss about या Return back लिखना अशुद्ध है"))
            ),
            hyEn = listOf("Senior, Junior, Superior, Inferior, Prior, and Prefer take 'TO' (never 'than').", "'Between' is for two; 'Among' is for more than two; 'Lest' always pairs with 'should'.", "'Although/Though' pairs with 'yet' or a comma — NEVER with 'but'."),
            hyHi = listOf("Senior, Junior व Prefer के साथ सदैव 'to' लगता है ('than' नहीं)।", "Although के साथ कभी 'but' नहीं आता (yet या कॉमा आता है)।"),
            revEn = listOf("Avoid redundancies: 'return back', 'repeat again', 'cousin brother' are incorrect.", "At = exact time/small place; On = days/dates; In = months/years/large cities."),
            revHi = listOf("'Return back' व 'Repeat again' अशुद्ध प्रयोग हैं।")
        ),
        nonTechChapter(
            id = "lang_eng_vocab_comprehension",
            subjectId = "english_hindi",
            unitName = "Unit 1: General English",
            order = 4,
            titleEn = "Synonyms, Antonyms, One-Word Substitutions, Idioms & Comprehension",
            titleHi = "पर्यायवाची, विलोम, एक शब्द, मुहावरे (Idioms) एवं अपठित गद्यांश",
            summaryEn = "Medical & general root-word vocabulary (Bio-, Hemo-, Patho-, -logy, -phobia, -cide, -phile), High-frequency Exam Synonyms/Antonyms, One-Word Substitutions, Common English Idioms & Phrases, Spelling Correction (e.g., Hemorrhage, Diarrhea, Questionnaire, Accommodation), and Reading Comprehension strategy.",
            summaryHi = "अंग्रेजी शब्दावली (Synonyms/Antonyms), एक शब्द प्रतिस्थापन, मुहावरे, वर्तनी शुद्धि एवं अपठित गद्यांश हल करने की तकनीक।",
            principleEn = "Break unfamiliar English/Medical words by Prefix + Root + Suffix (e.g., Omni = all, Bene = good, Mal = bad, Chron = time, Phil = love) to infer meanings rapidly in exams.",
            principleHi = "अंग्रेजी शब्दों को उपसर्ग + मूल शब्द + प्रत्यय (Root words) में तोड़कर Synonyms/Antonyms आसानी से पहचाने जा सकते हैं।",
            procedureEn = "In Reading Comprehension, read the QUESTIONS first, underline keywords, then scan the passage for exact factual answers without adding personal assumptions.",
            procedureHi = "अपठित गद्यांश में पहले प्रश्न पढ़ें, फिर गद्यांश से सटीक तथ्य खोजकर उत्तर दें।",
            topicPairs = listOf(
                Triple("Root Words, One-Word & Spellings", "रूट वर्ड्स, एक शब्द एवं वर्तनी शुद्धि", listOf("Omni (all), Bene (good), Mal (bad), -phobia (fear), -cide (killing)" to "रूट वर्ड्स: Omni, Bene, Mal, -phobia, -cide", "Common tricky spellings: Accommodation, Committee, Diarrhea, Occurrence" to "महत्वपूर्ण स्पेलिंग: Accommodation, Committee, Occurrence")),
                Triple("Idioms & Comprehension Strategy", "अंग्रेजी मुहावरे एवं गद्यांश रणनीति", listOf("Once in a blue moon (rarely); Break the ice (start conversation); Burn midnight oil" to "प्रमुख अंग्रेजी मुहावरे व अर्थ", "Always answer Comprehension strictly from passage facts" to "गद्यांश का उत्तर केवल गद्यांश के तथ्यों पर आधारित रखें"))
            ),
            hyEn = listOf("Watch tricky exam spellings: ACCOMMODATION (double C, double M), COMMITTEE (double M, T, E), OCCURRENCE (double C, R).", "One-word examples: Panacea (cure for all diseases), Autopsy (post-mortem exam), Pandemic (global epidemic).", "Read Reading Comprehension questions BEFORE reading the passage to save time."),
            hyHi = listOf("Accommodation, Committee व Occurrence जैसी कठिन स्पेलिंग बार-बार पूछी जाती हैं।", "गद्यांश से पहले प्रश्न पढ़ने से परीक्षा में समय बचता है।"),
            revEn = listOf("Break the ice = initiate conversation; Piece of cake = very easy; Under the weather = slightly ill.", "Atheist = does not believe in God; Philanthropist = lover of mankind."),
            revHi = listOf("'Under the weather' का अर्थ अस्वस्थ महसूस करना होता है।")
        ),
        nonTechChapter(
            id = "lang_hindi_varnmala_sandhi",
            subjectId = "english_hindi",
            unitName = "Unit 2: सामान्य हिंदी (General Hindi — MP Group 5 / State Exams)",
            order = 5,
            titleEn = "Hindi Varnmala, Sandhi (Swar, Vyanjan, Visarg) & Vartani Shuddhi",
            titleHi = "हिंदी वर्णमाला, संधि (स्वर, व्यंजन, विसर्ग) एवं वर्तनी शुद्धि",
            summaryEn = "हिंदी वर्णमाला (52 वर्ण: 11 स्वर, 33 व्यंजन, 4 संयुक्त व्यंजन क्ष-त्र-ज्ञ-श्र, अनुस्वार/विसर्ग, उच्चारण स्थान — कंठ्य, तालव्य, मूर्धन्य, दन्त्य, ओष्ठ्य), संधि के 3 भेद (स्वर संधि के 5 उपभेद: दीर्घ, गुण, वृद्धि, यण, अयादि; व्यंजन व विसर्ग संधि) एवं वर्तनी शुद्धि (उज्ज्वल, कवयित्री, आशीर्वाद, शृंगार)।",
            summaryHi = "वर्णमाला के 52 वर्ण, उच्चारण स्थान, स्वर संधि के 5 भेद (दीर्घ, गुण, वृद्धि, यण, अयादि), व्यंजन व विसर्ग संधि तथा शुद्ध वर्तनी।",
            principleEn = "दो निकटवर्ती वर्णों के मेल से उत्पन्न विकार को 'संधि' कहते हैं। स्वर संधि 5 प्रकार की होती है: दीर्घ (आ/ई/ऊ), गुण (ए/ओ/अर्), वृद्धि (ऐ/औ), यण (य्/व्/र्) और अयादि (अय्/आय्/अव्/आव्)।",
            principleHi = "वर्णों के मेल को संधि कहते हैं। संयुक्त व्यंजन: क्ष (क्+ष), त्र (त्+र), ज्ञ (ज्+ञ), श्र (श्+र)।",
            procedureEn = "MP Group 5 एवं राज्य स्तरीय परीक्षाओं में बार-बार आने वाली शुद्ध वर्तनी (उज्ज्वल, कवयित्री, ज्योत्स्ना, अनुग्रहीत, आशीर्वाद) का लिखित अभ्यास करें।",
            procedureHi = "संधि विच्छेद और शुद्ध वर्तनी (उज्ज्वल, कवयित्री, आशीर्वाद) का नियमित अभ्यास करें।",
            topicPairs = listOf(
                Triple("वर्णमाला, उच्चारण स्थान एवं संयुक्त व्यंजन", "वर्णमाला, उच्चारण स्थान एवं संयुक्त व्यंजन", listOf("क वर्ग (कंठ्य), च (तालव्य), ट (मूर्धन्य), त (दन्त्य), प (ओष्ठ्य)" to "क-कंठ्य, च-तालव्य, ट-मूर्धन्य, त-दन्त्य, प-ओष्ठ्य", "संयुक्त व्यंजन: क्ष = क्+ष | त्र = त्+र | ज्ञ = ज्+ञ | श्र = श्+र" to "क्ष, त्र, ज्ञ, श्र चार संयुक्त व्यंजन हैं")),
                Triple("संधि भेद एवं वर्तनी शुद्धि", "संधि भेद एवं वर्तनी शुद्धि", listOf("स्वर संधि (5): दीर्घ, गुण (महेश), वृद्धि (सदैव), यण (इत्यादि), अयादि (नयन)" to "दीर्घ, गुण, वृद्धि, यण एवं अयादि स्वर संधि", "शुद्ध वर्तनी: उज्ज्वल, कवयित्री, आशीर्वाद, ज्योत्स्ना, प्रादुर्भाव" to "उज्ज्वल (दो आधे ज), कवयित्री, आशीर्वाद"))
            ),
            hyEn = listOf("हिंदी वर्णमाला में कुल 52 वर्ण होते हैं (11 स्वर, 33 मूल व्यंजन, 4 संयुक्त व्यंजन)।", "ज्ञ = ज् + ञ तथा क्ष = क् + ष।", "सर्वाधिक पूछी जाने वाली शुद्ध वर्तनी: 'उज्ज्वल' (दोनों ज आधे), 'कवयित्री', 'आशीर्वाद', 'ज्योत्स्ना'।"),
            hyHi = listOf("उज्ज्वल में दोनों 'ज' आधे होते हैं; कवयित्री शुद्ध रूप है।", "स्वर संधि के 5 भेद: दीर्घ, गुण, वृद्धि, यण और अयादि।"),
            revEn = listOf("इत्यादि (इति + आदि) = यण संधि; सदैव (सदा + एव) = वृद्धि संधि; नमस्ते (नमः + ते) = विसर्ग संधि।", "अयोगवाह = अं (अनुस्वार) एवं अः (विसर्ग)।"),
            revHi = listOf("अं और अः को अयोगवाह वर्ण कहते हैं।"),
            examCodes = listOf("MP_GROUP_5", "NHM_STATE", "AIIMS_CRE"),
            scope = SyllabusScope.EXAM_SPECIFIC,
            sourceName = "MP ESB Group 5 / State MLT General Hindi Curriculum (Unverified Standard)"
        ),
        nonTechChapter(
            id = "lang_hindi_samas_upsarg_pratyay",
            subjectId = "english_hindi",
            unitName = "Unit 2: सामान्य हिंदी (General Hindi — MP Group 5 / State Exams)",
            order = 6,
            titleEn = "Hindi Samas (6 Types), Upsarg, Pratyay & Tatsam-Tadbhav",
            titleHi = "समास (6 भेद), उपसर्ग, प्रत्यय एवं तत्सम-तद्भव शब्द",
            summaryEn = "समास के 6 भेद (अव्ययीभाव, तत्पुरुष, कर्मधारय, द्विगु — संख्यावाची, द्वंद्व — योजक चिह्न, बहुव्रीहि — तीसरा अर्थ), उपसर्ग (शब्द के प्रारंभ में), प्रत्यय (शब्द के अंत में: कृत व तद्धित), एवं शब्द भेद (तत्सम, तद्भव, देशज, विदेशज)।",
            summaryHi = "समास के 6 प्रकार, उपसर्ग व प्रत्यय की पहचान तथा तत्सम-तद्भव, देशज व विदेशज शब्दों का वर्गीकरण।",
            principleEn = "दो या अधिक शब्दों के संक्षिप्त मेल को 'समास' कहते हैं। द्विगु समास में प्रथम पद संख्यावाचक (चौराहा, तिरंगा) और बहुव्रीहि में अन्य/तीसरा पद प्रधान (दशानन = रावण, पीतांबर = विष्णु) होता है।",
            principleHi = "उपसर्ग शब्द के आगे और प्रत्यय शब्द के पीछे जुड़कर नया अर्थ बनाते हैं। तत्सम शब्द संस्कृत के समान और तद्भव उनके परिवर्तित हिंदी रूप हैं।",
            procedureEn = "समास पहचानने हेतु पहले विग्रह करें: 'और/या' -> द्वंद्व; 'के समान/है जो' -> कर्मधारय; 'अन्य अर्थ' -> बहुव्रीहि; 'संख्या + समूह' -> द्विगु।",
            procedureHi = "विग्रह के आधार पर समास पहचानें (जैसे माता-पिता = द्वंद्व, यथाशक्ति = अव्ययीभाव)।",
            topicPairs = listOf(
                Triple("समास के 6 भेद एवं उदाहरण", "समास के 6 भेद एवं उदाहरण", listOf("अव्ययीभाव (यथाशक्ति, प्रतिदिन), तत्पुरुष (राजपुत्र), कर्मधारय (नीलकमल)" to "अव्ययीभाव, तत्पुरुष व कर्मधारय समास", "द्विगु (त्रिलोक, चौराहा), द्वंद्व (माता-पिता), बहुव्रीहि (लंबोदर, दशानन)" to "द्विगु (संख्या), द्वंद्व (दोनों प्रधान), बहुव्रीहि (तीसरा अर्थ)")),
                Triple("उपसर्ग, प्रत्यय एवं तत्सम-तद्भव", "उपसर्ग, प्रत्यय एवं तत्सम-तद्भव", listOf("उपसर्ग (प्रारंभ में: प्र, अनु, अति) | प्रत्यय (अंत में: आवट, इक, ता)" to "उपसर्ग आगे और प्रत्यय पीछे लगते हैं", "तत्सम -> तद्भव: अग्नि -> आग, क्षीर -> खीर, दुग्ध -> दूध, कर्पूर -> कपूर" to "प्रमुख तत्सम-तद्भव शब्द युग्म"))
            ),
            hyEn = listOf("समास के 6 मुख्य भेद हैं: अव्ययीभाव, तत्पुरुष, कर्मधारय, द्विगु, द्वंद्व और बहुव्रीहि।", "यदि किसी शब्द में द्विगु व बहुव्रीहि दोनों विकल्प हों और तीसरा विशिष्ट अर्थ निकले (जैसे दशानन, चतुर्भुज), तो बहुव्रीहि को प्राथमिकता दें।", "तत्सम शब्दों में प्रायः क्ष, त्र, ज्ञ, श्र, ऋ और 'व' का प्रयोग होता है।"),
            hyHi = listOf("द्विगु समास में पहला पद संख्यावाचक (चौराहा) और द्वंद्व में दोनों पद प्रधान (रात-दिन) होते हैं।", "दशानन व पीतांबर बहुव्रीहि समास के प्रमुख उदाहरण हैं।"),
            revEn = listOf("क्रिया के मूल रूप (धातु) में जुड़ने वाले प्रत्यय 'कृत प्रत्यय' और संज्ञा/विशेषण में जुड़ने वाले 'तद्धित प्रत्यय' कहलाते हैं।", "यथाशक्ति व आजीवन अव्ययीभाव समास हैं।"),
            revHi = listOf("यथाशक्ति, प्रतिदिन व आजन्म अव्ययीभाव समास के उदाहरण हैं।"),
            examCodes = listOf("MP_GROUP_5", "NHM_STATE", "AIIMS_CRE"),
            scope = SyllabusScope.EXAM_SPECIFIC,
            sourceName = "MP ESB Group 5 / State MLT General Hindi Curriculum (Unverified Standard)"
        ),
        nonTechChapter(
            id = "lang_hindi_vyakaran_karak",
            subjectId = "english_hindi",
            unitName = "Unit 2: सामान्य हिंदी (General Hindi — MP Group 5 / State Exams)",
            order = 7,
            titleEn = "Hindi Sangya, Sarvanam, Visheshan, Kriya, Kaal & Karak (8 Vibhakti)",
            titleHi = "संज्ञा, सर्वनाम, विशेषण, क्रिया, काल, कारक (8 भेद) एवं वाक्य शुद्धि",
            summaryEn = "संज्ञा के 5 भेद, सर्वनाम के 6 भेद, विशेषण के 4 भेद, सकर्मक बनाम अकर्मक क्रिया, कारक के 8 भेद व विभक्ति चिह्न (कर्ता ने, कर्म को, करण से, संप्रदान के लिए, अपादान से-अलग, संबंध का-के-की, अधिकरण में-पर, संबोधन हे-अरे), काल एवं वाक्य शुद्धि।",
            summaryHi = "संज्ञा, सर्वनाम, विशेषण, सकर्मक/अकर्मक क्रिया, 8 कारक (अपादान बनाम करण), वाच्य एवं वाक्य शुद्धि।",
            principleEn = "करण कारक ('से') साधन का बोध कराता है (कलम से लिखा), जबकि अपादान कारक ('से') अलगाव या भय का बोध कराता है (पेड़ से पत्ता गिरा, गंगा हिमालय से निकली)।",
            principleHi = "'से' चिह्न साधन हेतु करण कारक और अलग होने के भाव हेतु अपादान कारक होता है।",
            procedureEn = "क्रिया से पहले 'क्या' या 'किसको' प्रश्न पूछने पर उत्तर मिले तो सकर्मक क्रिया (राम आम खाता है), न मिले तो अकर्मक क्रिया (बच्चा सोता है)।",
            procedureHi = "'क्या/किसको' का उत्तर मिले तो सकर्मक क्रिया, अन्यथा अकर्मक क्रिया होती है।",
            topicPairs = listOf(
                Triple("संज्ञा, सर्वनाम, विशेषण एवं क्रिया", "संज्ञा, सर्वनाम, विशेषण एवं क्रिया", listOf("संज्ञा (5), सर्वनाम (6: पुरुषवाचक, निश्चयवाचक...), विशेषण (4)" to "संज्ञा 5, सर्वनाम 6 एवं विशेषण 4 प्रकार के होते हैं", "सकर्मक (कर्म सहित: पढ़ना, खाना) बनाम अकर्मक (सोना, हँसना, दौड़ना)" to "सकर्मक बनाम अकर्मक क्रिया")),
                Triple("कारक के 8 भेद एवं वाक्य शुद्धि", "कारक के 8 भेद एवं वाक्य शुद्धि", listOf("करण (साधन: चाकू से काटा) बनाम अपादान (अलगाव: पेड़ से पत्ता गिरा)" to "करण (साधन) बनाम अपादान (अलगाव)", "वाक्य अशुद्धि: 'अनेकों' गलत -> शुद्ध 'अनेक'; 'एक गिलास गर्म गाय का दूध' -> 'गाय का एक गिलास गर्म दूध'" to "प्रमुख वाक्य शुद्धि उदाहरण"))
            ),
            hyEn = listOf("हिंदी में कारक के 8 भेद होते हैं; 'पेड़ से पत्ता गिरा' में अपादान कारक (अलगाव) है।", "हिंदी में 'अनेकों' शब्द सदैव अशुद्ध है — शुद्ध शब्द केवल 'अनेक' है।", "हँसना, रोना, सोना और दौड़ना अकर्मक क्रियाएं हैं।"),
            hyHi = listOf("'पेड़ से पत्ता गिरा' में अपादान कारक और 'कलम से लिखा' में करण कारक होता है।", "'अनेकों' अशुद्ध प्रयोग है; 'अनेक' स्वयं बहुवचन है।"),
            revEn = listOf("वाच्य के 3 भेद: कर्तृवाच्य, कर्मवाच्य और भाववाच्य।", "प्राण, दर्शन, आँसू और हस्ताक्षर सदैव बहुवचन में प्रयुक्त होते हैं।"),
            revHi = listOf("प्राण, दर्शन, आँसू व हस्ताक्षर सदैव बहुवचन शब्द हैं।"),
            examCodes = listOf("MP_GROUP_5", "NHM_STATE", "AIIMS_CRE"),
            scope = SyllabusScope.EXAM_SPECIFIC,
            sourceName = "MP ESB Group 5 / State MLT General Hindi Curriculum (Unverified Standard)"
        ),
        nonTechChapter(
            id = "lang_hindi_vocab_ras_alankar",
            subjectId = "english_hindi",
            unitName = "Unit 2: सामान्य हिंदी (General Hindi — MP Group 5 / State Exams)",
            order = 8,
            titleEn = "Hindi Paryayvachi, Vilom, Muhavare, Ras, Chhand & Alankar",
            titleHi = "पर्यायवाची, विलोम, मुहावरे-लोकोक्ति, वाक्यांश, रस, छंद एवं अलंकार",
            summaryEn = "प्रमुख पर्यायवाची (कमल, जल, सूर्य, अग्नि, अमृत), विलोम शब्द, वाक्यांश के लिए एक शब्द, मुहावरे बनाम लोकोक्ति, रस के स्थायी भाव (शृंगार-रति, वीर-उत्साह, करुण-शोक, हास्य-हास, शांत-निर्वेद), प्रमुख छंद (दोहा 13-11, चौपाई 16 मात्राएं), एवं अलंकार (अनुप्रास, यमक, श्लेष, उपमा, रूपक, उत्प्रेक्षा)।",
            summaryHi = "पर्यायवाची, विलोम, मुहावरे, रस व स्थायी भाव, दोहा/चौपाई छंद तथा प्रमुख शब्दालंकार व अर्थालंकार।",
            principleEn = "उपमा अलंकार में सा/सी/से/सम/सरिस वाचक शब्द आते हैं; उत्प्रेक्षा में मनु/मानो/जनु/जानो आता है; यमक में एक ही शब्द दो बार भिन्न अर्थ में आता है (कनक-कनक ते सौ गुनी)।",
            principleHi = "सा-सी-से = उपमा; मनु-मानो-जनु-जानो = उत्प्रेक्षा; वर्ण आवृत्ति = अनुप्रास; एक शब्द के अनेक अर्थ = श्लेष।",
            procedureEn = "जल के पर्यायवाची में 'ज' जोड़ने पर कमल (जलज, नीरज, पंकज), 'द' जोड़ने पर बादल (जलद, नीरद) और 'धि' जोड़ने पर समुद्र (जलधि, नीरधि) बनता है!",
            procedureHi = "जल + ज = कमल, जल + द = बादल, जल + धि = समुद्र — इस सूत्र से दर्जनों पर्यायवाची तुरंत याद होते हैं।",
            topicPairs = listOf(
                Triple("पर्यायवाची, विलोम, एक शब्द एवं मुहावरे", "पर्यायवाची, विलोम एवं मुहावरे", listOf("जलज/पंकज (कमल) | जलद/नीरद (बादल) | जलधि/वारिधि (समुद्र)" to "ज = कमल, द = बादल, धि = समुद्र सूत्र", "मुहावरा वाक्यांश है ('ना' अंत में: नौ दो ग्यारह होना); लोकोक्ति पूर्ण वाक्य है" to "मुहावरा बनाम लोकोक्ति अंतर")),
                Triple("रस, छंद एवं अलंकार पहचान", "रस, छंद एवं अलंकार पहचान", listOf("शृंगार रस = रसराज (स्थायी भाव: रति); शांत रस = निर्वेद" to "रसराज = शृंगार (रति); शांत = निर्वेद", "दोहा (13-11 मात्रा) | चौपाई (16 मात्रा) | यमक, श्लेष, उपमा, उत्प्रेक्षा" to "दोहा (13-11), चौपाई (16), उपमा (सा-सी-से), उत्प्रेक्षा (मानो-जानो)"))
            ),
            hyEn = listOf("शृंगार रस को 'रसराज' कहा जाता है (स्थायी भाव: रति); कुल प्रमुख रस 9 (भरतमुनि के अनुसार 8)।", "चौपाई सम मात्रिक छंद है जिसके प्रत्येक चरण में 16 मात्राएं होती हैं; दोहा में 13-11 मात्राएं होती हैं।", "'कनक कनक ते सौ गुनी' यमक अलंकार का प्रसिद्ध उदाहरण है (सोना व धतूरा)।"),
            hyHi = listOf("शृंगार रस को रसराज कहते हैं; चौपाई के प्रत्येक चरण में 16 मात्राएं होती हैं।", "मनु-मानो-जनु-जानो आने पर उत्प्रेक्षा अलंकार और सा-सी-से आने पर उपमा अलंकार होता है।"),
            revEn = listOf("जल + ज = कमल; जल + द = बादल; जल + धि = समुद्र।", "अतिशयोक्ति अलंकार में किसी बात को बहुत बढ़ा-चढ़ाकर कहा जाता है।"),
            revHi = listOf("दोहा का ठीक उल्टा 'सोरठा' छंद (11-13 मात्राएं) होता है।"),
            examCodes = listOf("MP_GROUP_5", "NHM_STATE", "AIIMS_CRE"),
            scope = SyllabusScope.EXAM_SPECIFIC,
            sourceName = "MP ESB Group 5 / State MLT General Hindi Curriculum (Unverified Standard)"
        )
    )
}
