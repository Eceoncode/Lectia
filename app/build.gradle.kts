import java.text.Normalizer
import java.io.File

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.roborazzi)
  alias(libs.plugins.secrets)
}

android {
  namespace = "com.example.lectia"
  compileSdk = 36

    defaultConfig {
        applicationId = "com.example.lectia"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

  signingConfigs {
    create("release") {
      val keystorePath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      storeFile = file(keystorePath)
      storePassword = System.getenv("STORE_PASSWORD")
      keyAlias = "upload"
      keyPassword = System.getenv("KEY_PASSWORD")
    }
  }

  buildTypes {
    release {
      isCrunchPngs = false
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      signingConfig = signingConfigs.getByName("release")
    }
    debug {
      signingConfig = signingConfigs.getByName("debug")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
}

secrets {
  propertiesFileName = ".env"
  defaultPropertiesFileName = ".env.example"
}

dependencies {
  implementation(platform(libs.androidx.compose.bom))
  implementation(platform(libs.firebase.bom))
  implementation(libs.androidx.activity.compose)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  implementation(libs.androidx.navigation.compose)
  implementation(libs.androidx.room.ktx)
  implementation(libs.androidx.room.runtime)
  implementation(libs.coil.compose)
  implementation(libs.converter.moshi)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  implementation(libs.logging.interceptor)
  implementation(libs.moshi.kotlin)
  implementation(libs.okhttp)
  implementation(libs.retrofit)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  testImplementation(libs.roborazzi)
  testImplementation(libs.roborazzi.compose)
  testImplementation(libs.roborazzi.junit.rule)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  "ksp"(libs.androidx.room.compiler)
  "ksp"(libs.moshi.kotlin.codegen)
}

tasks.register("fixResourceNames") {
    doLast {
        val drawableDir = file("src/main/res/drawable")
        val files = drawableDir.listFiles() ?: return@doLast
        
        fun normalizeName(input: String): String {
            return Normalizer.normalize(input.lowercase(), Normalizer.Form.NFD)
                .replace("ı", "i")
                .replace("ç", "c")
                .replace("ş", "s")
                .replace("ö", "o")
                .replace("ü", "u")
                .replace("ğ", "g")
                .replace("â", "a")
                .replace("î", "i")
                .replace("û", "u")
                .replace("\\p{InCombiningDiacriticalMarks}+".toRegex(), "")
                .replace("[^a-z0-9]".toRegex(), "_")
                .let { 
                    var res = it
                    while (res.contains("__")) res = res.replace("__", "_")
                    res.trim('_')
                }.let { 
                    if (it.isNotEmpty() && it.first().isDigit()) "i$it" else it
                }
        }

        // Phase 1: Clean up names
        files.forEach { file ->
            val name = file.name
            if (name == "ic_launcher_background.xml" || name == "ic_launcher_foreground.png") return@forEach
            
            val baseName = name.substringBeforeLast(".")
            val extension = name.substringAfterLast(".", "")
            val newBase = normalizeName(baseName)
            val newName = if (extension.isNotEmpty()) "$newBase.$extension" else newBase

            if (name != newName) {
                val target = File(drawableDir, newName)
                if (target.exists()) {
                    // If target exists, this is a duplicate or a case/normalization collision
                    // We'll handle it in Phase 2, but for now let's try to merge them
                    if (file.delete()) {
                        println("Deleted colliding file: $name (target $newName already exists)")
                    }
                } else {
                    if (file.renameTo(target)) {
                        println("Renamed: $name -> $newName")
                    } else {
                        println("Failed to rename: $name")
                    }
                }
            }
        }
        
        // Specifically fix remaining 'rak_m' or other weird artifacts if Phase 1 missed them due to existing targets
        drawableDir.listFiles()?.forEach { file ->
            if (file.name.contains("rak_m") || file.name.contains("̈")) {
                val clean = normalizeName(file.name.substringBeforeLast(".")) + "." + file.extension
                val target = File(drawableDir, clean)
                if (target.exists() && target != file) {
                    file.delete()
                } else if (target != file) {
                    file.renameTo(target)
                }
            }
        }

        // Phase 2: Final duplicate cleanup
        val finalFiles = drawableDir.listFiles() ?: return@doLast
        val groups = finalFiles.groupBy { normalizeName(it.name.substringBeforeLast(".")) }
        groups.forEach { (_, fileList) ->
            if (fileList.size > 1) {
                val sorted = fileList.sortedWith(compareByDescending<File> { 
                    when(it.extension.lowercase()) {
                        "webp" -> 3
                        "png" -> 2
                        "jpg" -> 1
                        "jpeg" -> 1
                        else -> 0
                    }
                })
                
                val toKeep = sorted.first()
                sorted.drop(1).forEach { fileToDelete ->
                    if (fileToDelete.delete()) {
                        println("Deleted duplicate: ${fileToDelete.name} (kept ${toKeep.name})")
                    }
                }
            }
        }
    }
}
