// OmniMessage_Surgical/data/build.gradle.kts
plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.omnimsg.data"
    compileSdk = 34

    defaultConfig {
        minSdk = 26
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
    
    // 依赖其他模块
    implementation(project(":core"))
    implementation(project(":domain"))
    
    // 数据层特定依赖（暂时不添加Room，先建立基础）
    // 后续按需添加：Room、Retrofit等
    
    // 测试
    testImplementation(libs.findLibrary("junit").get())
    androidTestImplementation(libs.findLibrary("ext-junit").get())
}