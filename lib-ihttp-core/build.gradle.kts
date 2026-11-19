import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.serialization)
}

kotlin {
    android {
        namespace = "com.ustadmobile.ihttp.core"
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt())
        }
        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
        }
    }
    jvmToolchain(libs.versions.jvm.toolchain.get().toInt())

    jvm {

    }

    js(IR) {
        useCommonJs()
        browser {

        }

    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(kotlin("stdlib-common"))
                implementation(libs.coroutines)
                implementation(libs.ktor.client.core)
                api(libs.kotlinxio.core)
            }
        }


        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation(kotlin("test-common"))
            }
        }


        val jvmMain by getting {
            dependencies {
                implementation(libs.okhttp)
                implementation(project(":lib-ihttp-iostreams"))
            }
        }

        val jvmTest by getting {
            dependsOn(commonTest)
            dependencies {
                implementation(project(":lib-test-common"))
            }
        }

        val androidMain by getting {
            dependencies {
                implementation(project(":lib-ihttp-iostreams"))
            }
        }

    }
}
