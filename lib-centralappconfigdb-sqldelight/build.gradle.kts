import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.serialization)
    alias(libs.plugins.sqldelight)
}

sqldelight {
    databases {
        create("CentralAppConfigDb") {
            srcDirs("src/main/sqldelight")
            packageName.set("com.ustadmobile.centralappconfigdb.sqlite")
        }
    }
}

kotlin {
    android {
        namespace = "com.ustadmobile.systemdb.sqldelight"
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

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(kotlin("stdlib-common"))
                implementation(project(":lib-centralappconfigdb-common"))
                implementation(libs.openeel.thriftyhttp.xxhash)
                implementation(libs.coroutines)
                implementation(libs.ktor.client.core)
                implementation(libs.kotlinx.serialization)
                implementation(libs.coroutines)
                implementation(libs.ktor.client.core)
                implementation(libs.sqldelight.coroutine.extensions)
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
                implementation(libs.ktor.server.core)
                implementation(libs.kodein.di.framework.ktor.server.jvm)
                api(libs.sqldelight.sqlite.driver.jvm)
            }
        }

        val jvmTest by getting {
            dependencies {

            }
        }

        val androidMain by getting {
            dependencies {
                api(libs.sqldelight.sqlite.driver.android)
            }
        }

    }
}
