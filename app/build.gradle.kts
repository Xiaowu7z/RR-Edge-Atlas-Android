plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

fun requiredReleaseEnv(name: String): String =
    System.getenv(name)?.takeIf { it.isNotBlank() }
        ?: throw GradleException("正式构建缺少环境变量：$name")

val releaseStoreFile = System.getenv("RR_RELEASE_STORE_FILE")?.takeIf { it.isNotBlank() }

android {
    namespace = "com.cfoptimizer"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.cfoptimizer"
        minSdk = 29
        targetSdk = 34
        versionCode = 22
        versionName = "2.8.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    val releaseSigning = releaseStoreFile?.let { storePath ->
        signingConfigs.create("rrRelease") {
            storeFile = file(storePath)
            storePassword = requiredReleaseEnv("RR_RELEASE_STORE_PASSWORD")
            keyAlias = requiredReleaseEnv("RR_RELEASE_KEY_ALIAS")
            keyPassword = requiredReleaseEnv("RR_RELEASE_KEY_PASSWORD")
            enableV1Signing = true
            enableV2Signing = true
            enableV3Signing = true
            enableV4Signing = false
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            signingConfig = releaseSigning
        }
    }

    sourceSets["main"].apply {
        manifest.srcFile("AndroidManifest.xml")
        java.srcDirs("src")
        res.srcDirs("res")
        assets.srcDirs("assets")
    }
}

dependencies {
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
}
