// Coverage gates for sections under active CI work.
// Only the classes listed below are enforced; UI and generated classes are excluded on purpose.
// Add new roles classes to the relevant includedPrefixes as the section grows.
//
// The helpers live in an object instead of top-level script functions on purpose: task actions
// that call top-level script functions capture the script object, which is not serializable and
// breaks the configuration cache (org.gradle.configuration-cache=true).

import javax.xml.parsers.DocumentBuilderFactory
import org.w3c.dom.Element

val rolesCoverageMinimum = 0.80

object CoverageGates {
    fun parseCoverageReport(report: File): org.w3c.dom.Document {
        val factory =
            DocumentBuilderFactory
                .newInstance()
                .apply {
                    // The JaCoCo report references report.dtd, which is not shipped with it.
                    setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false)
                    setFeature("http://xml.org/sax/features/external-general-entities", false)
                    setFeature("http://xml.org/sax/features/external-parameter-entities", false)
                }
        return factory.newDocumentBuilder().parse(report)
    }

    fun lineCoverageFor(
        report: File,
        includedPrefixes: List<String>,
        excludedMarkers: List<String> = listOf("\$Companion", "HiltModules"),
        excludedMethodNameContains: List<String> = emptyList()
    ): Pair<Long, Long> {
        val document = parseCoverageReport(report)
        var missed = 0L
        var covered = 0L
        val classes = document.getElementsByTagName("class")
        for (index in 0 until classes.length) {
            val classElement = classes.item(index) as Element
            val className = classElement.getAttribute("name")
            if (includedPrefixes.none { className.startsWith(it) }) continue
            if (excludedMarkers.any { className.contains(it) }) continue

            if (excludedMethodNameContains.isEmpty()) {
                val children = classElement.childNodes
                for (childIndex in 0 until children.length) {
                    val child = children.item(childIndex)
                    if (child is Element &&
                        child.tagName == "counter" &&
                        child.getAttribute("type") == "LINE"
                    ) {
                        missed += child.getAttribute("missed").toLong()
                        covered += child.getAttribute("covered").toLong()
                    }
                }
            } else {
                val methods = classElement.getElementsByTagName("method")
                for (methodIndex in 0 until methods.length) {
                    val method = methods.item(methodIndex) as Element
                    val methodName = method.getAttribute("name")
                    if (excludedMethodNameContains.any { methodName.contains(it) }) continue
                    val counters = method.getElementsByTagName("counter")
                    for (counterIndex in 0 until counters.length) {
                        val counter = counters.item(counterIndex) as Element
                        if (counter.getAttribute("type") == "LINE") {
                            missed += counter.getAttribute("missed").toLong()
                            covered += counter.getAttribute("covered").toLong()
                        }
                    }
                }
            }
        }
        return missed to covered
    }

    fun failBelowMinimum(
        label: String,
        covered: Long,
        missed: Long,
        minimum: Double
    ) {
        val total = missed + covered
        check(total > 0) { "No coverage data found for $label." }

        val percentage = covered.toDouble() / total * 100
        val formatted = "%.1f".format(percentage)
        println("$label line coverage: $formatted% ($covered/$total lines)")

        check(percentage >= minimum * 100) {
            "$label line coverage is $formatted%, below the required ${minimum * 100}%."
        }
    }
}

tasks.register("verifyRolesCoverage") {
    group = "verification"
    description = "Fails if line coverage for the roles logic section is below the minimum."
    dependsOn("createDebugUnitTestCoverageReport")

    val reportFile = layout.buildDirectory.file("reports/coverage/test/debug/report.xml")
    val minimum = rolesCoverageMinimum
    inputs.file(reportFile)

    doLast {
        val report = reportFile.get().asFile
        check(report.exists()) { "Coverage report not found: $report" }

        val includedPrefixes =
            listOf(
                "com/gerardo/ecommerceappmvvm/presentation/screens/roles/RolesViewModel",
                "com/gerardo/ecommerceappmvvm/presentation/navigation/RolRouteMapperKt"
            )

        val (missed, covered) = CoverageGates.lineCoverageFor(report, includedPrefixes)
        CoverageGates.failBelowMinimum("Roles logic section", covered, missed, minimum)
    }
}

tasks.register("verifyRolesUiCoverage") {
    group = "verification"
    description = "Fails if line coverage for the roles UI section is below the minimum."

    val reportDir = layout.buildDirectory.dir("reports/coverage/androidTest/debug")
    val minimum = rolesCoverageMinimum
    inputs.dir(reportDir).optional(true)

    doLast {
        val dir = reportDir.get().asFile
        val report =
            dir
                .walkTopDown()
                .firstOrNull { it.isFile && it.name == "report.xml" }
        check(report != null && report.exists()) {
            "Android test coverage report not found under: $dir. Run the roles instrumented tests with coverage first."
        }

        val includedPrefixes =
            listOf(
                "com/gerardo/ecommerceappmvvm/presentation/screens/roles/RolesScreenKt",
                "com/gerardo/ecommerceappmvvm/presentation/screens/roles/components/RolesContentKt",
                "com/gerardo/ecommerceappmvvm/presentation/screens/roles/components/RolesItemKt"
            )

        val (missed, covered) =
            CoverageGates.lineCoverageFor(
                report = report!!,
                includedPrefixes = includedPrefixes,
                excludedMarkers = listOf("\$Companion", "HiltModules", "Preview"),
                excludedMethodNameContains = listOf("Preview")
            )
        CoverageGates.failBelowMinimum("Roles UI section", covered, missed, minimum)
    }
}
