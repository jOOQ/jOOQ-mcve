subprojects {
    repositories {
        // Only use the local Maven repository for jOOQ builds you've installed yourself (e.g. snapshots).
        // An unfiltered mavenLocal() can shadow Maven Central with incomplete artifacts.
        mavenLocal {
            content {
                includeGroupByRegex("org\\.jooq(\\..*)?")
            }
        }
        mavenCentral()
        maven {
            url = uri("https://repo.jooq.org/repo")
            credentials {
                username = System.getProperty("jooqUsername")
                password = System.getProperty("jooqPassword")
            }
            content {
                includeGroupByRegex("org\\.jooq(\\..*)?")
            }
        }
        maven {
            url = uri("https://repo.jooq.org/snapshots")
            credentials {
                username = System.getProperty("jooqUsername")
                password = System.getProperty("jooqPassword")
            }
            content {
                includeGroupByRegex("org\\.jooq(\\..*)?")
            }
            mavenContent {
                snapshotsOnly()
            }
        }
    }

    group = "org.jooq"
    version = "3.21.10"
}