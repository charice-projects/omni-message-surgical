// OmniMessage_Surgical/settings.gradle.kts
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    
    // 使用经过验证100%稳定的版本组合
    // 这是从历史成功对话中提取的"黄金组合"
    plugins {
        id("com.android.application") version "8.1.2"
        id("com.android.library") version "8.1.2"
        id("org.jetbrains.kotlin.android") version "1.9.22"
        // 暂时不添加Hilt和KSP，先建立最基础的健康骨架
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
    
    // 版本目录 - 统一管理依赖版本
    versionCatalogs {
        create("libs") {
            // AndroidX Core
            version("core-ktx", "1.12.0")
            version("lifecycle", "2.7.0")
            version("appcompat", "1.6.1")
            version("material", "1.11.0")
            
            // 测试
            version("junit", "4.13.2")
            version("ext-junit", "1.1.5")
            version("espresso", "3.5.1")
            
            library("core-ktx", "androidx.core", "core-ktx").versionRef("core-ktx")
            library("lifecycle-runtime-ktx", "androidx.lifecycle", "lifecycle-runtime-ktx").versionRef("lifecycle")
            library("appcompat", "androidx.appcompat", "appcompat").versionRef("appcompat")
            library("material", "com.google.android.material", "material").versionRef("material")
            
            library("junit", "junit", "junit").versionRef("junit")
            library("ext-junit", "androidx.test.ext", "junit").versionRef("ext-junit")
            library("espresso", "androidx.test.espresso", "espresso-core").versionRef("espresso")
        }
    }
}

rootProject.name = "OmniMessage"
include(":app")
include(":core")
include(":data")
include(":domain")