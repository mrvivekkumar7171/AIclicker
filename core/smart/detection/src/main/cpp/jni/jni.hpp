#ifndef AI_CLICKER_JNI_HPP
#define AI_CLICKER_JNI_HPP

#include <android/bitmap.h>
#include <jni.h>
#include <opencv2/imgproc/imgproc.hpp>

#include "../detector/detector.hpp"
#include "../detector/detection_result.hpp"


using namespace aiclicker;

/**
 * This function is a helper providing the boiler plate code to return the native object from Java object.
 * The "nativePtr" is reached from this code, casted to Detector's pointer and returned. This will be used in
 * all our native methods wrappers to recover the object before invoking it's methods.
 */
Detector* getDetectorFromJavaRef(JNIEnv *env, jobject self);

std::unique_ptr<cv::Mat> loadMatFromRGBA8888Bitmap(JNIEnv *env, jobject bitmap);
void releaseBitmapLock(JNIEnv *env, jobject bitmap);

jdoubleArray toJniResult(JNIEnv *env, DetectionResult* result);

void throwRuntimeException(JNIEnv *env, const char *message);

#endif //AI_CLICKER_JNI_HPP
