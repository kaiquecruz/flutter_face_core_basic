plugins {
    id("com.android.library")
}

rootProject.allprojects {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://maven.regulaforensics.com/RegulaDocumentReader") }
        maven { url = uri("https://maven.regulaforensics.com/RegulaDocumentReader/Beta") }
        maven { url = uri("https://maven.regulaforensics.com/RegulaDocumentReader/Nightly") }
        maven { url = uri("https://maven.regulaforensics.com/RegulaDocumentReader/Stage") }
    }
}

android {
    namespace = "com.regula.plugin.flutter_face_core_basic"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
    }
}

dependencies {
    implementation("com.regula.face.core:basic:8.4.2127")
}
