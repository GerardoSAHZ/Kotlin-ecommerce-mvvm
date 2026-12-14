// Coverage gates for sections under active CI work.
// Only the classes listed below are enforced; UI and generated classes are excluded on purpose.
// Add new roles-logic classes to includedPrefixes as the section grows.

val rolesCoverageMinimum = 0.80

tasks.register("verifyRolesCoverage") {
    group = "verification"
    description = "Fails if line coverage for the roles section is below the minimum."
    dependsOn("createDebugUnitTestCoverageReport")

    val reportFile = layout.buildDirectory.file("reports/coverage/test/debug/report.xml")
    val minimum = rolesCoverageMinimum
    inputs.file(reportFile)

    doLast {
        val report = reportFile.get().asFile
        check(report.exists()) { "Coverage report not found: $report" }

        val factory =
            javax.xml.parsers.DocumentBuilderFactory
                .newInstance()
                .apply {
                    // The JaCoCo report references report.dtd, which is not shipped with it.
                    setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false)
                    setFeature("http://xml.org/sax/features/external-general-entities", false)
                    setFeature("http://xml.org/sax/features/external-parameter-entities", false)
                }
        val document = factory.newDocumentBuilder().parse(report)

        val includedPrefixes =
            listOf(
                "com/gerardo/ecommerceappmvvm/presentation/screens/roles/RolesViewModel",
                "com/gerardo/ecommerceappmvvm/presentation/navigation/RolRouteMapperKt"
            )
        val excludedMarkers = listOf("\$Companion", "HiltModules")

        var missed = 0L
        var covered = 0L
        val classes = document.getElementsByTagName("class")
        for (index in 0 until classes.length) {
            val classElement = classes.item(index) as org.w3c.dom.Element
            val className = classElement.getAttribute("name")
            if (includedPrefixes.none { className.startsWith(it) }) continue
            if (excludedMarkers.any { className.contains(it) }) continue

            val children = classElement.childNodes
            for (childIndex in 0 until children.length) {
                val child = children.item(childIndex)
                if (child is org.w3c.dom.Element &&
                    child.tagName == "counter" &&
                    child.getAttribute("type") == "LINE"
                ) {
                    missed += child.getAttribute("missed").toLong()
                    covered += child.getAttribute("covered").toLong()
                }
            }
        }

        val total = missed + covered
        check(total > 0) { "No coverage data found for the roles section." }

        val percentage = covered.toDouble() / total * 100
        val formatted = "%.1f".format(percentage)
        println("Roles section line coverage: $formatted% ($covered/$total lines)")

        check(percentage >= minimum * 100) {
            "Roles section line coverage is $formatted%, below the required ${minimum * 100}%."
        }
    }
}
