import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
}

kotlin {
    android {
        namespace = "com.ustadmobile.ihttp.nanohttpd"
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt())
        }
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
        }

        withDeviceTest {
            instrumentationRunner =
                "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    jvmToolchain(libs.versions.jvm.toolchain.get().toInt())

    jvm{

    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                api(project(":lib-ihttp-core"))
                implementation(libs.nanohttpd)
                api(libs.kotlinxio.core)
            }
        }
    }
}
