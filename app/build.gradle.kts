// OmniMessage_Surgical/app/build.gradle.kts
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.omnimsg"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.omnimsg"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    
    kotlinOptions {
        jvmTarget = "17"
    }
    
    // 暂时不使用Compose，先用传统View确保基础健康
    // buildFeatures { compose = true }
    
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    val libs = project.extensions.getByType<VersionCatalogsExtension>().named("libs")
    
    // 依赖项目模块
    implementation(project(":core"))
    implementation(project(":data"))
    implementation(project(":domain"))
    
    // 基础AndroidX依赖
    implementation(libs.findLibrary("core-ktx").get())
    implementation(libs.findLibrary("appcompat").get())
    implementation(libs.findLibrary("material").get())
    implementation(libs.findLibrary("lifecycle-runtime-ktx").get())
    
    // 测试
    testImplementation(libs.findLibrary("junit").get())
    androidTestImplementation(libs.findLibrary("ext-junit").get())
    androidTestImplementation(libs.findLibrary("espresso").get())
}