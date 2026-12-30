@file:Suppress("UnstableApiUsage")

plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidLocalTest)
    alias(libs.plugins.buzbuz.sourceDownload)
}

sourceDownload {
    projects {
        register("openCv") {
            projectAccount = "opencv"
            projectName = "opencv"
            projectVersion = libs.versions.openCv.get()

            unzipPath = File("src/release/opencv")
            requiredForTask = "configureCMake"
        }

        register("ncnn") {
            projectAccount = "Tencent"
            projectName = "ncnn"
            projectVersion = libs.versions.ncnn.get()

            unzipPath = File("src/release/ncnn")
            requiredForTask = "configureCMake"
        }
    }
}

android {
    namespace = "com.thesoftmax.aiclicker.core.detection"

    androidResources {
        noCompress += listOf("bin", "param")
    }

    defaultConfig {
        externalNativeBuild {
            cmake {
                arguments.addAll(
                    listOf(
                        "-DANDROID_SDK_ROOT=${project.androidComponents.sdkComponents.sdkDirectory}",
                        "-DANDROID_SUPPORT_FLEXIBLE_PAGE_SIZES=ON",
                        "-DOPENCV_ENABLE_NONFREE=OFF",
                        "-DBUILD_opencv_ittnotify=OFF",
                        "-DBUILD_ITT=OFF",
                        "-DCV_DISABLE_OPTIMIZATION=ON",
                        "-DWITH_CUDA=OFF",
                        "-DWITH_OPENCL=OFF",
                        "-DWITH_OPENCLAMDFFT=OFF",
                        "-DWITH_OPENCLAMDBLAS=OFF",
                        "-DWITH_VA_INTEL=OFF",
                        "-DENABLE_SSE=OFF",
                        "-DENABLE_SSE2=OFF",
                        "-DBUILD_TESTING=OFF",
                        "-DBUILD_PERF_TESTS=OFF",
                        "-DBUILD_TESTS=OFF",
                        "-DBUILD_EXAMPLES=OFF",
                        "-DBUILD_DOCS=OFF",
                        "-DBUILD_opencv_apps=OFF",
                        "-DWITH_1394=OFF",
                        "-DWITH_ARITH_DEC=OFF",
                        "-DWITH_ARITH_ENC=OFF",
                        "-DWITH_CUBLAS=OFF",
                        "-DWITH_CUFFT=OFF",
                        "-DWITH_FFMPEG=OFF",
                        "-DWITH_GDAL=OFF",
                        "-DWITH_GSTREAMER=OFF",
                        "-DWITH_GTK=OFF",
                        "-DWITH_HALIDE=OFF",
                        "-DWITH_JASPER=OFF",
                        "-DWITH_NVCUVID=OFF",
                        "-DWITH_OPENEXR=OFF",
                        "-DWITH_PROTOBUF=OFF",
                        "-DWITH_PTHREADS_PF=OFF",
                        "-DWITH_QUIRC=OFF",
                        "-DWITH_V4L=OFF",
                        "-DWITH_WEBP=OFF",
                        "-DBUILD_LIST=core,imgproc",
                        "-DBUILD_JAVA=OFF",
                        "-DBUILD_ANDROID_EXAMPLES=OFF",
                        "-DBUILD_ANDROID_PROJECTS=OFF",
                        "-DBUILD_SHARED_LIBS=ON",
                        "-DNCNN_SHARED_LIB=ON",
                        "-DNCNN_BUILD_TOOLS=OFF",
                        "-DNCNN_BUILD_EXAMPLES=OFF",
                        "-DNCNN_BUILD_BENCHMARK=OFF",
                        "-DNCNN_BUILD_TESTS=OFF",
                        "-DNCNN_VULKAN=OFF",
                        "-DNCNN_OPENMP=OFF",
                        "-DNCNN_RUNTIME_CPU=ON",
                        "-DNCNN_DISABLE_RTTI=OFF",
                        "-DNCNN_DISABLE_EXCEPTION=OFF",
                        "-DNCNN_BF16=OFF",
                        "-DNCNN_FP16=OFF",
                        "-DNCNN_INT8=OFF",
                    )
                )
            }
        }
    }

    buildTypes {
        debug {
            externalNativeBuild {
                cmake {
                    arguments.addAll(
                        listOf("-DCMAKE_BUILD_TYPE=Debug")
                    )
                }
            }
        }

        release {
            ndk {
                debugSymbolLevel = "NONE"
            }
            externalNativeBuild {
                cmake {
                    arguments.addAll(
                        listOf("-DCMAKE_BUILD_TYPE=Release")
                    )
                }
            }
        }
    }

    externalNativeBuild {
        cmake {
            path = File("src/CMakeLists.txt")
            version = "3.22.1"
        }
    }
}

dependencies {
    implementation(libs.androidx.annotation)
    implementation(project(":core:common:base"))

    androidTestImplementation(project(":core:smart:detection-models"))
}
