import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.ksp)
    alias(libs.plugins.atomicfu)
    alias(libs.plugins.serialization)
}

kotlin {
    android {
        namespace = "com.ustadmobile.libcache"
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt())
        }
        minSdk = libs.versions.android.minSdk.get().toInt()

        androidResources {
            enable = true
        }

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
                api(project(":lib-ihttp-core"))
                implementation(libs.coroutines)
                implementation(libs.door.runtime)
                implementation(libs.atomicfu)
                implementation(libs.kotlinxio.core)
                implementation(libs.ktor.client.core)
                implementation(libs.napier)
                implementation(libs.kotlinx.serialization)
                compileOnly(libs.door.room.annotations)
            }
        }


        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation(kotlin("test-common"))
            }
        }

        val commonJvmMain by creating {
            dependsOn(commonMain)
            dependencies {
                implementation(project(":lib-ihttp-okhttp"))
                implementation(libs.okhttp)
            }
        }

        val jvmMain by getting {
            dependsOn(commonJvmMain)
            dependencies {
                implementation(libs.okhttp)
            }
        }

        val jvmTest by getting {
            dependsOn(commonTest)
            dependencies {
                implementation(libs.mockwebserver)
                implementation(libs.mockito.kotlin)
                implementation(libs.turbine)
                implementation(project(":lib-test-common"))
            }
        }

        val androidMain by getting {
            dependsOn(commonJvmMain)

            dependencies {
                implementation(libs.androidx.room.ktx)
                implementation(libs.androidx.room.runtime)
            }
        }

    }
}

dependencies {
    add("kspJvm", libs.door.compiler)
    add("kspAndroid", libs.door.compiler)
    add("kspAndroid", libs.androidx.room.compiler)

    coreLibraryDesugaring(libs.android.desugar.libs)
}
