pluginManagement {
    repositories {

        maven { url=uri("https://maven.aliyun.com/repository/public")  }
        maven { url=uri("https://maven.aliyun.com/repository/google")  }
        maven { url=uri("https://maven.aliyun.com/repository/gradle-plugin")  }
        maven { url=uri("https://maven.aliyun.com/repository/central")  }


        maven { url=uri("https://repo.huaweicloud.com/repository/maven/")  }

        maven { url=uri("https://mirrors.cloud.tencent.com/nexus/repository/maven-public/")  }


        maven { url=uri("https://mirrors.163.com/maven/repository/maven-public/")  }


        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven { url=uri("https://maven.aliyun.com/repository/public")  }
        maven { url=uri("https://maven.aliyun.com/repository/google")  }
        maven { url=uri("https://maven.aliyun.com/repository/central")  }
        maven { url=uri("https://repo.huaweicloud.com/repository/maven/")  }
        maven { url=uri("https://mirrors.cloud.tencent.com/nexus/repository/maven-public/")  }
        maven { url=uri("https://mirrors.163.com/maven/repository/maven-public/")  }
        google()
        mavenCentral()
    }
}

rootProject.name = "ComposeApp"
include(":app")
