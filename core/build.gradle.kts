// OmniMessage_Surgical/core/build.gradle.kts
plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.omnimsg.core"
    compileSdk = 34

    defaultConfig {
        minSdk = 26  // TensorFlow Lite要求
        targetSdk = 34
        
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
}

dependencies {
    val libs = project.extensions.getByType<VersionCatalogsExtension>().named("libs")
    
    // 核心依赖 - 绝对最小集
    implementation(libs.findLibrary("core-ktx").get())
    implementation(libs.findLibrary("lifecycle-runtime-ktx").get())
    
    // 测试
    testImplementation(libs.findLibrary("junit").get())
    androidTestImplementation(libs.findLibrary("ext-junit").get())
}