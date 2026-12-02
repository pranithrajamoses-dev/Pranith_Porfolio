package model

/*
 * All portfolio copy lives here. Every statement is sourced from
 * docs/content/FACTUAL_PROFILE.md and the published resume; do not add claims,
 * metrics or dates that are not verified there.
 *
 * Confidentiality: defense work is described generically ("aircraft arresting
 * systems"); the customer and equipment designations are not named on the site.
 */

data class NavItem(
    val title: String,
    val targetSection: String
)

data class GlanceItem(
    val label: String,
    val value: String,
    val detail: String? = null
)

data class SkillCategory(
    val categoryName: String,
    val skills: List<String>
)

data class ExperienceItem(
    val company: String,
    val role: String,
    val location: String,
    val period: String,
    val domain: String,
    val bulletPoints: List<String>,
    val technologies: List<String>,
    val isCurrent: Boolean = false
)

data class ProjectItem(
    val id: String,
    val number: String,
    val title: String,
    val category: String,
    val organization: String?,
    val period: String?,
    val platform: String,
    val summary: String,
    val responsibilities: List<String>,
    val highlights: List<String>,
    val techChips: List<String>
)

data class Education(
    val degree: String,
    val institution: String,
    val years: String,
    val score: String
)

data class ResumeFile(
    val path: String,
    val fileName: String,
    val description: String
)

enum class ContactKind { Email, Phone, GitHub, LinkedIn }

data class ContactChannel(
    val kind: ContactKind,
    val label: String,
    val displayValue: String,
    val url: String,
    val whatsAppUrl: String? = null
)

object PortfolioData {
    const val name = "Pranith Raja Moses"
    val titleParts = listOf("Android Software Engineer", "Kotlin & Java", "Real-Time Systems")
    const val intro = "Software engineer with experience developing Android applications, " +
        "real-time communication systems, and enterprise software solutions. Focused on Kotlin, " +
        "Java, system integration, and reliable application development."
    const val location = "Riyadh, Saudi Arabia"

    const val email = "pranithrajamoses@gmail.com"
    const val githubUrl = "https://github.com/pranithrajamoses-dev"

    /** LinkedIn profile URL. The contact row and footer link appear only when this is set. */
    val linkedInUrl: String? = null

    val navItems = listOf(
        NavItem("Home", "home"),
        NavItem("About", "about"),
        NavItem("Skills", "skills"),
        NavItem("Experience", "experience"),
        NavItem("Projects", "projects"),
        NavItem("Resume", "resume"),
        NavItem("Contact", "contact")
    )

    val glance = listOf(
        GlanceItem("Current role", "Software Engineer, AVC Defense", "Dec 2024 – Present · Riyadh"),
        GlanceItem("Previously", "Android Developer, Ascending Software", "Apr 2022 – Nov 2024 · Tamil Nadu, India"),
        GlanceItem("Focus", "Android · Kotlin & Java · UDP / TCP networking"),
        GlanceItem("Education", "B.E. Electronics & Communication", "Anna University · 2022")
    )

    const val aboutTitle = "Reliable Android software for real-time and enterprise systems"

    val aboutParagraphs = listOf(
        "I'm an Android software engineer based in Riyadh, Saudi Arabia, with experience across " +
            "defense and enterprise software. At AVC Defense I build Android applications for real-time " +
            "aircraft arresting systems: UDP communication, live video and NVR integration, and diagnostic " +
            "tools that run over fiber and RF links.",
        "Before that, at Ascending Software in India, I developed enterprise Android applications, " +
            "including the Herdex livestock management platform, which I built from conception to " +
            "deployment, and an enterprise HR management system.",
        "My work centres on Kotlin and Java, MVVM and Clean Architecture, Coroutines and Flow, and " +
            "software that integrates closely with hardware and networks."
    )

    val focusAreas = listOf(
        "Android application development",
        "Kotlin and Java",
        "Real-time networking (UDP, TCP/IP)",
        "Application architecture (MVVM, Clean Architecture)",
        "System and hardware integration",
        "Enterprise application development",
        "Cross-functional engineering"
    )

    const val skillsIntro = "Grouped by area, drawn from my professional and project work."

    val skillCategories = listOf(
        SkillCategory(
            "Programming languages",
            listOf("Kotlin", "Java", "C++", "C#", "Python", "SQL")
        ),
        SkillCategory(
            "Android development",
            listOf(
                "Android SDK", "Jetpack Compose", "Android Jetpack", "ViewModel", "Lifecycle",
                "Navigation", "WorkManager", "Foreground Services", "Coroutines", "Flow / StateFlow",
                "LiveData", "Multithreading", "XML Layouts", "Material Design"
            )
        ),
        SkillCategory(
            "Architecture and design",
            listOf(
                "Clean Architecture", "MVVM", "Repository Pattern", "Layered Architecture",
                "Modular Architecture", "Event-Driven Architecture"
            )
        ),
        SkillCategory(
            "Networking and communication",
            listOf(
                "UDP", "TCP/IP", "Socket Programming", "Ethernet", "HTTP/HTTPS",
                "Client-Server Architecture", "Real-Time Data Processing", "Live Video Streaming",
                "NVR Integration"
            )
        ),
        SkillCategory(
            "Backend and APIs",
            listOf(
                "RESTful APIs", "Retrofit", "OkHttp", "JSON", "Firebase Authentication",
                "Cloud Firestore", "Flask", "AWS (basics)"
            )
        ),
        SkillCategory(
            "Databases",
            listOf("Room", "SQLite", "MySQL", "PostgreSQL", "Microsoft SQL Server", "Azure SQL")
        ),
        SkillCategory(
            "Testing",
            listOf("JUnit", "Espresso", "Mockito", "Unit Testing", "UI Testing", "Test-Driven Development")
        ),
        SkillCategory(
            "Development tools",
            listOf(
                "Android Studio", "Git", "GitHub", "Bitbucket", "Gradle", "GitHub Actions", "Jenkins",
                "Qt Creator", "Visual Studio", "VS Code"
            )
        )
    )

    val experiences = listOf(
        ExperienceItem(
            company = "AVC Defense",
            role = "Software Engineer",
            location = "Riyadh, Saudi Arabia",
            period = "December 2024 – Present",
            domain = "Defense systems · Real-time telemetry",
            bulletPoints = listOf(
                "Architected end-to-end communication data flows and the Android operator interface for runway aircraft arresting systems.",
                "Built UDP socket telemetry for real-time monitoring and control of aircraft arresting systems within sub-100 ms latency tolerances.",
                "Integrated live video streaming and Network Video Recorder (NVR) capture for flight-line oversight and diagnostics.",
                "Developed a workshop diagnostics suite using fiber-optic and RF transceiver modules."
            ),
            technologies = listOf("Kotlin", "Android SDK", "UDP", "Live video / NVR", "Fiber & RF"),
            isCurrent = true
        ),
        ExperienceItem(
            company = "Ascending Software",
            role = "Android Developer",
            location = "Tamil Nadu, India",
            period = "April 2022 – November 2024",
            domain = "Enterprise mobile applications · IoT",
            bulletPoints = listOf(
                "Built the Herdex livestock management platform from conception to deployment, integrating RFID scanning hardware with native Android services.",
                "Developed and scaled enterprise HRMS modules for attendance, leave tracking and personnel records.",
                "Implemented reactive Android UI with Kotlin, Jetpack Compose, ViewModels and Coroutines StateFlow.",
                "Structured local Room / SQLite persistence and REST API data handling."
            ),
            technologies = listOf("Kotlin", "Jetpack Compose", "Coroutines / Flow", "Room", "WorkManager", "REST APIs")
        )
    )

    const val projectsIntro = "Professional work from defense and enterprise projects. Descriptions are " +
        "kept public-safe; screenshots and source code are not published."

    val projects = listOf(
        ProjectItem(
            id = "arresting-tower-control",
            number = "01",
            title = "Aircraft Arresting System – Tower Control",
            category = "Defense · Real-time systems",
            organization = "AVC Defense",
            period = "May 2025 – Present",
            platform = "Android",
            summary = "Android control and monitoring application for runway aircraft arresting systems used in airbase flight-line operations.",
            responsibilities = listOf(
                "Architected the communication data flows and the Android operator interface.",
                "Built bidirectional UDP telemetry for monitoring and control of the arresting systems.",
                "Integrated live camera feeds and Network Video Recorder (NVR) capture."
            ),
            highlights = listOf(
                "Round-trip communication latency under 100 ms.",
                "High-contrast operator dashboards with real-time fault diagnostics."
            ),
            techChips = listOf("Kotlin", "Android SDK", "UDP sockets", "Real-time telemetry", "Live video / NVR", "Bitbucket")
        ),
        ProjectItem(
            id = "arresting-workshop-monitoring",
            number = "02",
            title = "Aircraft Arresting System – Workshop Monitoring",
            category = "Defense · Diagnostics",
            organization = "AVC Defense",
            period = "May 2025 – Present",
            platform = "Android",
            summary = "Workshop diagnostics and health-monitoring application for aircraft arresting-system maintenance crews.",
            responsibilities = listOf(
                "Implemented continuous health monitoring and hardware state validation.",
                "Built communication over synchronized fiber-optic and RF links.",
                "Implemented diagnostic logging and hardware fault-status classification."
            ),
            highlights = listOf(
                "Sub-100 ms control response over fiber and RF links."
            ),
            techChips = listOf("Kotlin", "Android", "UDP", "Fiber & RF", "Health monitoring")
        ),
        ProjectItem(
            id = "herdex",
            number = "03",
            title = "Herdex – Livestock Management Platform",
            category = "Enterprise IoT · Agritech",
            organization = "Ascending Software",
            period = null,
            platform = "Android",
            summary = "Commercial livestock tracking platform integrating handheld and stationary RFID readers with enterprise backend services.",
            responsibilities = listOf(
                "Built the platform from conception to deployment.",
                "Integrated handheld and stationary RFID scanners with native Android services.",
                "Implemented Room / SQLite persistence and REST API data flow.",
                "Coordinated background work with Kotlin Coroutines and WorkManager."
            ),
            highlights = listOf(
                "Animal records and medical history synchronized through REST endpoints.",
                "Reactive UI built with Jetpack Compose and StateFlow."
            ),
            techChips = listOf("Kotlin", "Jetpack Compose", "RFID hardware", "Room", "WorkManager", "REST APIs")
        ),
        ProjectItem(
            id = "hrms",
            number = "04",
            title = "Enterprise HRMS",
            category = "Enterprise workforce systems",
            organization = "Ascending Software",
            period = null,
            platform = "Android",
            summary = "Mobile HR management application for attendance, leave and personnel records.",
            responsibilities = listOf(
                "Developed and scaled HRMS modules for attendance, leave tracking and workforce approvals.",
                "Integrated asynchronous REST communication with Retrofit and OkHttp."
            ),
            highlights = listOf(
                "Modular Clean Architecture with MVVM and StateFlow."
            ),
            techChips = listOf("Kotlin", "Clean Architecture", "MVVM", "Retrofit", "Coroutines / Flow")
        ),
        ProjectItem(
            id = "rast-cougar",
            number = "05",
            title = "RAST-Cougar – RAST BDS Control Software",
            category = "Desktop · Real-time multimedia",
            organization = null,
            period = "Dec 2024 – Feb 2025",
            platform = "Desktop (C++ / Qt)",
            summary = "Desktop application for synchronized audio and video playback with real-time hardware control.",
            responsibilities = listOf(
                "Developed the desktop application for high-performance audio and video playback.",
                "Implemented bidirectional UDP communication for hardware synchronization."
            ),
            highlights = emptyList(),
            techChips = listOf("C++", "Qt Creator", "UDP sockets", "Real-time multimedia")
        )
    )

    val education = Education(
        degree = "Bachelor of Engineering — Electronics and Communication Engineering",
        institution = "Anna University – SCAD College of Engineering and Technology",
        years = "2018 – 2022",
        score = "79.50%"
    )

    val resume = ResumeFile(
        path = "./Pranith-Android-Engineer-Resume.pdf",
        fileName = "Pranith-Android-Engineer-Resume.pdf",
        description = "Pranith-Android-Engineer-Resume.pdf · PDF · 183 KB"
    )

    const val contactIntro = "Open to Android and software engineering opportunities. " +
        "Reach me by email, phone or WhatsApp."
    const val contactLocation = "Based in Riyadh, Saudi Arabia (UTC+3)."

    val contactChannels: List<ContactChannel> = buildList {
        add(ContactChannel(ContactKind.Email, "Email", email, "mailto:$email"))
        add(
            ContactChannel(
                kind = ContactKind.Phone,
                label = "Saudi Arabia",
                displayValue = "+966 50 278 7720",
                url = "tel:+966502787720",
                whatsAppUrl = "https://wa.me/966502787720"
            )
        )
        add(
            ContactChannel(
                kind = ContactKind.Phone,
                label = "India",
                displayValue = "+91 93443 06632",
                url = "tel:+919344306632",
                whatsAppUrl = "https://wa.me/919344306632"
            )
        )
        add(ContactChannel(ContactKind.GitHub, "GitHub", "github.com/pranithrajamoses-dev", githubUrl))
        linkedInUrl?.let { url ->
            add(
                ContactChannel(
                    kind = ContactKind.LinkedIn,
                    label = "LinkedIn",
                    displayValue = url.removePrefix("https://").removePrefix("www.").trimEnd('/'),
                    url = url
                )
            )
        }
    }
}
