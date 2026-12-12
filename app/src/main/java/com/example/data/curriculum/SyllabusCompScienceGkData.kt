package com.example.data.curriculum

import com.example.data.model.ALL_MLT_EXAM_CODES
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope
import com.example.data.model.SyllabusVerificationStatus

/**
 * Complete expanded syllabus for Non-Technical Subjects 13, 14, and 15:
 * - Subject 13: Computer Knowledge (8 chapters)
 * - Subject 14: General Science (8 chapters)
 * - Subject 15: General Knowledge (8 chapters)
 */
object SyllabusCompScienceGkData {

    internal fun nonTechChapter(
        id: String,
        subjectId: String,
        unitName: String,
        order: Int,
        titleEn: String,
        titleHi: String,
        summaryEn: String,
        summaryHi: String,
        principleEn: String,
        principleHi: String,
        procedureEn: String,
        procedureHi: String,
        topicPairs: List<Triple<String, String, List<Pair<String, String>>>>,
        hyEn: List<String>,
        hyHi: List<String>,
        revEn: List<String>,
        revHi: List<String>,
        examCodes: List<String> = ALL_MLT_EXAM_CODES,
        scope: SyllabusScope = SyllabusScope.GENERAL_APTITUDE,
        sourceName: String = "Standard Indian Government MLT General Aptitude Curriculum"
    ): SyllabusChapter = masterChapter(
        id = id,
        subjectId = subjectId,
        unitName = unitName,
        orderIndex = order,
        titleEn = titleEn,
        titleHi = titleHi,
        summaryEn = summaryEn,
        summaryHi = summaryHi,
        principleEn = principleEn,
        principleHi = principleHi,
        procedureEn = procedureEn,
        procedureHi = procedureHi,
        topics = topicPairs.mapIndexed { i, (tEn, tHi, subs) ->
            topicNode("${id}_t${i + 1}", tEn, tHi, summaryEn.take(160), summaryHi.take(160), subs)
        },
        highYieldPointsEn = hyEn,
        highYieldPointsHi = hyHi,
        revisionNotesEn = revEn,
        revisionNotesHi = revHi,
        examCodes = examCodes,
        syllabusScope = scope,
        verificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
        sourceName = sourceName
    )

    val chapters: List<SyllabusChapter> = listOf(
        // ================= SUBJECT 13: COMPUTER KNOWLEDGE (8 CHAPTERS) =================
        nonTechChapter(
            id = "comp_basics_lis_ms_office",
            subjectId = "computer_knowledge",
            unitName = "Unit 1: Computer Fundamentals & LIS",
            order = 1,
            titleEn = "Computer Fundamentals, Hardware, Memory Hierarchy & LIS",
            titleHi = "कंप्यूटर मूल बातें, हार्डवेयर, मेमोरी एवं लैब सूचना प्रणाली (LIS)",
            summaryEn = "CPU (ALU + CU + Registers), Input/Output devices, Memory hierarchy (Cache > RAM volatile > ROM non-volatile > SSD/HDD), Binary/Byte units (1 KB = 1024 Bytes), and Laboratory Information System (LIS) bidirectional analyzer interfacing & barcode tracking.",
            summaryHi = "CPU (ALU, CU), इनपुट/आउटपुट डिवाइस, मेमोरी (RAM अस्थायी, ROM स्थायी, कैश), बाइट इकाइयाँ एवं LIS (बायडायरेक्शनल इंटरफेसिंग व बारकोड)।",
            principleEn = "RAM (Random Access Memory) is volatile working memory cleared on power-off; ROM (Read Only Memory) holds permanent BIOS/UEFI boot firmware. Bidirectional LIS sends test orders to analyzers and receives verified results automatically.",
            principleHi = "RAM अस्थायी (वोलाटाइल) और ROM स्थायी मेमोरी है। LIS बारकोड के माध्यम से एनालाइजर को ऑर्डर भेजता व रिपोर्ट प्राप्त करता है।",
            procedureEn = "Differentiate 1 Nibble = 4 bits, 1 Byte = 8 bits, 1 KB = 1024 Bytes; verify LIS patient UHID & accession barcode before authorizing electronic reports.",
            procedureHi = "1 निबल = 4 बिट, 1 बाइट = 8 बिट, 1 KB = 1024 बाइट याद रखें; LIS रिपोर्ट से पहले UHID व बारकोड जांचें।",
            topicPairs = listOf(
                Triple("CPU, Input/Output & Memory Units", "CPU, इनपुट/आउटपुट एवं मेमोरी इकाइयाँ", listOf("1 Byte = 8 bits | 1 Nibble = 4 bits | 1 KB = 1024 Bytes" to "1 बाइट = 8 बिट | 1 निबल = 4 बिट | 1 KB = 1024 बाइट", "Cache (Fastest) -> RAM (Volatile) -> ROM (BIOS) -> SSD/HDD" to "कैश (सबसे तेज) -> RAM (अस्थायी) -> ROM (स्थायी)")),
                Triple("Laboratory Information System (LIS)", "लैब सूचना प्रणाली (LIS) एवं बारकोड", listOf("Bidirectional interface eliminates manual transcription errors" to "बायडायरेक्शनल LIS मैनुअल टाइपिंग त्रुटियाँ समाप्त करता है", "HL7 / ASTM communication protocols between analyzer & LIS" to "एनालाइजर व LIS के बीच HL7 / ASTM प्रोटोकॉल"))
            ),
            hyEn = listOf("RAM is volatile memory; ROM & SSD/HDD are non-volatile; Cache (SRAM) is fastest next to CPU registers.", "1 Nibble = 4 bits; 1 Byte = 8 bits; 1 Kilobyte (KB) = 1024 Bytes.", "Bidirectional LIS interfacing dramatically reduces post-analytical transcription errors."),
            hyHi = listOf("RAM अस्थायी (Volatile) और ROM स्थायी मेमोरी होती है।", "1 बाइट = 8 बिट और 1 निबल = 4 बिट होते हैं।"),
            revEn = listOf("Father of Computer = Charles Babbage; ALU performs arithmetic & logical operations.", "HL7 (Health Level 7) is the global healthcare electronic data exchange standard."),
            revHi = listOf("कंप्यूटर के जनक चार्ल्स बैबेज हैं।")
        ),
        nonTechChapter(
            id = "comp_os_software",
            subjectId = "computer_knowledge",
            unitName = "Unit 1: Computer Fundamentals & LIS",
            order = 2,
            titleEn = "Operating Systems, System vs Application Software & File Extensions",
            titleHi = "ऑपरेटिंग सिस्टम, सिस्टम बनाम एप्लिकेशन सॉफ्टवेयर एवं फाइल एक्सटेंशन",
            summaryEn = "OS functions (Process, Memory, File, Device management), Windows/Linux/Android/macOS, Open-source vs Proprietary, Booting (Cold vs Warm boot), Utility software, and standard File Extensions (.docx, .xlsx, .pptx, .pdf, .csv, .exe, .jpg).",
            summaryHi = "ऑपरेटिंग सिस्टम के कार्य, विंडोज/लिनक्स/एंड्रॉइड, कोल्ड/वार्म बूटिंग, सॉफ्टवेयर के प्रकार एवं प्रमुख फाइल एक्सटेंशन (.docx, .xlsx, .pdf)।",
            principleEn = "Operating System is system software acting as the interface between user applications and computer hardware. Cold boot starts from power-off; Warm boot restarts via Ctrl+Alt+Del / Restart.",
            principleHi = "ऑपरेटिंग सिस्टम उपयोगकर्ता और हार्डवेयर के बीच सेतु का कार्य करता है। कोल्ड बूट बंद सिस्टम को चालू करना है।",
            procedureEn = "Use Windows File Explorer & Task Manager (Ctrl+Shift+Esc) for troubleshooting frozen LIS terminals.",
            procedureHi = "हैंग हुए LIS कंप्यूटर हेतु टास्क मैनेजर (Ctrl+Shift+Esc) का उपयोग करें।",
            topicPairs = listOf(
                Triple("Operating Systems & Booting", "ऑपरेटिंग सिस्टम एवं बूटिंग", listOf("Linux is open-source; Windows/macOS are proprietary" to "लिनक्स ओपन-सोर्स और विंडोज प्रोप्राइटरी OS है", "BIOS/UEFI performs POST (Power-On Self-Test) during boot" to "बूटिंग के समय BIOS द्वारा POST (सेल्फ टेस्ट) होता है")),
                Triple("Common File Extensions", "प्रमुख फाइल एक्सटेंशन", listOf(".docx (Word), .xlsx (Excel), .pptx (PowerPoint), .pdf (Portable Document)" to ".docx (वर्ड), .xlsx (एक्सेल), .pptx (पावरपॉइंट), .pdf", ".csv (Lab QC export), .zip (Compressed), .exe (Executable)" to ".csv (डेटा), .zip (कंप्रेस्ड), .exe (प्रोग्राम)"))
            ),
            hyEn = listOf("POST stands for Power-On Self-Test executed by BIOS/UEFI at startup.", "Linux is an open-source operating system; Task Manager shortcut in Windows is Ctrl + Shift + Esc.", "PDF stands for Portable Document Format."),
            hyHi = listOf("POST का पूरा नाम Power-On Self-Test है।", "विंडोज में टास्क मैनेजर खोलने की शॉर्टकट कुंजी Ctrl+Shift+Esc है।"),
            revEn = listOf("Compiler translates entire high-level program at once; Interpreter translates line by line.", "GUI = Graphical User Interface."),
            revHi = listOf("कंपाइलर पूरे प्रोग्राम को एक साथ और इंटरप्रेटर पंक्ति-दर-पंक्ति अनुवाद करता है।")
        ),
        nonTechChapter(
            id = "comp_ms_word",
            subjectId = "computer_knowledge",
            unitName = "Unit 2: MS Office Suite",
            order = 3,
            titleEn = "MS Word: Formatting, Mail Merge, Header/Footer & Essential Shortcuts",
            titleHi = "MS Word: फॉर्मेटिंग, मेल मर्ज, हेडर/फुटर एवं प्रमुख शॉर्टकट कुंजियाँ",
            summaryEn = "MS Word Ribbon tabs, Page Setup (Portrait/Landscape, Margins), Header/Footer, Mail Merge (patient report letters), Spell Check (F7), Track Changes, Find & Replace (Ctrl+H), and essential keyboard shortcuts.",
            summaryHi = "MS Word रिबन, पेज सेटअप, मेल मर्ज, स्पेल चेक (F7), फाइंड-रिप्लेस (Ctrl+H) एवं परीक्षा में पूछे जाने वाले शॉर्टकट।",
            principleEn = "Mail Merge merges a single Word document template with a structured recipient list (Excel/CSV) to generate bulk personalized documents/lab notices automatically.",
            principleHi = "मेल मर्ज द्वारा एक ही टेम्पलेट को डेटा सूची (एक्सेल) से जोड़कर अनेक व्यक्तिगत पत्र/नोटिस तैयार किए जाते हैं।",
            procedureEn = "Master high-frequency exam shortcuts: Ctrl+C/V/X, Ctrl+Z (Undo), Ctrl+Y (Redo), Ctrl+S (Save), Ctrl+P (Print), Ctrl+F (Find), Ctrl+H (Replace), Ctrl+K (Hyperlink), F7 (Spelling), F12 (Save As).",
            procedureHi = "Ctrl+Z (अंडू), Ctrl+Y (रीडू), Ctrl+H (रिप्लेस), Ctrl+K (हाइपरलिंक), F7 (स्पेलिंग) व F12 (सेव एज) शॉर्टकट याद रखें।",
            topicPairs = listOf(
                Triple("Word Features & Mail Merge", "वर्ड फीचर्स एवं मेल मर्ज", listOf("Portrait (default vertical) vs Landscape; Gutter margin for binding" to "पोर्ट्रेट/लैंडस्केप एवं बाइंडिंग हेतु गटर मार्जिन", "Superscript (Ctrl+Shift++) & Subscript (Ctrl+=) for chemical formulas" to "रासायनिक सूत्र हेतु सबस्क्रिप्ट (Ctrl+=) व सुपरस्क्रिप्ट")),
                Triple("High-Yield Word Shortcuts", "महत्वपूर्ण MS Word शॉर्टकट", listOf("Ctrl+K = Hyperlink | Ctrl+H = Find & Replace | Ctrl+J = Justify" to "Ctrl+K हाइपरलिंक | Ctrl+H रिप्लेस | Ctrl+J जस्टिफाई", "F7 = Spell & Grammar Check | F12 = Save As" to "F7 स्पेलिंग जांच | F12 सेव एज"))
            ),
            hyEn = listOf("Ctrl + K inserts a Hyperlink; Ctrl + H opens Find & Replace; F7 runs Spelling & Grammar check.", "Gutter Margin adds extra space on the binding edge of printed SOP manuals.", "F12 opens the 'Save As' dialog box in MS Office."),
            hyHi = listOf("Ctrl+K हाइपरलिंक, Ctrl+H रिप्लेस और F7 स्पेलिंग जांच के लिए उपयोग होता है।", "गटर मार्जिन बाइंडिंग के लिए अतिरिक्त स्थान छोड़ता है।"),
            revEn = listOf("Default MS Word extension = .docx; Line spacing 1.5 = Ctrl + 5.", "Ctrl + Enter inserts a manual Page Break."),
            revHi = listOf("Ctrl+Enter से नया पेज ब्रेक डाला जाता है।")
        ),
        nonTechChapter(
            id = "comp_ms_excel",
            subjectId = "computer_knowledge",
            unitName = "Unit 2: MS Office Suite",
            order = 4,
            titleEn = "MS Excel: Spreadsheets, Formulas (MEAN/STDEV/IF/VLOOKUP) & QC Charts",
            titleHi = "MS Excel: स्प्रेडशीट, फॉर्मूले (AVERAGE/STDEV/IF) एवं QC चार्ट",
            summaryEn = "Workbook vs Worksheet, Cell addressing (Relative A1, Absolute \$A\$1), Formula syntax (always starts with '='), Lab QC functions (AVERAGE, STDEV, SUM, COUNT, MIN, MAX, IF, VLOOKUP), Filtering/Sorting, and Levey-Jennings Line Charts.",
            summaryHi = "वर्कबुक/वर्कशीट, सेल रेफरेंस (\$A\$1), '=' से शुरू होने वाले फॉर्मूले (AVERAGE, STDEV, SUM, IF, VLOOKUP) तथा LJ चार्ट निर्माण।",
            principleEn = "Every MS Excel formula MUST begin with an equals sign ('='). Absolute cell reference (\$A\$1) locks row and column when copying formulas across QC spreadsheets.",
            principleHi = "एक्सेल में हर फॉर्मूला '=' चिह्न से शुरू होता है। \$A\$1 एब्सोल्यूट रेफरेंस सेल को लॉक कर देता है।",
            procedureEn = "Calculate lab IQC Mean via =AVERAGE(B2:B21), SD via =STDEV(B2:B21), and CV% via =(SD_cell/Mean_cell)*100 directly in Excel.",
            procedureHi = "एक्सेल में IQC Mean हेतु =AVERAGE(B2:B21) और SD हेतु =STDEV(B2:B21) का उपयोग करें।",
            topicPairs = listOf(
                Triple("Cell References & Core Formulas", "सेल रेफरेंस एवं प्रमुख फॉर्मूले", listOf("Every formula starts with '='; Absolute ref uses '$' (e.g., \$B\$2)" to "फॉर्मूला '=' से शुरू होता है; लॉक करने हेतु '$' (\$B\$2)", "=SUM(), =AVERAGE(), =STDEV(), =COUNT(), =IF(), =VLOOKUP()" to "SUM, AVERAGE, STDEV, COUNT, IF एवं VLOOKUP")),
                Triple("Excel Structure & QC Charts", "एक्सेल संरचना एवं QC चार्ट", listOf("Rows = Numbers (1,2,3..); Columns = Letters (A,B,C..); Active cell" to "रो = संख्याएं; कॉलम = अक्षर (A, B, C)", "Line charts visualize Levey-Jennings IQC trends in laboratories" to "लाइन चार्ट से लेवी-जेनिंग्स IQC ट्रेंड बनाए जाते हैं"))
            ),
            hyEn = listOf("Every formula in MS Excel begins with the '=' (equals) sign.", "Dollar sign ($) creates an Absolute Reference (e.g., \$A\$1) that stays fixed when copied.", "Default MS Excel workbook file extension is .xlsx; intersection of a row and column is called a Cell."),
            hyHi = listOf("MS Excel में प्रत्येक फॉर्मूला '=' चिह्न से प्रारंभ होता है।", "रो और कॉलम के कटान बिंदु को 'सेल' (Cell) कहते हैं।"),
            revEn = listOf("F2 edits the active cell; Shift+F11 inserts a new worksheet.", "Count total numeric cells = COUNT(); non-empty cells = COUNTA()."),
            revHi = listOf("F2 कुंजी से सक्रिय सेल को एडिट किया जाता है।")
        ),
        nonTechChapter(
            id = "comp_ms_powerpoint",
            subjectId = "computer_knowledge",
            unitName = "Unit 2: MS Office Suite",
            order = 5,
            titleEn = "MS PowerPoint, Slide Shows & Scientific Presentations",
            titleHi = "MS PowerPoint, स्लाइड शो एवं प्रेजेंटेशन",
            summaryEn = "Slides, Layouts, Slide Master (uniform lab branding), Slide Transitions vs Object Animations, Views (Normal, Slide Sorter, Notes Page, Reading), and Shortcuts (F5 Start from beginning, Shift+F5 Start from current slide, Ctrl+M New slide, Ctrl+D Duplicate).",
            summaryHi = "स्लाइड लेआउट, स्लाइड मास्टर, ट्रांजिशन बनाम एनीमेशन तथा प्रमुख शॉर्टकट (F5, Shift+F5, Ctrl+M)।",
            principleEn = "Transitions apply visual effects BETWEEN slides; Animations apply motion to text/images INSIDE a slide. Slide Master updates fonts/logos across all slides simultaneously.",
            principleHi = "ट्रांजिशन दो स्लाइड्स के बीच और एनीमेशन स्लाइड के अंदर के टेक्स्ट/चित्र पर लागू होता है।",
            procedureEn = "Press F5 to start presentation from Slide 1, Shift+F5 from the current slide, Esc to exit slideshow, and Ctrl+M to insert a new slide.",
            procedureHi = "पहली स्लाइड से शो हेतु F5, वर्तमान स्लाइड से Shift+F5 और नई स्लाइड जोड़ने हेतु Ctrl+M दबाएं।",
            topicPairs = listOf(
                Triple("PowerPoint Shortcuts & Views", "पावरपॉइंट शॉर्टकट एवं व्यू", listOf("F5 = Slideshow from start | Shift+F5 = From current slide" to "F5 = शुरुआत से स्लाइड शो | Shift+F5 = वर्तमान स्लाइड से", "Ctrl+M = Insert NEW slide (NOT Ctrl+N, which creates a new presentation!)" to "Ctrl+M = नई स्लाइड जोड़ना (Ctrl+N नया प्रेजेंटेशन बनाता है)")),
                Triple("Transitions, Animations & Slide Master", "ट्रांजिशन, एनीमेशन एवं स्लाइड मास्टर", listOf("Slide Sorter view shows thumbnails to reorder slides easily" to "स्लाइड सॉर्टर व्यू में सभी स्लाइड छोटे रूप में दिखती हैं", "Default file extension = .pptx" to "डिफ़ॉल्ट एक्सटेंशन = .pptx"))
            ),
            hyEn = listOf("Ctrl + M inserts a New Slide in MS PowerPoint (Ctrl + N opens a new presentation file).", "F5 launches Slideshow from Slide 1; Shift + F5 starts from the current slide.", "Transitions animate slide-to-slide changes; Animations move individual objects on a slide."),
            hyHi = listOf("MS PowerPoint में नई स्लाइड जोड़ने हेतु Ctrl+M और स्लाइड शो शुरू करने हेतु F5 दबाते हैं।", "Shift+F5 वर्तमान स्लाइड से प्रेजेंटेशन शुरू करता है।"),
            revEn = listOf("Press 'B' during a slideshow for a Black screen; 'W' for a White screen.", "Esc exits the running slideshow."),
            revHi = listOf("स्लाइड शो बंद करने हेतु Esc कुंजी दबाते हैं।")
        ),
        nonTechChapter(
            id = "comp_internet_networking",
            subjectId = "computer_knowledge",
            unitName = "Unit 3: Networking, Internet & Cybersecurity",
            order = 6,
            titleEn = "Computer Networks (LAN/WAN), Internet, Email & Web Protocols",
            titleHi = "कंप्यूटर नेटवर्क (LAN/WAN), इंटरनेट, ईमेल एवं वेब प्रोटोकॉल",
            summaryEn = "LAN, MAN, WAN, Network devices (Modem, Router, Switch, Hub), IP address & DNS, HTTP vs HTTPS (SSL/TLS secure), TCP/IP, Email protocols (SMTP sending, POP3/IMAP receiving), CC vs BCC, URL structure, and Search engines vs Web browsers.",
            summaryHi = "LAN/MAN/WAN, राउटर/मॉडेम, IP व DNS, HTTP/HTTPS, ईमेल प्रोटोकॉल (SMTP, IMAP, POP3), CC बनाम BCC तथा ब्राउजर व सर्च इंजन।",
            principleEn = "DNS (Domain Name System) translates human-readable website names into numeric IP addresses. HTTPS encrypts web traffic with SSL/TLS (padlock icon). BCC (Blind Carbon Copy) hides recipient emails from other recipients.",
            principleHi = "DNS वेबसाइट के नाम को IP एड्रेस में बदलता है। HTTPS डेटा को एन्क्रिप्ट कर सुरक्षित रखता है। BCC में अन्य प्राप्तकर्ताओं के ईमेल छिपे रहते हैं।",
            procedureEn = "Use BCC when emailing multiple lab recipients to protect privacy; verify HTTPS before logging into hospital HMIS/ABDM portals.",
            procedureHi = "रोगी गोपनीयता हेतु ईमेल में BCC और ऑनलाइन HMIS पोर्टल पर हमेशा HTTPS जांचें।",
            topicPairs = listOf(
                Triple("Networks, IP, DNS & Protocols", "नेटवर्क, IP, DNS एवं प्रोटोकॉल", listOf("LAN (Hospital/Lab building) vs WAN (Internet)" to "LAN (एक भवन/लैब) बनाम WAN (इंटरनेट)", "HTTP (Port 80) vs HTTPS (Port 443 Secure); FTP (File Transfer)" to "HTTP (असुरक्षित) बनाम HTTPS (सुरक्षित); FTP")),
                Triple("Email Protocols & Browsers", "ईमेल प्रोटोकॉल एवं वेब ब्राउजर", listOf("SMTP = Sending Email | POP3 / IMAP = Receiving Email" to "SMTP = ईमेल भेजना | POP3 / IMAP = ईमेल प्राप्त करना", "Browser (Chrome, Firefox, Edge) vs Search Engine (Google, Bing)" to "ब्राउजर (क्रोम/एज) बनाम सर्च इंजन (गूगल)"))
            ),
            hyEn = listOf("SMTP (Simple Mail Transfer Protocol) sends email; POP3 and IMAP retrieve/receive emails.", "HTTPS stands for HyperText Transfer Protocol Secure (encrypted via SSL/TLS).", "BCC (Blind Carbon Copy) hides recipient email addresses from one another."),
            hyHi = listOf("ईमेल भेजने हेतु SMTP और प्राप्त करने हेतु POP3/IMAP प्रोटोकॉल उपयोग होता है।", "BCC (ब्लाइंड कार्बन कॉपी) अन्य प्राप्तकर्ताओं से ईमेल पते छिपाता है।"),
            revEn = listOf("URL = Uniform Resource Locator; Modem = Modulator-Demodulator.", "IPv4 = 32-bit address; IPv6 = 128-bit address."),
            revHi = listOf("मॉडेम का अर्थ मॉड्यूलेटर-डीमॉड्यूलेटर है।")
        ),
        nonTechChapter(
            id = "comp_cybersecurity_digital_health",
            subjectId = "computer_knowledge",
            unitName = "Unit 3: Networking, Internet & Cybersecurity",
            order = 7,
            titleEn = "Cybersecurity, Malware, Data Backup & Digital Health (ABDM / HMIS)",
            titleHi = "साइबर सुरक्षा, मैलवेयर, डेटा बैकअप एवं डिजिटल स्वास्थ्य (ABDM / HMIS)",
            summaryEn = "Cyber threats (Virus, Worm, Trojan Horse, Ransomware, Spyware, Phishing), Defenses (Firewall, Antivirus, Two-Factor Authentication 2FA, Strong Passwords, Automated Backups), and Indian Digital Health ecosystem (ABDM — Ayushman Bharat Digital Mission, ABHA 14-digit Health ID, e-Hospital / HMIS).",
            summaryHi = "मैलवेयर (वायरस, वर्म, ट्रोजन, रैनसमवेयर, फिशिंग), फायरवॉल, 2FA, डेटा बैकअप तथा आयुष्मान भारत डिजिटल मिशन (ABDM / ABHA 14-अंकीय ID)।",
            principleEn = "Firewall monitors and filters incoming/outgoing network traffic. Ransomware encrypts hospital/lab databases demanding ransom — prevented by regular offline backups and avoiding suspicious phishing links.",
            principleHi = "फायरवॉल अनधिकृत नेटवर्क ट्रैफिक रोकता है। रैनसमवेयर से बचने हेतु नियमित बैकअप और फिशिंग लिंक से सावधानी आवश्यक है।",
            procedureEn = "Lock LIS computers when stepping away (Win+L), never insert unknown personal USB drives into hospital analyzers, and link lab reports digitally to patient ABHA IDs where mandated.",
            procedureHi = "डेस्क छोड़ते समय कंप्यूटर लॉक (Win+L) करें और लैब एनालाइजर में अनजान USB पेन ड्राइव कभी न लगाएं।",
            topicPairs = listOf(
                Triple("Malware Types & Cyber Hygiene", "मैलवेयर के प्रकार एवं साइबर सुरक्षा", listOf("Phishing = Fraudulent email/SMS stealing passwords; Ransomware = Locks files" to "फिशिंग = नकली लिंक से पासवर्ड चोरी; रैनसमवेयर = फाइल लॉक", "Firewall + Antivirus + 2FA + Daily Backup protect LIS data" to "फायरवॉल, एंटीवायरस, 2FA व दैनिक बैकअप")),
                Triple("Indian Digital Health (ABDM / ABHA)", "डिजिटल स्वास्थ्य (ABDM / ABHA / HMIS)", listOf("ABHA (Ayushman Bharat Health Account) = 14-digit unique health ID" to "ABHA (आयुष्मान भारत हेल्थ अकाउंट) = 14-अंकीय ID", "HMIS = Hospital Management Information System" to "HMIS = हॉस्पिटल मैनेजमेंट इन्फॉर्मेशन सिस्टम"))
            ),
            hyEn = listOf("Phishing uses deceptive emails/messages to steal credentials; Trojan disguises malware as legitimate software.", "ABHA (Ayushman Bharat Health Account) is a 14-digit unique digital health ID under ABDM.", "Windows + L immediately locks a laboratory workstation screen."),
            hyHi = listOf("फिशिंग नकली संदेश/ईमेल द्वारा पासवर्ड चुराने की तकनीक है।", "ABHA (आयुष्मान भारत हेल्थ अकाउंट) 14 अंकों की डिजिटल स्वास्थ्य ID है।"),
            revEn = listOf("Worm self-replicates across networks without a host file; Virus needs a host file.", "Never share LIS login passwords with colleagues."),
            revHi = listOf("LIS का लॉगिन पासवर्ड कभी किसी के साथ साझा न करें।")
        ),
        nonTechChapter(
            id = "comp_abbreviations_dbms",
            subjectId = "computer_knowledge",
            unitName = "Unit 3: Networking, Internet & Cybersecurity",
            order = 8,
            titleEn = "Database Basics (DBMS), Cloud Storage & Top Exam Computer Abbreviations",
            titleHi = "डेटाबेस (DBMS), क्लाउड स्टोरेज एवं प्रमुख कंप्यूटर संक्षिप्त रूप",
            summaryEn = "DBMS concepts (Table, Row/Tuple, Column/Attribute, Primary Key — unique non-null identifier like UHID/Lab ID, SQL), Cloud computing (SaaS/PaaS/IaaS), and high-frequency Government Exam Computer Acronyms (CPU, RAM, ROM, BIOS, USB, HDMI, Wi-Fi, PDF, HTML, HTTP, VPN, QR, OCR, UPS).",
            summaryHi = "DBMS (टेबल, प्राइमरी की, SQL), क्लाउड कंप्यूटिंग एवं परीक्षा में बार-बार पूछे जाने वाले कंप्यूटर फुल-फॉर्म (CPU, BIOS, USB, HTML, VPN, UPS)।",
            principleEn = "A Primary Key uniquely identifies every row in a database table (no duplicates, no NULL values) — e.g., unique Sample Accession Number in an LIS database.",
            principleHi = "प्राइमरी की डेटाबेस टेबल की प्रत्येक पंक्ति की अद्वितीय पहचान करती है (जैसे लैब सैंपल नंबर) और यह कभी खाली (NULL) नहीं हो सकती।",
            procedureEn = "Memorize the top 25 government exam computer full-forms frequently tested in MP Group 5, AIIMS CRE, RRB, and ESIC.",
            procedureHi = "MP ग्रुप 5, AIIMS व RRB परीक्षाओं में पूछे जाने वाले प्रमुख कंप्यूटर फुल-फॉर्म नियमित दोहराएं।",
            topicPairs = listOf(
                Triple("DBMS & Primary Key Concepts", "डेटाबेस (DBMS) एवं प्राइमरी की", listOf("Primary Key = Unique + Non-Null (e.g., Patient UHID)" to "प्राइमरी की = अद्वितीय व गैर-रिक्त पहचान", "SQL = Structured Query Language for relational databases (RDBMS)" to "SQL = स्ट्रक्चर्ड क्वेरी लैंग्वेज")),
                Triple("Top Exam Computer Full-Forms", "परीक्षा हेतु प्रमुख कंप्यूटर फुल-फॉर्म", listOf("BIOS (Basic Input Output System), USB (Universal Serial Bus), UPS (Uninterruptible Power Supply)" to "BIOS, USB एवं UPS के पूर्ण रूप", "HTML (HyperText Markup Language), VPN (Virtual Private Network), QR (Quick Response)" to "HTML, VPN एवं QR कोड के पूर्ण रूप"))
            ),
            hyEn = listOf("Primary Key in a database must be UNIQUE and NOT NULL.", "UPS = Uninterruptible Power Supply; USB = Universal Serial Bus; BIOS = Basic Input Output System.", "HTML = HyperText Markup Language; SQL = Structured Query Language."),
            hyHi = listOf("डेटाबेस में प्राइमरी की सदैव अद्वितीय (Unique) और गैर-शून्य (Not Null) होती है।", "UPS = अनइंटरप्टिबल पावर सप्लाई; HTML = हाइपरटेक्स्ट मार्कअप लैंग्वेज।"),
            revEn = listOf("OCR = Optical Character Recognition; OMR = Optical Mark Recognition.", "PNG = Portable Network Graphics; JPEG = Joint Photographic Experts Group."),
            revHi = listOf("OMR = ऑप्टिकल मार्क रिकग्निशन; OCR = ऑप्टिकल कैरेक्टर रिकग्निशन।")
        ),

        // ================= SUBJECT 14: GENERAL SCIENCE (8 CHAPTERS) =================
        nonTechChapter(
            id = "gensci_physics_chem_bio",
            subjectId = "general_science",
            unitName = "Unit 1: Physics",
            order = 1,
            titleEn = "SI Units, Measurement, Motion, Force, Work, Energy & Pressure",
            titleHi = "SI मात्रक, मापन, गति, बल, कार्य, ऊर्जा एवं दाब",
            summaryEn = "7 Fundamental SI units (Meter, Kilogram, Second, Ampere, Kelvin, Mole, Candela), Scalar vs Vector quantities, Newton's 3 Laws of Motion, Work = F*d (Joule), Power (Watt), Kinetic & Potential Energy, Pressure = Force/Area (Pascal / mmHg), Archimedes buoyancy, and Atmospheric pressure (760 mmHg).",
            summaryHi = "7 मूल SI मात्रक, अदिश/सदिश राशियाँ, न्यूटन के गति नियम, कार्य (जूल), शक्ति (वाट), दाब (पास्कल/mmHg) एवं आर्किमिडीज सिद्धांत।",
            principleEn = "Newton's 1st Law = Inertia; 2nd Law = F = ma (Newton); 3rd Law = Equal & opposite reaction. 1 Atmosphere = 760 mmHg = 101.3 kPa.",
            principleHi = "न्यूटन का प्रथम नियम जड़त्व, द्वितीय F = ma और तृतीय क्रिया-प्रतिक्रिया है। 1 वायुमंडलीय दाब = 760 mmHg।",
            procedureEn = "Convert temperature scales rapidly: K = C + 273.15; F = (9/5)C + 32 (Normal body temp = 37 C = 98.6 F = 310.15 K; -40 C = -40 F!).",
            procedureHi = "तापमान रूपांतरण: 37 C = 98.6 F = 310 K; -40 C और -40 F बराबर होते हैं।",
            topicPairs = listOf(
                Triple("SI Units & Measuring Instruments", "SI मात्रक एवं मापक यंत्र", listOf("Force = Newton | Pressure = Pascal | Energy = Joule | Power = Watt" to "बल = न्यूटन | दाब = पास्कल | ऊर्जा = जूल | शक्ति = वाट", "Barometer (Atm pressure), Sphygmomanometer (BP), Hygrometer (Humidity)" to "बैरोमीटर (दाब), स्फिग्मोमैनोमीटर (BP), हाइग्रोमीटर (आर्द्रता)")),
                Triple("Temperature Conversions & Laws of Motion", "तापमान रूपांतरण एवं गति नियम", listOf("Normal Human Body Temp = 37 C = 98.6 F = 310 K" to "सामान्य शरीर तापमान = 37 C = 98.6 F", "-40 degrees is identical on both Celsius and Fahrenheit scales" to "-40 डिग्री पर सेल्सियस और फारेनहाइट समान होते हैं"))
            ),
            hyEn = listOf("Celsius and Fahrenheit scales show the exact same reading at -40 degrees.", "SI unit of Power is Watt (Joule/sec); Pressure is Pascal (N/m^2); Electric Current is Ampere.", "1 Horsepower (HP) = 746 Watts; Normal body temperature = 37 C (98.6 F)."),
            hyHi = listOf("-40 डिग्री पर सेल्सियस व फारेनहाइट पैमाने बराबर होते हैं।", "शक्ति का मात्रक वाट (1 HP = 746 वाट) और दाब का मात्रक पास्कल है।"),
            revEn = listOf("Scalar = Mass, Speed, Distance, Energy; Vector = Velocity, Force, Acceleration, Displacement.", "Lactometer measures milk purity/density; Hydrometer measures liquid specific gravity."),
            revHi = listOf("लैक्टोमीटर दूध की शुद्धता और हाइग्रोमीटर आर्द्रता मापता है।")
        ),
        nonTechChapter(
            id = "gensci_light_optics_sound",
            subjectId = "general_science",
            unitName = "Unit 1: Physics",
            order = 2,
            titleEn = "Light, Optics, Lenses, Human Eye Defects & Sound Waves",
            titleHi = "प्रकाश, प्रकाशिकी, लेंस, नेत्र दोष एवं ध्वनि तरंगें",
            summaryEn = "Speed of light (3 x 10^8 m/s), Reflection, Refraction (Snell's Law, Total Internal Reflection — Optical fibers/Endoscope), Concave vs Convex mirrors & lenses (Power P = 1/f in Diopters), Myopia (Concave lens) vs Hypermetropia (Convex lens) vs Astigmatism (Cylindrical), Visible spectrum (VIBGYOR 400-700 nm), and Sound (Ultrasonic > 20,000 Hz, Decibel).",
            summaryHi = "प्रकाश की चाल, पूर्ण आंतरिक परावर्तन (एंडोस्कोप), उत्तल/अवतल लेंस (डायोप्टर), निकट/दूर दृष्टि दोष, VIBGYOR (400-700 nm) एवं पराश्रव्य ध्वनि (>20 kHz)।",
            principleEn = "Myopia (Near-sightedness) is corrected by CONCAVE (diverging) lens; Hypermetropia (Far-sightedness) by CONVEX (converging) lens. Sound is a mechanical longitudinal wave (cannot travel in vacuum); audible range = 20 Hz to 20,000 Hz.",
            principleHi = "निकट दृष्टि दोष (मायोपिया) अवतल लेंस से और दूर दृष्टि दोष उत्तल लेंस से ठीक होता है। ध्वनि निर्वात में नहीं चल सकती (श्रव्य सीमा 20-20,000 Hz)।",
            procedureEn = "Relate optical physics to lab instruments: Microscope uses convex objective/eyepiece lenses; Spectrophotometer visible range is 400-700 nm; Ultrasound uses >20 kHz waves.",
            procedureHi = "माइक्रोस्कोप में उत्तल लेंस, स्पेक्ट्रोफोटोमीटर में 400-700 nm दृश्य प्रकाश व अल्ट्रासाउंड में >20 kHz तरंगें उपयोग होती हैं।",
            topicPairs = listOf(
                Triple("Optics, Lenses & Eye Corrections", "प्रकाशिकी, लेंस एवं नेत्र दोष सुधार", listOf("Myopia -> Concave lens | Hypermetropia -> Convex lens | Astigmatism -> Cylindrical" to "मायोपिया -> अवतल | हाइपरमेट्रोपिया -> उत्तल | एस्टिग्मेटिज्म -> बेलनाकार", "Total Internal Reflection (TIR): Endoscope, Optical Fiber, Mirage" to "पूर्ण आंतरिक परावर्तन: एंडोस्कोप एवं ऑप्टिकल फाइबर")),
                Triple("Electromagnetic Spectrum & Sound", "विद्युतचुंबकीय स्पेक्ट्रम एवं ध्वनि", listOf("Visible Light = 400 nm (Violet) to 700 nm (Red) — Red has longest wavelength" to "दृश्य प्रकाश 400-700 nm (लाल की तरंगदैर्घ्य सर्वाधिक)", "Audible sound = 20 Hz - 20 kHz; Ultrasound > 20 kHz; Loudness = Decibel (dB)" to "श्रव्य ध्वनि 20 Hz - 20 kHz; तीव्रता मात्रक डेसीबल (dB)"))
            ),
            hyEn = listOf("Myopia (short-sightedness) is corrected using a CONCAVE lens; Hypermetropia using a CONVEX lens.", "SI unit of Lens Power is Diopter (D = 1 / focal length in meters).", "Optical fibers and medical Endoscopes work on Total Internal Reflection (TIR)."),
            hyHi = listOf("निकट दृष्टि दोष हेतु अवतल लेंस और दूर दृष्टि दोष हेतु उत्तल लेंस उपयोग होता है।", "लेंस की क्षमता का मात्रक डायोप्टर (Diopter) है।"),
            revEn = listOf("Speed of sound is fastest in SOLIDS (steel) > liquids > gases; ZERO in vacuum.", "Blue sky is due to Rayleigh scattering of shorter blue wavelengths."),
            revHi = listOf("ध्वनि की चाल ठोस में सर्वाधिक और निर्वात में शून्य होती है।")
        ),
        nonTechChapter(
            id = "gensci_electricity_magnetism",
            subjectId = "general_science",
            unitName = "Unit 1: Physics",
            order = 3,
            titleEn = "Electricity, Ohm's Law, Circuits, Magnetism & X-Rays/Radioactivity",
            titleHi = "विद्युत, ओम का नियम, परिपथ, चुंबकत्व एवं एक्स-रे/रेडियोधर्मिता",
            summaryEn = "Ohm's Law (V = IR), Resistance (Ohm), Series vs Parallel circuits (Household wiring is Parallel), Electric Power (P = VI, 1 kWh = 1 Unit), Fuse wire (low melting point, Tin-Lead), AC (50 Hz in India, 220V) vs DC, Electromagnets, X-rays (Roentgen), and Alpha/Beta/Gamma radiation.",
            summaryHi = "ओम का नियम (V=IR), श्रेणी/समानांतर परिपथ (घरेलू समानांतर), विद्युत शक्ति (kWh), फ्यूज, भारत में 220V 50Hz AC एवं एक्स-रे/अल्फा-बीटा-गामा किरणें।",
            principleEn = "Ohm's Law: V = I x R. Domestic electrical outlets are wired in PARALLEL so every lab instrument gets full 220V independently. Gamma rays have the highest penetrating power among nuclear radiations.",
            principleHi = "ओम नियम V = IR। घरेलू व लैब परिपथ समानांतर (Parallel) क्रम में होते हैं। गामा किरणों की वेधन क्षमता सर्वाधिक होती है।",
            procedureEn = "Remember India mains AC supply = 220-230 V, 50 Hz; Earth wire is Green, Live is Red/Brown, Neutral is Black/Blue.",
            procedureHi = "भारत में घरेलू AC आपूर्ति 220V, 50Hz है; अर्थ वायर हरा होता है।",
            topicPairs = listOf(
                Triple("Ohm's Law, Circuits & Domestic Power", "ओम का नियम, परिपथ एवं विद्युत शक्ति", listOf("V = IR; Ammeter (Series, low R) vs Voltmeter (Parallel, high R)" to "अमीटर श्रेणीक्रम में; वोल्टमीटर समानांतर क्रम में जुड़ता है", "India AC supply = 220V, 50 Hz; 1 Unit = 1 kWh = 3.6 x 10^6 J" to "भारत AC = 220V, 50 Hz; 1 यूनिट = 1 kWh")),
                Triple("X-Rays & Nuclear Radiation", "एक्स-रे एवं नाभिकीय विकिरण", listOf("X-rays discovered by Wilhelm Roentgen (1895)" to "एक्स-रे की खोज विल्हेल्म रॉन्टजेन ने की", "Penetrating power: Gamma > Beta > Alpha | Ionizing power: Alpha > Beta > Gamma" to "वेधन क्षमता: गामा > बीटा > अल्फा"))
            ),
            hyEn = listOf("Domestic and laboratory electrical sockets are connected in PARALLEL (220V, 50 Hz in India).", "Ammeter measures Current (connected in Series); Voltmeter measures Voltage (connected in Parallel).", "Gamma rays have the highest penetrating power; X-rays were discovered by Wilhelm Roentgen."),
            hyHi = listOf("घरेलू विद्युत परिपथ समानांतर क्रम में (220V, 50 Hz) होते हैं।", "एक्स-रे की खोज रॉन्टजेन ने की और गामा किरणों की वेधन क्षमता सर्वाधिक होती है।"),
            revEn = listOf("Fuse wire has HIGH resistance and LOW melting point (connected in series with Live wire).", "Transformer works ONLY on AC (Alternating Current), not DC."),
            revHi = listOf("ट्रांसफॉर्मर केवल AC (प्रत्यावर्ती धारा) पर कार्य करता है।")
        ),
        nonTechChapter(
            id = "gensci_atomic_acids_bases",
            subjectId = "general_science",
            unitName = "Unit 2: Chemistry",
            order = 4,
            titleEn = "Atomic Structure, Periodic Table, Acids, Bases, pH & Salts",
            titleHi = "परमाणु संरचना, आवर्त सारणी, अम्ल, क्षार, pH एवं लवण",
            summaryEn = "Proton (+), Electron (-), Neutron (0); Atomic Number (Z = protons) vs Mass Number (A = p+n); Isotopes vs Isobars; Modern Periodic Table (Moseley — 18 groups, 7 periods); pH scale (0-14; Sorensen); Strong/Weak Acids & Bases; Indicators (Litmus, Phenolphthalein); and Important Salts (Baking soda, Washing soda, Bleaching powder, Plaster of Paris).",
            summaryHi = "प्रोटॉन/इलेक्ट्रॉन/न्यूट्रॉन, परमाणु क्रमांक, समस्थानिक, आधुनिक आवर्त सारणी, pH पैमाना (सोरेंसन), अम्ल/क्षार तथा प्रमुख लवण (बेकिंग/वाशिंग सोडा, ब्लीचिंग पाउडर)।",
            principleEn = "pH = -log[H+]. Acidic < 7 (turns Blue litmus Red), Neutral = 7 (pure water), Basic > 7 (turns Red litmus Blue). Isotopes have the SAME Atomic Number (protons) but DIFFERENT Mass Numbers (neutrons).",
            principleHi = "अम्ल का pH < 7 (नीले लिटमस को लाल) व क्षार का pH > 7 (लाल को नीला) होता है। समस्थानिकों का परमाणु क्रमांक समान पर द्रव्यमान भिन्न होता है।",
            procedureEn = "Memorize exact chemical formulas frequently asked in RRB/MP/ESIC: NaHCO3 (Baking Soda), Na2CO3.10H2O (Washing Soda), CaOCl2 (Bleaching Powder), CaSO4.1/2H2O (Plaster of Paris).",
            procedureHi = "रासायनिक सूत्र याद रखें: बेकिंग सोडा (NaHCO3), वाशिंग सोडा (Na2CO3.10H2O), ब्लीचिंग पाउडर (CaOCl2), POP (CaSO4.1/2H2O)।",
            topicPairs = listOf(
                Triple("Atoms, Isotopes & Periodic Table", "परमाणु, समस्थानिक एवं आवर्त सारणी", listOf("Isotopes = Same Z (C-12, C-14; I-131 Thyroid); Isobars = Same Mass A" to "समस्थानिक (समान Z: I-131 थायरॉयड) बनाम समभारिक (समान A)", "Group 18 = Noble/Inert Gases (He, Ne, Ar); Group 17 = Halogens (F, Cl, Br, I)" to "समूह 18 अक्रिय गैसें; समूह 17 हैलोजन")),
                Triple("pH Scale & Everyday Chemical Compounds", "pH पैमाना एवं प्रमुख रासायनिक यौगिक", listOf("Gastric HCl pH ~1.5-2.0; Blood pH 7.35-7.45; Milk ~6.5" to "आमाशय HCl pH ~1.5-2.0; रक्त 7.4", "Baking Soda = NaHCO3 | Bleaching Powder = CaOCl2 | Aqua Regia = 3 HCl : 1 HNO3" to "बेकिंग सोडा NaHCO3 | ब्लीचिंग पाउडर CaOCl2 | एक्वा रेजिया 3 HCl : 1 HNO3"))
            ),
            hyEn = listOf("pH scale (0 to 14) was introduced by S.P.L. Sorensen; Blood pH is 7.35-7.45.", "Bleaching Powder = Calcium Oxychloride (CaOCl2); Baking Soda = Sodium Bicarbonate (NaHCO3).", "Aqua Regia (dissolves gold) is a 3:1 mixture of Concentrated HCl and Concentrated HNO3."),
            hyHi = listOf("pH पैमाना सोरेंसन ने दिया; ब्लीचिंग पाउडर CaOCl2 और बेकिंग सोडा NaHCO3 है।", "एक्वा रेजिया सांद्र HCl व HNO3 का 3:1 मिश्रण है।"),
            revEn = listOf("Radioactive Iodine-131 treats/scans Thyroid; Cobalt-60 is used in cancer radiotherapy.", "Vinegar = Acetic acid; Lemon = Citric acid; Curd = Lactic acid; Ant sting = Formic acid."),
            revHi = listOf("सिरके में एसिटिक, दही में लैक्टिक और चींटी के डंक में फॉर्मिक अम्ल होता है।")
        ),
        nonTechChapter(
            id = "gensci_metals_carbon_solutions",
            subjectId = "general_science",
            unitName = "Unit 2: Chemistry",
            order = 5,
            titleEn = "Metals, Non-Metals, Alloys, Carbon Compounds & Molarity/Normality",
            titleHi = "धातु, अधातु, मिश्रधातु, कार्बन यौगिक एवं मोलरता/नॉर्मलता",
            summaryEn = "Liquid metal (Mercury), Liquid non-metal (Bromine), Allotropes of Carbon (Diamond hardest, Graphite conductor, Fullerene), Alloys (Brass Cu+Zn, Bronze Cu+Sn, Stainless Steel Fe+Cr+Ni), Hard vs Soft water (Ca2+/Mg2+ salts), and Lab Solution calculations (Molarity, Normality, % w/v, C1V1 = C2V2).",
            summaryHi = "द्रव धातु (पारा), द्रव अधातु (ब्रोमीन), कार्बन अपररूप (हीरा, ग्रेफाइट), मिश्रधातु (पीतल, कांसा, स्टेनलेस स्टील), कठोर जल एवं मोलरता/नॉर्मलता।",
            principleEn = "Molarity (M) = Moles of solute / Liter of solution. Normality (N) = Gram equivalents / Liter = Molarity x n-factor. Dilution formula: N1V1 = N2V2 or C1V1 = C2V2.",
            principleHi = "मोलरता (M) = विलेय के मोल / विलयन (लीटर)। तनुकरण सूत्र: C1V1 = C2V2।",
            procedureEn = "Prepare 0.9% Normal Saline by dissolving 0.9 g NaCl in 100 mL (or 9.0 g in 1000 mL) distilled water; apply C1V1 = C2V2 for routine acid/alcohol dilutions.",
            procedureHi = "0.9% नॉर्मल सलाइन हेतु 9 ग्राम NaCl को 1 लीटर आसुत जल में घोलें; तनुकरण में C1V1 = C2V2 उपयोग करें।",
            topicPairs = listOf(
                Triple("Metals, Non-Metals, Alloys & Water Hardness", "धातु, अधातु, मिश्रधातु एवं जल की कठोरता", listOf("Mercury = Only liquid metal; Bromine = Only liquid non-metal" to "पारा एकमात्र द्रव धातु; ब्रोमीन एकमात्र द्रव अधातु", "Brass = Cu+Zn; Bronze = Cu+Sn; Stainless Steel = Fe+Cr+Ni+C" to "पीतल = Cu+Zn; कांसा = Cu+Sn; स्टेनलेस स्टील = Fe+Cr+Ni")),
                Triple("Lab Solutions: Molarity, Normality & Dilutions", "लैब विलयन: मोलरता, नॉर्मलता एवं तनुकरण", listOf("Molarity = Weight(g) / (Mol. Wt x Vol in L); C1V1 = C2V2" to "मोलरता सूत्र एवं तनुकरण नियम C1V1 = C2V2", "0.9% NaCl (Normal Saline) = 9 g NaCl per Liter (~0.154 M)" to "0.9% नॉर्मल सलाइन = 9 ग्राम NaCl प्रति लीटर"))
            ),
            hyEn = listOf("Mercury is the only metal liquid at room temperature; Bromine is the only liquid non-metal.", "Brass = Copper + Zinc; Bronze = Copper + Tin; Galvanization coats iron with Zinc.", "Permanent hardness of water is caused by Chlorides & Sulfates of Calcium & Magnesium."),
            hyHi = listOf("पारा एकमात्र द्रव धातु और ब्रोमीन एकमात्र द्रव अधातु है।", "पीतल (Cu+Zn) और कांसा (Cu+Sn) की मिश्रधातु हैं।"),
            revEn = listOf("Graphite conducts electricity due to free delocalized electrons.", "Dry Ice = Solid Carbon Dioxide (CO2); Laughing Gas = Nitrous Oxide (N2O)."),
            revHi = listOf("शुष्क बर्फ ठोस CO2 और लाफिंग गैस नाइट्रस ऑक्साइड (N2O) है।")
        ),
        nonTechChapter(
            id = "gensci_botany_zoology",
            subjectId = "general_science",
            unitName = "Unit 3: Biology & Environment",
            order = 6,
            titleEn = "Classification of Living World, Plant Biology & Photosynthesis",
            titleHi = "जीव जगत का वर्गीकरण, पादप विज्ञान एवं प्रकाश संश्लेषण",
            summaryEn = "R.H. Whittaker 5-Kingdom Classification (Monera, Protista, Fungi, Plantae, Animalia), Binomial Nomenclature (Carolus Linnaeus), Plant tissues (Xylem transports water, Phloem transports food), Photosynthesis (Chloroplast, Chlorophyll Mg2+, Light & Calvin cycle), and Plant Hormones (Auxin, Gibberellin, Cytokinin, Ethylene fruit ripening).",
            summaryHi = "व्हिटेकर का 5-जगत वर्गीकरण, द्विनाम पद्धति (लीनियस), जाइलम (जल) व फ्लोएम (भोजन), प्रकाश संश्लेषण (क्लोरोफिल में मैग्नीशियम) एवं पादप हार्मोन।",
            principleEn = "Photosynthesis converts 6CO2 + 6H2O --(Sunlight/Chlorophyll)--> C6H12O6 + 6O2. Magnesium (Mg2+) is the central metal atom in Chlorophyll (just as Iron Fe2+ is in Hemoglobin!).",
            principleHi = "प्रकाश संश्लेषण में क्लोरोफिल (केंद्रीय धातु मैग्नीशियम Mg2+) की उपस्थिति में ग्लूकोज व O2 बनती है।",
            procedureEn = "Distinguish Xylem (Water upward) from Phloem (Food bidirectional) and Mitosis (2 identical diploid somatic cells) from Meiosis (4 haploid gametes).",
            procedureHi = "जाइलम (जल परिवहन) बनाम फ्लोएम (भोजन परिवहन) तथा समसूत्री बनाम अर्धसूत्री विभाजन का अंतर याद रखें।",
            topicPairs = listOf(
                Triple("5-Kingdom Classification & Cell Division", "5-जगत वर्गीकरण एवं कोशिका विभाजन", listOf("Whittaker: Monera (Bacteria), Protista, Fungi, Plantae, Animalia" to "मोनेरा, प्रोटिस्टा, कवक, पादप, जंतु (व्हिटेकर)", "Mitosis = Growth/repair (2n -> 2n); Meiosis = Gametes (2n -> n)" to "समसूत्री (2n) बनाम अर्धसूत्री (n युग्मक)")),
                Triple("Photosynthesis & Plant Hormones", "प्रकाश संश्लेषण एवं पादप हार्मोन", listOf("Chlorophyll central atom = Magnesium (Mg); Xylem = Water; Phloem = Food" to "क्लोरोफिल में मैग्नीशियम; जाइलम जल व फ्लोएम भोजन ले जाता है", "Ethylene = Gaseous hormone for artificial/natural fruit ripening" to "एथिलीन फलों को पकाने वाला गैसीय पादप हार्मोन है"))
            ),
            hyEn = listOf("Magnesium (Mg) is the central atom of Chlorophyll; Iron (Fe) is the central atom of Hemoglobin; Cobalt (Co) in Vitamin B12.", "Xylem transports water & minerals; Phloem transports organic food.", "Ethylene is the only gaseous plant hormone responsible for fruit ripening."),
            hyHi = listOf("क्लोरोफिल में मैग्नीशियम (Mg), हीमोग्लोबिन में आयरन (Fe) और विटामिन B12 में कोबाल्ट (Co) होता है।", "एथिलीन फलों को पकाने वाला गैसीय हार्मोन है।"),
            revEn = listOf("Father of Taxonomy = Carolus Linnaeus; Cell discovered by Robert Hooke (1665).", "Fungal cell wall is made of Chitin; Plant cell wall is Cellulose."),
            revHi = listOf("कवक की कोशिका भित्ति काइटिन और पादप की सेल्यूलोज से बनी होती है।")
        ),
        nonTechChapter(
            id = "gensci_human_diseases_nutrition",
            subjectId = "general_science",
            unitName = "Unit 3: Biology & Environment",
            order = 7,
            titleEn = "Human Diseases (Communicable/Deficiency), Vectors & Nutrition",
            titleHi = "मानव रोग (संक्रामक/कमी जनित), रोगवाहक एवं पोषण",
            summaryEn = "Bacterial (TB, Typhoid, Cholera, Tetanus, Diphtheria), Viral (Dengue, Polio, Rabies, HIV, Hepatitis, Measles), Protozoal (Malaria, Kala-azar, Amoebiasis), Vector chart (Anopheles, Aedes, Culex, Sandfly, Tsetse), and Vitamin/Mineral deficiency diseases (Night blindness, Beriberi, Scurvy, Rickets, Pellagra, Goiter, Anemia).",
            summaryHi = "जीवाणु, विषाणु व प्रोटोजोआ जनित रोग, मच्छर/कीट वाहक तालिका तथा विटामिन व खनिज कमी से होने वाले प्रमुख रोग।",
            principleEn = "Mosquito Vectors: Female Anopheles -> Malaria; Aedes aegypti (day biter) -> Dengue, Chikungunya, Zika, Yellow Fever; Culex -> Filariasis & Japanese Encephalitis.",
            principleHi = "मादा एनोफिलीज -> मलेरिया; एडीज इजिप्टी -> डेंगू, चिकनगुनिया, जीका; क्यूलेक्स -> फाइलेरिया व जापानी इंसेफेलाइटिस।",
            procedureEn = "Map every major Vitamin to its chemical name and deficiency disease (A-Retinol, B1-Thiamine, B3-Niacin, B12-Cyanocobalamin, C-Ascorbic acid, D-Calciferol, K-Phylloquinone).",
            procedureHi = "प्रत्येक विटामिन का रासायनिक नाम और कमी से होने वाला रोग कंठस्थ करें।",
            topicPairs = listOf(
                Triple("Disease Vectors & Causative Agents", "रोगवाहक एवं रोगकारक", listOf("Anopheles = Malaria | Aedes = Dengue/Chikungunya | Culex = Filaria/JE" to "एनोफिलीज = मलेरिया | एडीज = डेंगू | क्यूलेक्स = फाइलेरिया", "Sandfly = Kala-azar | Rat Flea = Plague | Tsetse = Sleeping Sickness" to "सैंडफ्लाई = कालाजार | पिस्सू = प्लेग")),
                Triple("Vitamin & Mineral Deficiencies", "विटामिन एवं खनिज कमी के रोग", listOf("A (Night blindness), B1 (Beriberi), B3 (Pellagra 3D), C (Scurvy), D (Rickets)" to "A (रतौंधी), B1 (बेरी-बेरी), B3 (पेलाग्रा), C (स्कर्वी), D (रिकेट्स)", "Iodine (Goiter), Iron (Anemia), Protein (Kwashiorkor), Protein+Calorie (Marasmus)" to "आयोडीन (घेंघा), आयरन (एनीमिया), प्रोटीन (क्वाशिओरकोर)"))
            ),
            hyEn = listOf("Aedes aegypti (tiger mosquito) transmits Dengue, Chikungunya, Zika & Yellow Fever; Female Anopheles transmits Malaria.", "Pellagra (3 Ds: Dermatitis, Diarrhea, Dementia) is caused by Vitamin B3 (Niacin) deficiency.", "Kwashiorkor is protein deficiency (edema); Marasmus is severe protein + calorie deficiency."),
            hyHi = listOf("एडीज मच्छर डेंगू व चिकनगुनिया और मादा एनोफिलीज मलेरिया फैलाती है।", "विटामिन B3 (नियासिन) की कमी से पेलाग्रा होता है।"),
            revEn = listOf("Water-soluble vitamins = B-complex & C; Fat-soluble = A, D, E, K.", "Minamata disease = Mercury poisoning; Itai-Itai = Cadmium poisoning."),
            revHi = listOf("मिनामाता रोग पारे (Hg) से और इटाई-इटाई रोग कैडमियम (Cd) से होता है।")
        ),
        nonTechChapter(
            id = "gensci_ecology_environment",
            subjectId = "general_science",
            unitName = "Unit 3: Biology & Environment",
            order = 8,
            titleEn = "Ecology, Pollution, Greenhouse Effect, Ozone Layer & Conservation",
            titleHi = "पारिस्थितिकी, प्रदूषण, ग्रीनहाउस प्रभाव, ओजोन परत एवं संरक्षण",
            summaryEn = "Ecosystem components & 10% Energy Law (Lindeman), Food chains, Air/Water Pollution (BOD, Eutrophication, Acid Rain SO2/NO2), Greenhouse gases (CO2, CH4, N2O, CFCs), Ozone Layer (Stratosphere, Dobson unit, CFC depletion, Montreal Protocol), and Renewable Energy.",
            summaryHi = "पारिस्थितिकी तंत्र, 10% ऊर्जा नियम, अम्ल वर्षा (SO2/NO2), ग्रीनहाउस गैसें, ओजोन परत (समताप मंडल, डॉब्सन इकाई, मॉन्ट्रियल प्रोटोकॉल) एवं BOD।",
            principleEn = "Stratospheric Ozone (O3) absorbs harmful UV-B radiation (measured in Dobson units; damaged by CFCs). Acid Rain (pH < 5.6) is caused by Sulfur Dioxide (SO2) and Nitrogen Oxides (NOx).",
            principleHi = "समताप मंडल की ओजोन परत UV-B किरणों को रोकती है (माप: डॉब्सन इकाई, क्षति: CFC)। अम्ल वर्षा SO2 व NO2 से होती है।",
            procedureEn = "Connect environmental biology to public health: High BOD (Biochemical Oxygen Demand) indicates heavy organic sewage pollution in water.",
            procedureHi = "उच्च BOD (बायोकेमिकल ऑक्सीजन डिमांड) जल में अधिक जैविक प्रदूषण दर्शाता है।",
            topicPairs = listOf(
                Triple("Atmosphere, Ozone & Acid Rain", "वायुमंडल, ओजोन परत एवं अम्ल वर्षा", listOf("Ozone Layer = Stratosphere (Dobson unit); Montreal Protocol bans CFCs" to "ओजोन परत = समताप मंडल (डॉब्सन इकाई); मॉन्ट्रियल प्रोटोकॉल", "Acid Rain = SO2 + NOx -> H2SO4 + HNO3 (pH < 5.6)" to "अम्ल वर्षा = SO2 व NO2 गैसें")),
                Triple("Greenhouse Gases & Water Quality", "ग्रीनहाउस गैसें एवं जल प्रदूषण", listOf("Major Greenhouse Gases: CO2, Methane (CH4), N2O, Water vapor, CFCs" to "ग्रीनहाउस गैसें: CO2, मीथेन (CH4), N2O, CFC", "Bhopal Gas Tragedy (Dec 1984): Methyl Isocyanate (MIC) gas" to "भोपाल गैस त्रासदी (1984): मिथाइल आइसोसाइनेट (MIC)"))
            ),
            hyEn = listOf("Ozone layer is located in the Stratosphere and measured in Dobson Units (World Ozone Day = 16 September).", "Bhopal Gas Tragedy (2-3 Dec 1984) involved leakage of Methyl Isocyanate (MIC) gas.", "Acid Rain is primarily caused by SO2 and NO2; Lindeman's 10% law governs trophic energy transfer."),
            hyHi = listOf("ओजोन परत समताप मंडल में स्थित है (विश्व ओजोन दिवस: 16 सितंबर)।", "भोपाल गैस त्रासदी (1984) में मिथाइल आइसोसाइनेट (MIC) गैस का रिसाव हुआ था।"),
            revEn = listOf("World Environment Day = 5 June; World Health Day = 7 April.", "Chipko Movement (Uttarakhand) was led by Sunderlal Bahuguna for forest conservation."),
            revHi = listOf("विश्व पर्यावरण दिवस 5 जून और विश्व स्वास्थ्य दिवस 7 अप्रैल को मनाया जाता है।")
        ),

        // ================= SUBJECT 15: GENERAL KNOWLEDGE (8 CHAPTERS) =================
        nonTechChapter(
            id = "gk_india_mp_health",
            subjectId = "general_knowledge",
            unitName = "Unit 1: Public Health & National Programs",
            order = 1,
            titleEn = "Indian National Health Programs, WHO, ICMR & Important Health Days",
            titleHi = "भारत के राष्ट्रीय स्वास्थ्य कार्यक्रम, WHO, ICMR एवं प्रमुख स्वास्थ्य दिवस",
            summaryEn = "NHM (National Health Mission), Ayushman Bharat (PM-JAY Rs 5 Lakh cover + Health & Wellness Centres), NTEP (TB elimination, DOTS/Nikshay), NACP (NACO HIV), NVBDCP (Malaria/Dengue/Kala-azar), Mission Indradhanush (Vaccination), ICMR, AIIMS, WHO HQ (Geneva), and Calendar of Important Medical/Health Days.",
            summaryHi = "NHM, आयुष्मान भारत (PM-JAY 5 लाख कवर), NTEP (टीबी/निक्षय), NACO, मिशन इंद्रधनुष, ICMR, WHO (जिनेवा) एवं प्रमुख स्वास्थ्य दिवस।",
            principleEn = "Government Lab Technician exams (NHM, MP Group 5, AIIMS CRE, ESIC, RRB) heavily test National Health Mission programs, diagnostic portals (Nikshay, e-RaktKosh), and public health days.",
            principleHi = "सरकारी लैब टेक्नीशियन परीक्षाओं में राष्ट्रीय स्वास्थ्य कार्यक्रम (आयुष्मान भारत, NTEP, e-रक्तकोष) व स्वास्थ्य दिवसों से नियमित प्रश्न आते हैं।",
            procedureEn = "Memorize key health portals & dates: World Health Day (7 Apr), World TB Day (24 Mar), World Blood Donor Day (14 Jun), World AIDS Day (1 Dec), World Malaria Day (25 Apr).",
            procedureHi = "प्रमुख दिवस: 7 अप्रैल (स्वास्थ्य), 24 मार्च (टीबी), 14 जून (रक्तदाता), 1 दिसंबर (एड्स), 25 अप्रैल (मलेरिया)।",
            topicPairs = listOf(
                Triple("National Health Programs & Portals", "राष्ट्रीय स्वास्थ्य कार्यक्रम एवं पोर्टल", listOf("PM-JAY Ayushman Bharat (Rs 5 Lakh/family); Mission Indradhanush (Immunization)" to "आयुष्मान भारत (5 लाख बीमा); मिशन इंद्रधनुष (टीकाकरण)", "Nikshay (TB NTEP), e-RaktKosh (Blood Banks), ABDM/ABHA" to "निक्षय (टीबी), e-रक्तकोष (ब्लड बैंक), ABDM")),
                Triple("WHO, ICMR & Global Health Days", "WHO, ICMR एवं प्रमुख स्वास्थ्य दिवस", listOf("WHO HQ = Geneva (Est. 7 April 1948); ICMR HQ = New Delhi" to "WHO मुख्यालय = जिनेवा (7 अप्रैल 1948); ICMR = नई दिल्ली", "24 Mar TB | 7 Apr Health | 14 Jun Blood Donor | 1 Dec AIDS" to "24 मार्च टीबी | 7 अप्रैल स्वास्थ्य | 14 जून रक्तदाता | 1 दिसंबर एड्स"))
            ),
            hyEn = listOf("WHO was established on 7 April 1948 (headquarters: Geneva, Switzerland) -> World Health Day is 7 April.", "World Blood Donor Day is 14 June (birthday of Karl Landsteiner, discoverer of ABO blood groups).", "NTEP (formerly RNTCP) uses the NIKSHAY portal; e-RaktKosh is India's centralized blood bank portal."),
            hyHi = listOf("विश्व स्वास्थ्य दिवस 7 अप्रैल और विश्व रक्तदाता दिवस 14 जून (कार्ल लैंडस्टीनर जयंती) को मनाया जाता है।", "निक्षय पोर्टल टीबी (NTEP) और e-रक्तकोष ब्लड बैंकों से संबंधित है।"),
            revEn = listOf("World Malaria Day = 25 April; World Hepatitis Day = 28 July; World Diabetes Day = 14 November.", "ICMR = Indian Council of Medical Research (New Delhi)."),
            revHi = listOf("विश्व हेपेटाइटिस दिवस 28 जुलाई और विश्व मधुमेह दिवस 14 नवंबर को होता है।")
        ),
        nonTechChapter(
            id = "gk_indian_polity",
            subjectId = "general_knowledge",
            unitName = "Unit 2: Indian Polity, History & Geography",
            order = 2,
            titleEn = "Indian Constitution, Fundamental Rights, Parliament & Governance",
            titleHi = "भारतीय संविधान, मौलिक अधिकार, संसद एवं राजव्यवस्था",
            summaryEn = "Constituent Assembly (Dr. B.R. Ambedkar Drafting Chairman; adopted 26 Nov 1949, enforced 26 Jan 1950), Preamble, Fundamental Rights (Art 12-35: Equality, Freedom, Art 21 Right to Life & Health, Art 32 Remedies), DPSP (Art 36-51), Fundamental Duties (Art 51A), President, PM, Parliament (Lok Sabha/Rajya Sabha), Supreme Court, and Panchayati Raj (73rd Amendment).",
            summaryHi = "संविधान सभा (26 नवंबर 1949), मौलिक अधिकार (अनुच्छेद 12-35, अनुच्छेद 21 जीवन व स्वास्थ्य अधिकार), नीति निर्देशक तत्व, मौलिक कर्तव्य, संसद एवं पंचायती राज।",
            principleEn = "Article 21 (Protection of Life and Personal Liberty) includes the Right to Health; Article 32 (Constitutional Remedies — Writs) was called the 'Heart and Soul of the Constitution' by Dr. B.R. Ambedkar.",
            principleHi = "अनुच्छेद 21 में स्वास्थ्य का अधिकार निहित है; डॉ. आंबेडकर ने अनुच्छेद 32 को 'संविधान की आत्मा' कहा था।",
            procedureEn = "Revise key constitutional articles, minimum ages (Lok Sabha 25, Rajya Sabha 30, President/Governor 35, Voting 18), and landmark amendments (42nd, 44th, 73rd, 86th, 101st GST).",
            procedureHi = "प्रमुख अनुच्छेद, न्यूनतम आयु (लोकसभा 25, राज्यसभा 30, राष्ट्रपति 35) व प्रमुख संशोधन (42वां, 73वां, 101वां GST) याद रखें।",
            topicPairs = listOf(
                Triple("Constitution & Fundamental Rights", "संविधान एवं मौलिक अधिकार", listOf("6 Fundamental Rights (Art 12-35); Right to Property moved to Art 300A (44th)" to "6 मौलिक अधिकार (अनुच्छेद 12-35); संपत्ति का अधिकार 300A में", "Art 17 Untouchability | Art 21A Free Education (6-14 yr) | Art 32 Writs" to "अनुच्छेद 17 अस्पृश्यता अंत | 21A शिक्षा | 32 संवैधानिक उपचार")),
                Triple("Parliament, Judiciary & Amendments", "संसद, न्यायपालिका एवं संविधान संशोधन", listOf("Lok Sabha (5 yr, min age 25) | Rajya Sabha (Permanent, 6 yr, age 30)" to "लोकसभा (25 वर्ष) | राज्यसभा (स्थायी सदन, 30 वर्ष)", "73rd Amendment = Panchayati Raj | 101st Amendment = GST" to "73वां संशोधन = पंचायती राज | 101वां = GST"))
            ),
            hyEn = listOf("Constitution Day = 26 November (adopted 1949); enforced on 26 January 1950.", "Dr. B.R. Ambedkar called Article 32 (Right to Constitutional Remedies) the 'Heart and Soul' of the Constitution.", "Health is primarily a State Subject under the 7th Schedule of the Indian Constitution."),
            hyHi = listOf("संविधान दिवस 26 नवंबर को मनाया जाता है; अनुच्छेद 32 को संविधान की आत्मा कहा जाता है।", "जन स्वास्थ्य भारतीय संविधान की राज्य सूची का विषय है।"),
            revEn = listOf("42nd Amendment (1976) added Socialist, Secular, Integrity & Fundamental Duties (Art 51A).", "Minimum voting age reduced from 21 to 18 by 61st Constitutional Amendment."),
            revHi = listOf("61वें संशोधन द्वारा मतदान की आयु 21 से घटाकर 18 वर्ष की गई।")
        ),
        nonTechChapter(
            id = "gk_indian_history",
            subjectId = "general_knowledge",
            unitName = "Unit 2: Indian Polity, History & Geography",
            order = 3,
            titleEn = "Indian History: Ancient, Medieval & Modern Freedom Struggle",
            titleHi = "भारतीय इतिहास: प्राचीन, मध्यकालीन एवं आधुनिक स्वतंत्रता संग्राम",
            summaryEn = "Indus Valley Civilization (Harappa, Mohenjodaro, Lothal), Vedic Age, Buddhism & Jainism, Mauryas (Ashoka, Sanchi Stupa), Guptas (Golden Age, Charaka/Sushruta medicine), Delhi Sultanate & Mughals, 1857 Revolt, INC (1885), Gandhian Movements (Champaran 1917, Non-Cooperation 1920, Dandi 1930, Quit India 1942), and Independence (1947).",
            summaryHi = "सिंधु घाटी सभ्यता, बौद्ध/जैन धर्म, मौर्य (अशोक, सांची), गुप्त काल (चरक/सुश्रुत), 1857 की क्रांति एवं गांधीजी के आंदोलन (चंपारण, दांडी मार्च, भारत छोड़ो)।",
            principleEn = "Ancient Indian medicine heritage: Sushruta ('Father of Surgery' — Sushruta Samhita) and Charaka ('Father of Indian Medicine' — Charaka Samhita). Chronological freedom milestones are high-frequency GK questions.",
            principleHi = "सुश्रुत को शल्य चिकित्सा का जनक व चरक को भारतीय चिकित्सा का जनक कहा जाता है। स्वतंत्रता संग्राम का कालक्रम परीक्षा हेतु अत्यंत उपयोगी है।",
            procedureEn = "Build a mental timeline of major modern Indian dates: 1857, 1885 (INC), 1905 (Bengal Partition), 1919 (Jallianwala Bagh), 1920, 1930 (Dandi), 1942 (Quit India), 1947.",
            procedureHi = "आधुनिक इतिहास की प्रमुख तिथियां (1857, 1885, 1905, 1919, 1930, 1942, 1947) क्रम से याद करें।",
            topicPairs = listOf(
                Triple("Ancient & Medieval Highlights", "प्राचीन एवं मध्यकालीन इतिहास", listOf("Indus Valley: Great Bath (Mohenjodaro), Dockyard (Lothal)" to "सिंधु सभ्यता: विशाल स्नानागार (मोहनजोदड़ो), बंदरगाह (लोथल)", "Sushruta (Surgery), Charaka (Medicine), Aryabhata (Zero/Astronomy)" to "सुश्रुत, चरक व आर्यभट्ट")),
                Triple("Indian Freedom Struggle Timeline", "भारतीय स्वतंत्रता संग्राम कालक्रम", listOf("1885 INC founded (A.O. Hume) | 1919 Jallianwala Bagh (13 Apr)" to "1885 कांग्रेस स्थापना | 1919 जलियांवाला बाग", "1930 Dandi Salt March | 1942 Quit India ('Do or Die')" to "1930 दांडी मार्च | 1942 भारत छोड़ो आंदोलन"))
            ),
            hyEn = listOf("Sanchi Stupa (MP) was commissioned by Emperor Ashoka in the 3rd century BCE.", "Indian National Congress was founded in 1885 (first President: W.C. Bonnerjee).", "Quit India Movement began on 8 August 1942 with Mahatma Gandhi's 'Do or Die' call."),
            hyHi = listOf("सांची स्तूप का निर्माण सम्राट अशोक ने करवाया था।", "भारत छोड़ो आंदोलन 8 अगस्त 1942 को शुरू हुआ था।"),
            revEn = listOf("First War of Independence = 1857 (Mangal Pandey, Rani Lakshmibai, Tatya Tope).", "Battle of Plassey = 1757; Battle of Buxar = 1764."),
            revHi = listOf("प्लासी का युद्ध 1757 और बक्सर का युद्ध 1764 में हुआ था।")
        ),
        nonTechChapter(
            id = "gk_indian_geography",
            subjectId = "general_knowledge",
            unitName = "Unit 2: Indian Polity, History & Geography",
            order = 4,
            titleEn = "Indian Geography: Rivers, Mountains, National Parks, States & Climate",
            titleHi = "भारतीय भूगोल: नदियाँ, पर्वत, राष्ट्रीय उद्यान, राज्य एवं जलवायु",
            summaryEn = "28 States & 8 Union Territories, Tropic of Cancer (8 Indian states including MP), Himalayan vs Peninsular rivers (Ganga, Brahmaputra, Narmada & Tapi west-flowing), Major Dams, Soils (Alluvial, Black Cotton/Regur), National Parks & Tiger Reserves (Jim Corbett, Kaziranga, Kanha, Kuno, Gir), and Indian Standard Time (82.5 E).",
            summaryHi = "28 राज्य व 8 केंद्र शासित प्रदेश, कर्क रेखा (8 राज्य), प्रमुख नदियाँ (गंगा, नर्मदा-ताप्ती पश्चिम वाहिनी), मिट्टी, राष्ट्रीय उद्यान (कॉर्बेट, काजीरंगा, कान्हा, कूनो) व IST (82.5 पूर्व)।",
            principleEn = "India has 28 States and 8 Union Territories; IST (82.5 E longitude, Mirzapur/Prayagraj) is UTC + 5:30. Narmada and Tapi flow WESTWARD through rift valleys into the Arabian Sea (forming estuaries, not deltas).",
            principleHi = "भारत में 28 राज्य व 8 केंद्र शासित प्रदेश हैं। नर्मदा और ताप्ती पश्चिम की ओर बहकर अरब सागर में मिलती हैं।",
            procedureEn = "Remember the 8 Tropic of Cancer states (GJ, RJ, MP, CG, JH, WB, TR, MZ) and flagship National Parks.",
            procedureHi = "कर्क रेखा के 8 राज्य और प्रमुख राष्ट्रीय उद्यान व बाघ अभयारण्य याद रखें।",
            topicPairs = listOf(
                Triple("Physical Features & River Systems", "भौतिक भूगोल एवं नदी तंत्र", listOf("Tropic of Cancer (23.5 N) passes through 8 states (incl. MP)" to "कर्क रेखा भारत के 8 राज्यों (मध्य प्रदेश सहित) से गुजरती है", "West-flowing rift rivers: Narmada & Tapi (Arabian Sea)" to "पश्चिम वाहिनी नदियाँ: नर्मदा एवं ताप्ती")),
                Triple("National Parks, Dams & Agriculture", "राष्ट्रीय उद्यान, बांध एवं कृषि", listOf("1st National Park = Jim Corbett (1936); Kaziranga (One-horned Rhino)" to "प्रथम राष्ट्रीय उद्यान = जिम कॉर्बेट; काजीरंगा = एक सींग गैंडा", "Black (Regur) soil = Best for Cotton; Kharif (Monsoon) vs Rabi (Winter)" to "काली (रेगुर) मिट्टी कपास के लिए सर्वोत्तम"))
            ),
            hyEn = listOf("Narmada and Tapi are the major peninsular rivers flowing WESTWARD into the Arabian Sea.", "Indian Standard Time (IST) is 82.5 E longitude (GMT + 5 hours 30 minutes).", "Jim Corbett National Park (Uttarakhand, 1936) is India's oldest National Park."),
            hyHi = listOf("नर्मदा और ताप्ती पश्चिम की ओर अरब सागर में बहती हैं।", "भारतीय मानक समय (IST) 82.5 डिग्री पूर्वी देशांतर (GMT +5:30) है।"),
            revEn = listOf("Highest peak in India = K2 / Kangchenjunga; Longest river in India = Ganga (2525 km).", "Hirakud Dam (Mahanadi, Odisha) is India's longest dam; Tehri (Bhagirathi) is highest."),
            revHi = listOf("हीराकुंड बांध (महानदी) सबसे लंबा और टिहरी बांध सबसे ऊंचा है।")
        ),
        nonTechChapter(
            id = "gk_mp_special",
            subjectId = "general_knowledge",
            unitName = "Unit 3: Exam-Specific & Static GK",
            order = 5,
            titleEn = "Madhya Pradesh GK (MP Group 5 Special: Geography, Culture & Schemes)",
            titleHi = "मध्य प्रदेश सामान्य ज्ञान (MP ग्रुप 5 विशेष: भूगोल, संस्कृति एवं योजनाएं)",
            summaryEn = "MP Formation (1 Nov 1956, Bhopal capital, 55 districts, 10 divisions), State symbols (Barasingha, Dudhraj/Paradise Flycatcher, Banyan, Mahseer, Narmada lifeline — Amarkantak origin), Tiger State (Kanha, Bandhavgarh, Pench, Satpura, Panna, Kuno Cheetah), UNESCO sites (Khajuraho, Sanchi, Bhimbetka), Indore cleanest city, and MP Health/Welfare schemes.",
            summaryHi = "मध्य प्रदेश गठन (1 नवंबर 1956, राजधानी भोपाल), राजकीय प्रतीक (बारहसिंगा, दूधराज, बरगद), नर्मदा (अमरकंटक), टाइगर स्टेट (कान्हा, बांधवगढ़, कूनो) एवं यूनेस्को स्थल (खजुराहो, सांची, भीमबेटका)।",
            principleEn = "Specifically tailored for MP ESB Group 5 Lab Technician examinations where Madhya Pradesh regional GK accounts for a key portion of the 25-mark General section.",
            principleHi = "MP ESB ग्रुप 5 लैब टेक्नीशियन परीक्षा के 25 अंकों के सामान्य खंड में मध्य प्रदेश सामान्य ज्ञान से नियमित प्रश्न पूछे जाते हैं।",
            procedureEn = "Master MP rivers (Narmada, Chambal, Son, Betwa), 3 UNESCO World Heritage sites, major national parks, and key cultural festivals (Tansen Samaroh Gwalior, Khajuraho Dance Festival).",
            procedureHi = "MP की नदियाँ, 3 यूनेस्को विश्व धरोहर स्थल, राष्ट्रीय उद्यान व प्रमुख उत्सव (तानसेन, खजुराहो) अच्छे से दोहराएं।",
            topicPairs = listOf(
                Triple("MP Symbols, Rivers & National Parks", "MP के प्रतीक, नदियाँ एवं राष्ट्रीय उद्यान", listOf("Formation: 1 Nov 1956 | Animal: Barasingha | Bird: Dudhraj | Tree: Banyan" to "स्थापना: 1 नवंबर 1956 | पशु: बारहसिंगा | पक्षी: दूधराज", "Narmada originates at Amarkantak (Anuppur); Kuno NP = Cheetah reintroduction" to "नर्मदा उद्गम: अमरकंटक; कूनो नेशनल पार्क = चीता प्रोजेक्ट")),
                Triple("MP UNESCO Sites, Cities & Culture", "MP के यूनेस्को स्थल, प्रमुख शहर एवं संस्कृति", listOf("3 UNESCO Sites: Khajuraho (1986), Sanchi (1989), Bhimbetka (2003)" to "3 यूनेस्को स्थल: खजुराहो, सांची स्तूप एवं भीमबेटका", "Highest peak of MP = Dhupgarh (1350 m, Pachmarhi, Satpura)" to "MP की सबसे ऊंची चोटी = धूपगढ़ (1350 मी, पचमढ़ी)"))
            ),
            hyEn = listOf("Three UNESCO World Heritage Sites in Madhya Pradesh: Khajuraho (1986), Sanchi Stupa (1989), Bhimbetka (2003).", "Dhupgarh (1350 m, Pachmarhi) is the highest peak of Madhya Pradesh; Narmada originates from Amarkantak.", "Madhya Pradesh is known as the 'Tiger State of India' and 'Heart of India' (formed 1 Nov 1956)."),
            hyHi = listOf("मध्य प्रदेश के 3 यूनेस्को स्थल: खजुराहो, सांची और भीमबेटका।", "धूपगढ़ (पचमढ़ी) MP की सबसे ऊंची चोटी है और नर्मदा का उद्गम अमरकंटक से होता है।"),
            revEn = listOf("Dhuandhar Waterfall is on the Narmada river at Bhedaghat (Jabalpur).", "Tansen Samaroh = Gwalior; Kalidas Samaroh & Mahakaleshwar = Ujjain."),
            revHi = listOf("धुआंधार जलप्रपात जबलपुर (भेड़ाघाट) में नर्मदा नदी पर है।"),
            examCodes = listOf("MP_GROUP_5", "NHM_STATE"),
            scope = SyllabusScope.EXAM_SPECIFIC,
            sourceName = "MP ESB Group 5 / State NHM Regional General Knowledge Pattern (Unverified Standard)"
        ),
        nonTechChapter(
            id = "gk_indian_economy_budget",
            subjectId = "general_knowledge",
            unitName = "Unit 3: Exam-Specific & Static GK",
            order = 6,
            titleEn = "Indian Economy, RBI, Banking, GST, NITI Aayog & Five-Year Plans",
            titleHi = "भारतीय अर्थव्यवस्था, RBI, बैंकिंग, GST, नीति आयोग एवं योजनाएं",
            summaryEn = "Sectors of Economy (Primary/Secondary/Tertiary), GDP vs GNP, Reserve Bank of India (RBI — 1935, Mumbai, Repo/Reverse Repo/CRR/SLR), NITI Aayog (1 Jan 2015, PM Chairperson), GST (1 July 2017, Indirect Tax), UPI/NPCI digital payments, and Major Government Welfare Schemes.",
            summaryHi = "अर्थव्यवस्था के क्षेत्र, GDP, RBI (1935, मुंबई, रेपो रेट), नीति आयोग (2015), GST (1 जुलाई 2017) एवं प्रमुख सरकारी योजनाएं।",
            principleEn = "RBI is India's Central Bank regulating monetary policy & currency notes (except Rs 1 note & coins issued by Ministry of Finance). GST is a destination-based Indirect Tax.",
            principleHi = "RBI भारत का केंद्रीय बैंक है (1 रुपये के नोट को छोड़कर सभी नोट जारी करता है)। GST एक अप्रत्यक्ष कर है।",
            procedureEn = "Distinguish Direct Taxes (Income Tax, Corporate Tax) from Indirect Taxes (GST, Customs Duty) and know NITI Aayog's full form.",
            procedureHi = "प्रत्यक्ष कर (आयकर) व अप्रत्यक्ष कर (GST) का अंतर तथा नीति आयोग का पूर्ण रूप याद रखें।",
            topicPairs = listOf(
                Triple("RBI, Banking & Taxation (GST)", "RBI, बैंकिंग एवं कर प्रणाली (GST)", listOf("RBI est. 1 April 1935 (Hilton Young Commission), Nationalized 1949" to "RBI स्थापना: 1 अप्रैल 1935, राष्ट्रीयकरण: 1949", "GST implemented 1 July 2017 (101st Amendment); Indirect tax" to "GST लागू: 1 जुलाई 2017 (अप्रत्यक्ष कर)")),
                Triple("NITI Aayog & Economic Concepts", "नीति आयोग एवं आर्थिक अवधारणाएं", listOf("NITI = National Institution for Transforming India (est. 1 Jan 2015)" to "नीति आयोग की स्थापना 1 जनवरी 2015 (अध्यक्ष: प्रधानमंत्री)", "Green Revolution (M.S. Swaminathan) | White Revolution (Verghese Kurien)" to "हरित क्रांति (स्वामीनाथन) | श्वेत क्रांति (वर्गीज कुरियन)"))
            ),
            hyEn = listOf("RBI was established on 1 April 1935 (HQ: Mumbai) and nationalized on 1 January 1949.", "NITI Aayog replaced the Planning Commission on 1 January 2015; Prime Minister is its ex-officio Chairperson.", "GST (Goods and Services Tax) was launched on 1 July 2017."),
            hyHi = listOf("RBI की स्थापना 1 अप्रैल 1935 (मुख्यालय मुंबई) को हुई थी।", "नीति आयोग 1 जनवरी 2015 को बना (अध्यक्ष: प्रधानमंत्री) और GST 1 जुलाई 2017 को लागू हुआ।"),
            revEn = listOf("Green Revolution = Food grains (Wheat/Rice); White Revolution = Milk (Operation Flood).", "Direct Tax = Income Tax; Indirect Tax = GST."),
            revHi = listOf("श्वेत क्रांति (ऑपरेशन फ्लड) दुग्ध उत्पादन से संबंधित है।")
        ),
        nonTechChapter(
            id = "gk_railways_aiims_esic_static",
            subjectId = "general_knowledge",
            unitName = "Unit 3: Exam-Specific & Static GK",
            order = 7,
            titleEn = "Indian Railways, ESIC, Scientific Institutions (ISRO/DRDO) & Awards",
            titleHi = "भारतीय रेलवे, ESIC, वैज्ञानिक संस्थान (ISRO/DRDO) एवं प्रमुख पुरस्कार",
            summaryEn = "Indian Railways basics (1st train 1853 Mumbai-Thane, Railway Zones, Vande Bharat — RRB special), ESIC Act 1948 (Ministry of Labour & Employment), Scientific agencies (ISRO Bengaluru — Chandrayaan-3/Aditya-L1, DRDO, BARC, CSIR), Nobel Prize, Bharat Ratna, Sports cups, and Classical Dances of India.",
            summaryHi = "भारतीय रेलवे (प्रथम ट्रेन 1853, रेलवे जोन — RRB विशेष), ESIC अधिनियम 1948, ISRO (चंद्रयान-3), DRDO, नोबेल/भारत रत्न एवं भारतीय शास्त्रीय नृत्य।",
            principleEn = "Targeted Static GK covering RRB Paramedical, AIIMS CRE, and ESIC Lab Technician recruitment exam awareness topics.",
            principleHi = "RRB पैरामेडिकल, AIIMS CRE व ESIC भर्ती परीक्षाओं के लिए उपयोगी स्टैटिक सामान्य ज्ञान।",
            procedureEn = "Learn ISRO/DRDO headquarters, India's 8 classical dances (Bharatanatyam TN, Kathak North India, Kathakali Kerala, Kuchipudi AP, Odissi, Manipuri, Sattriya, Mohiniyattam), and top awards.",
            procedureHi = "ISRO/DRDO मुख्यालय, 8 शास्त्रीय नृत्य एवं प्रमुख राष्ट्रीय/अंतर्राष्ट्रीय पुरस्कार याद करें।",
            topicPairs = listOf(
                Triple("Indian Railways, ESIC & Science Agencies", "भारतीय रेलवे, ESIC एवं वैज्ञानिक संस्थान", listOf("1st Indian Train: 16 Apr 1853 (Bombay to Thane, 34 km)" to "भारत की पहली ट्रेन: 16 अप्रैल 1853 (मुंबई से ठाणे)", "ISRO HQ = Bengaluru (est. 1969) | ESIC Act = 1948 | DRDO = New Delhi" to "ISRO = बेंगलुरु (1969) | ESIC अधिनियम = 1948")),
                Triple("Awards, Classical Dances & International Orgs", "पुरस्कार, शास्त्रीय नृत्य एवं अंतर्राष्ट्रीय संगठन", listOf("Nobel Prize: 6 fields (incl. Physiology/Medicine — Karl Landsteiner 1930)" to "नोबेल पुरस्कार 6 क्षेत्रों में (लैंडस्टीनर को 1930 में चिकित्सा हेतु)", "Bharatanatyam (TN), Kathak (UP/North), Kathakali (Kerala), Kuchipudi (AP)" to "भरतनाट्यम (तमिलनाडु), कथक (उ. भारत), कथकली (केरल)"))
            ),
            hyEn = listOf("India's first passenger train ran on 16 April 1853 from Bori Bunder (Mumbai) to Thane (34 km).", "ISRO (Indian Space Research Organisation) was founded in 1969 with headquarters in Bengaluru (Chandrayaan-3 landed on Lunar South Pole on 23 Aug 2023 -> National Space Day).", "Karl Landsteiner won the 1930 Nobel Prize in Physiology or Medicine for discovering human ABO blood groups."),
            hyHi = listOf("भारत की पहली ट्रेन 16 अप्रैल 1853 को मुंबई से ठाणे चली।", "23 अगस्त (चंद्रयान-3 लैंडिंग) को राष्ट्रीय अंतरिक्ष दिवस मनाया जाता है।"),
            revEn = listOf("UN HQ = New York; WHO = Geneva; UNESCO = Paris; UNICEF = New York.", "Bharat Ratna is India's highest civilian award (instituted 1954)."),
            revHi = listOf("WHO का मुख्यालय जिनेवा और UNESCO का पेरिस में है।")
        ),
        nonTechChapter(
            id = "gk_current_affairs_strategy",
            subjectId = "general_knowledge",
            unitName = "Unit 3: Exam-Specific & Static GK",
            order = 8,
            titleEn = "Current Affairs Framework: Healthcare Updates, Sports, Books & Summits",
            titleHi = "समसामयिकी (करेंट अफेयर्स) रणनीति: स्वास्थ्य अपडेट, खेल, पुस्तकें एवं सम्मेलन",
            summaryEn = "Structured 6-to-12 month Current Affairs revision blueprint for MLT exams: New Ministry of Health initiatives (Sickle Cell Anemia Elimination Mission 2047, TB Mukt Bharat, HPV vaccination), National & International Summits (G20, BRICS), Padma/Nobel/Sports winners, Important Appointments, and Books & Authors.",
            summaryHi = "लैब टेक्नीशियन परीक्षाओं हेतु 6-12 माह के करेंट अफेयर्स की रणनीति: सिकल सेल एनीमिया उन्मूलन मिशन 2047, टीबी मुक्त भारत, सम्मेलन, पुरस्कार एवं खेल।",
            principleEn = "In Paramedical CBT exams, current affairs questions disproportionately focus on Healthcare Missions, Science & Space achievements, National Sports awards, and major Indian Government schemes from the past 12 months.",
            principleHi = "पैरामेडिकल परीक्षाओं में स्वास्थ्य मिशन (सिकल सेल 2047, टीबी मुक्त भारत), विज्ञान-अंतरिक्ष व खेलों से सर्वाधिक समसामयिक प्रश्न आते हैं।",
            procedureEn = "Maintain a monthly one-page current affairs notebook covering 5 buckets: 1. Health & Science, 2. Govt Schemes, 3. Appointments, 4. Awards/Sports, 5. Summits & Days.",
            procedureHi = "प्रतिमाह स्वास्थ्य, सरकारी योजनाएं, नियुक्तियां, पुरस्कार व खेलों के एक-पृष्ठ संक्षिप्त नोट्स बनाएं।",
            topicPairs = listOf(
                Triple("Flagship National Health Missions", "प्रमुख राष्ट्रीय स्वास्थ्य मिशन", listOf("National Sickle Cell Anaemia Elimination Mission — Target Year: 2047" to "राष्ट्रीय सिकल सेल एनीमिया उन्मूलन मिशन — लक्ष्य वर्ष: 2047", "PM TB Mukt Bharat Abhiyaan & Ayushman Vaya Vandana (70+ senior citizens)" to "टीबी मुक्त भारत अभियान एवं आयुष्मान वय वंदना (70+ वरिष्ठ नागरिक)")),
                Triple("High-Yield Static Books & Sports Terms", "प्रमुख पुस्तकें एवं खेल शब्दावली", listOf("Major Dhyan Chand Khel Ratna = Highest Indian Sports Honor (29 Aug Sports Day)" to "मेजर ध्यानचंद खेल रत्न सर्वोच्च खेल सम्मान (29 अगस्त खेल दिवस)", "Arjuna Award (Athletes), Dronacharya Award (Coaches)" to "अर्जुन पुरस्कार (खिलाड़ी), द्रोणाचार्य पुरस्कार (कोच)"))
            ),
            hyEn = listOf("National Sickle Cell Anaemia Elimination Mission targets eliminating Sickle Cell disease from India by 2047 (launched from Shahdol, MP in 2023).", "National Sports Day is celebrated on 29 August (Major Dhyan Chand's birthday).", "Ayushman Bharat PM-JAY covers health insurance up to Rs 5 lakh per family per year (extended to all 70+ citizens under Vaya Vandana)."),
            hyHi = listOf("राष्ट्रीय सिकल सेल एनीमिया उन्मूलन मिशन (शहडोल, MP से प्रारंभ) का लक्ष्य वर्ष 2047 है।", "राष्ट्रीय खेल दिवस 29 अगस्त को मेजर ध्यानचंद के जन्मदिवस पर मनाया जाता है।"),
            revEn = listOf("National Science Day = 28 February (C.V. Raman — Raman Effect).", "National Doctors' Day = 1 July (Dr. Bidhan Chandra Roy)."),
            revHi = listOf("राष्ट्रीय विज्ञान दिवस 28 फरवरी (रमन प्रभाव) और डॉक्टर्स डे 1 जुलाई को मनाया जाता है।")
        )
    )
}
