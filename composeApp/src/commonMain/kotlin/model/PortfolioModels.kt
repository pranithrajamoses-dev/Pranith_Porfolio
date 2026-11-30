package model

data class NavItem(
    val title: String,
    val targetSection: String
)

data class MetricBadgeData(
    val label: String,
    val value: String,
    val isHighlighted: Boolean = false
)

data class ProjectItem(
    val id: String,
    val title: String,
    val category: String,
    val metric: String,
    val summary: String,
    val highlights: List<String>,
    val techChips: List<String>
)

data class ExperienceItem(
    val company: String,
    val role: String,
    val location: String,
    val period: String,
    val domain: String,
    val bulletPoints: List<String>,
    val technologies: List<String>
)

data class SkillCategory(
    val categoryName: String,
    val skills: List<String>
)

object PortfolioData {
    val navItems = listOf(
        NavItem("About", "about"),
        NavItem("Skills", "skills"),
        NavItem("Experience", "experience"),
        NavItem("Projects", "projects"),
        NavItem("Resume", "resume"),
        NavItem("Contact", "contact")
    )

    val metrics = listOf(
        MetricBadgeData("UDP Communication", "<100ms Latency", isHighlighted = true),
        MetricBadgeData("Arresting Gear Systems", "RSAF Telemetry", isHighlighted = false),
        MetricBadgeData("Field Hardware Links", "Fiber & RF Links", isHighlighted = false),
        MetricBadgeData("Academic Merit", "79.5% Distinction", isHighlighted = false)
    )

    val projects = listOf(
        ProjectItem(
            id = "rsaf-tower",
            title = "RSAF – Arresting Gear Tower Control System",
            category = "Defense & Real-Time Telemetry",
            metric = "<100ms UDP",
            summary = "Mission-critical runway arresting gear control and monitoring application deployed for airbase flight line operations.",
            highlights = listOf(
                "Engineered high-throughput UDP socket telemetry for real-time engagement and status monitoring of BAK-14 and BAK-15 cable systems.",
                "Maintained verified round-trip communication latency under 100ms for continuous hardware synchronization.",
                "Integrated real-time live camera feeds and Network Video Recorder (NVR) capture for flight line diagnostics.",
                "Built tactical high-contrast operational dashboards for hardware telemetry and rapid fault isolation."
            ),
            techChips = listOf("Kotlin", "Android SDK", "UDP Sockets", "Real-Time Telemetry", "NVR Video", "Clean Architecture")
        ),
        ProjectItem(
            id = "rsaf-workshop",
            title = "RSAF – Arresting Gear Workshop Monitoring System",
            category = "Diagnostics & Maintenance Engineering",
            metric = "Fiber & RF Links",
            summary = "Dedicated workshop diagnostics and continuous health monitoring application for mechanical arresting gear maintenance crews.",
            highlights = listOf(
                "Implemented continuous health monitoring, automated hardware state validation, and on-device telemetry logging.",
                "Multi-channel communication pipelines supporting synchronized fiber-optic and radio frequency (RF) links.",
                "Deterministic sub-100ms control response under industrial and flight-line operational environments.",
                "Structured diagnostic logging and hardware fault status classification."
            ),
            techChips = listOf("Kotlin", "UDP Networking", "Fiber Optics", "RF Transceivers", "Hardware Telemetry", "Diagnostics")
        ),
        ProjectItem(
            id = "herdex",
            title = "Herdex – Livestock Management Platform",
            category = "Enterprise IoT & Agritech",
            metric = "RFID Scanning",
            summary = "Commercial livestock tracking ecosystem integrating handheld and stationary RFID hardware readers with enterprise backend services.",
            highlights = listOf(
                "Engineered native Android integration with physical RFID scanners for low-latency animal tag identification.",
                "Structured local SQLite/Room database persistence for local records and reliable REST API data flow.",
                "Coordinated background data ingestion and task execution using Kotlin Coroutines and WorkManager.",
                "Designed clean, reactive UI workflows utilizing Jetpack Compose and StateFlow."
            ),
            techChips = listOf("Kotlin", "Jetpack Compose", "RFID Hardware", "Room Database", "WorkManager", "REST APIs")
        ),
        ProjectItem(
            id = "hrms",
            title = "Enterprise HRMS Software",
            category = "Enterprise Workforce Systems",
            metric = "Modular MVVM",
            summary = "Full-featured mobile human resources management solution streamlining workforce operations, attendance, and personnel records.",
            highlights = listOf(
                "Implemented modular Clean Architecture with MVVM pattern and reactive StateFlow state pipelines.",
                "Automated attendance recording, leave management, and workforce request approval workflows.",
                "Integrated asynchronous RESTful communications using Retrofit, OkHttp, and token validation."
            ),
            techChips = listOf("Kotlin", "Clean Architecture", "MVVM", "Retrofit", "Coroutines Flow", "Unit Testing")
        ),
        ProjectItem(
            id = "rast-cougar",
            title = "RAST-Cougar – RAST BDS Control Software",
            category = "Real-Time Desktop Systems",
            metric = "C++ / Qt Creator",
            summary = "High-performance desktop multimedia control and real-time hardware telemetry coordination software.",
            highlights = listOf(
                "Engineered desktop control application managing high-throughput synchronized audio/video playback.",
                "Implemented bidirectional UDP socket communication for low-latency hardware synchronization."
            ),
            techChips = listOf("C++", "Qt Creator", "UDP Sockets", "Real-Time Multimedia", "Desktop Systems")
        )
    )

    val experiences = listOf(
        ExperienceItem(
            company = "AVC Defense",
            role = "Software Engineer",
            location = "Riyadh, Saudi Arabia",
            period = "December 2024 – Present",
            domain = "Defense Systems & Mission-Critical Telemetry",
            bulletPoints = listOf(
                "Architected end-to-end communication data flows and Android operational interface for Royal Saudi Air Force (RSAF) runway arresting gear systems.",
                "Engineered high-throughput UDP socket telemetry enabling real-time monitoring and control of BAK-14 and BAK-15 systems under verified sub-100ms latency tolerances.",
                "Integrated live camera video streaming feeds and Network Video Recorder (NVR) capture for flight line operational oversight and diagnostics.",
                "Developed field workshop diagnostic suites utilizing fiber-optic and radio frequency (RF) transceiver hardware modules."
            ),
            technologies = listOf("Kotlin", "Android SDK", "UDP Sockets", "Real-Time Telemetry", "Live Video / NVR", "Fiber & RF")
        ),
        ExperienceItem(
            company = "Ascending Software",
            role = "Mobile App Developer / Android Developer",
            location = "Tamil Nadu, India",
            period = "April 2022 – November 2024",
            domain = "Enterprise Mobile Applications & IoT Tracking",
            bulletPoints = listOf(
                "Engineered the Herdex cattle tracking platform from initial architecture through deployment, integrating RFID scanning hardware with native Android services.",
                "Developed and scaled full enterprise HRMS modules managing employee records, real-time attendance logging, and workforce operations.",
                "Implemented reactive, responsive Android UI utilizing Kotlin, Jetpack Compose, ViewModels, and Coroutines StateFlow.",
                "Structured local SQLite/Room database persistence for local records and reliable REST API data handling."
            ),
            technologies = listOf("Kotlin", "Jetpack Compose", "Coroutines Flow", "Room Database", "WorkManager", "REST APIs")
        )
    )

    val skillCategories = listOf(
        SkillCategory("Programming Languages", listOf("Kotlin", "Java", "C#", "Python", "SQL", "C++")),
        SkillCategory("Android Development", listOf("Android SDK", "Jetpack Compose", "Android Jetpack", "XML Layouts", "Material Design", "Navigation", "Lifecycle", "ViewModel", "WorkManager", "Foreground Services")),
        SkillCategory("Architecture & Design", listOf("Clean Architecture", "MVVM", "Repository Pattern", "Layered Architecture", "Modular Architecture", "Event-Driven")),
        SkillCategory("Concurrency & State", listOf("Kotlin Coroutines", "Flow", "StateFlow", "LiveData", "Multithreading", "Background Tasks")),
        SkillCategory("Networking & Protocols", listOf("RESTful APIs", "Retrofit", "OkHttp", "TCP/IP", "UDP Sockets", "Ethernet", "HTTP/HTTPS", "JSON")),
        SkillCategory("Real-Time & Media", listOf("Real-Time Data Processing", "Live Video Streaming", "Media Recording", "NVR Integration", "On-Device Diagnostic Logging")),
        SkillCategory("Databases & Storage", listOf("Room Database", "SQLite", "MySQL", "PostgreSQL", "MS SQL Server", "Azure SQL")),
        SkillCategory("Testing & Quality", listOf("JUnit", "Espresso", "Mockito", "Unit Testing", "UI Testing", "TDD")),
        SkillCategory("Tools & Version Control", listOf("Android Studio", "Git", "GitHub Actions", "Gradle", "Qt Creator", "VS Code", "Bitbucket", "Jenkins"))
    )
}
