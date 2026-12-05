<<<<<<< HEAD
=======
import java.net.URI

>>>>>>> 0b34b0b31c4cdf22f1267ae823c33e98f5f8a43b
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
<<<<<<< HEAD
        maven("https://raw.githubusercontent.com/lineage-next/gradle-generatebp/v1.32/.m2")
    }
}

=======
    }
}
>>>>>>> 0b34b0b31c4cdf22f1267ae823c33e98f5f8a43b
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
<<<<<<< HEAD
    }
}

rootProject.name = "Photos"
=======
        maven {
            url = URI.create("https://jitpack.io")
        }
    }
}

rootProject.name = "Calculator"
>>>>>>> 0b34b0b31c4cdf22f1267ae823c33e98f5f8a43b
include(":app")
