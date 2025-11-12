plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
   // id("org.jetbrains.kotlin.plugin.compose")
    kotlin("plugin.compose")  // ✅ FIXED: Use this instead of string ID
    id("com.google.gms.google-services")


}

android {
    namespace = "skosana.avianaapp1"
    compileSdk = 35

    defaultConfig {
        applicationId = "skosana.avianaapp1"
        minSdk = 26
        //noinspection OldTargetApi
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    /*composeOptions {
        kotlinCompilerExtensionVersion = "1.9.1"
    }*/
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    //buildToolsVersion = "34.0.0"
}

dependencies {
    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")  // ✅ Updated version
    implementation("androidx.room:room-ktx:2.6.1")      // ✅ Updated version

    // Realm Database
    implementation("io.realm.kotlin:library-base:1.15.0")  // ✅ Updated version

    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")       // ✅ Updated version
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")  // ✅ Updated version
    implementation("androidx.activity:activity-compose:1.8.2")        // ✅ Updated version

    // Compose
    implementation(platform("androidx.compose:compose-bom:2023.08.00"))  // ✅ Stable BOM
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")  // ✅ Fixed: removed -android suffix

    // Google Maps
    implementation("com.google.android.gms:play-services-maps:18.2.0")    // ✅ Updated version
    implementation("com.google.maps.android:maps-compose:2.11.4")         // ✅ Updated version
    implementation("com.google.android.gms:play-services-location:21.0.1") // ✅ Updated version

    // Work Manager
    implementation("androidx.work:work-runtime-ktx:2.8.1")  // ✅ Updated version

    // Firebase
    implementation(platform("com.google.firebase:firebase-bom:32.7.0"))  // ✅ Use BOM for consistent versions
    implementation("com.google.firebase:firebase-database")
    implementation("com.google.firebase:firebase-messaging")
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-storage")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.9.4")

    // Ktor - Updated to modern version
    val ktorVersion = "2.3.7"  // ✅ Updated version
    implementation("io.ktor:ktor-client-core:$ktorVersion")
    implementation("io.ktor:ktor-client-cio:$ktorVersion")
    implementation("io.ktor:ktor-client-logging:$ktorVersion")

    // Retrofit - Fixed versions
    implementation("com.squareup.retrofit2:retrofit:2.9.0")           // ✅ Fixed version
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")     // ✅ Fixed version
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0") // ✅ Updated version
    implementation("com.squareup.okhttp3:okhttp:4.12.0")              // ✅ Updated version

    // Coil
    implementation("io.coil-kt:coil-compose:2.5.0")  // ✅ Updated version

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")  // ✅ Updated version
    implementation("com.jakewharton.retrofit:retrofit2-kotlin-coroutines-adapter:0.9.2")

    // Google Places
    implementation("com.google.android.libraries.places:places:3.3.0")  // ✅ Updated version

    // Navigation & UI
    implementation("androidx.navigation:navigation-compose:2.7.5")      // ✅ Updated version
    implementation("androidx.compose.material:material-icons-extended:1.5.4")  // ✅ Added version

    // DataStore
    implementation("androidx.datastore:datastore-preferences:1.0.0")    // ✅ Fixed DataStore
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")  // ✅ Updated version

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2023.08.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}