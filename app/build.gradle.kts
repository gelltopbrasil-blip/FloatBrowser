plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
// Versão do GeckoView vem do gradle.properties (fixe-a depois do primeiro build; veja o README)
val geckoVersion = (project.findProperty("geckoVersion") as String?) ?: "[128.0,134.0)"

android {
    namespace = "com.floatbrowser.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.floatbrowser.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 3
        versionName = "0.3"
        ndk { abiFilters += "arm64-v8a" }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }

    // Uso pessoal: debug e release usam a mesma chave fixa (app/debug.keystore, senha "android"),
    // que fica no repositório. Assim toda atualização instala por cima, sem secrets nem arquivos para guardar.
    signingConfigs {
        getByName("debug") {
            storeFile = file("debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false   // GeckoView usa JNI; ligue só depois de testar regras do R8
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    testOptions { unitTests.isReturnDefaultValues = true }
}
dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("org.mozilla.geckoview:geckoview:$geckoVersion")
    testImplementation("junit:junit:4.13.2")
}
