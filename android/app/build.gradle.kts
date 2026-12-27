plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.bizreach.agri"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.bizreach.agri"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    val uploadKeystore = System.getenv("ANDROID_KEYSTORE_PATH")
    val uploadAlias = System.getenv("ANDROID_KEY_ALIAS")
    val uploadKeyPassword = System.getenv("ANDROID_KEY_PASSWORD")
    val uploadStorePassword = System.getenv("ANDROID_STORE_PASSWORD")

    if (!uploadKeystore.isNullOrBlank() &&
        !uploadAlias.isNullOrBlank() &&
        !uploadKeyPassword.isNullOrBlank() &&
        !uploadStorePassword.isNullOrBlank()
    ) {
        signingConfigs {
            create("release") {
                storeFile = file(uploadKeystore)
                keyAlias = uploadAlias
                keyPassword = uploadKeyPassword
                storePassword = uploadStorePassword
            }
        }
        buildTypes {
            getByName("release") {
                signingConfig = signingConfigs.getByName("release")
            }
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
