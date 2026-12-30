#include "jni.hpp"
#include "../detector/detection_result.hpp"
#include "../detector/matching/text/text_matching_result.hpp"
#include <limits>

jdoubleArray toJniResult(JNIEnv *env, DetectionResult* result) {
    if (result == nullptr) return nullptr;

    jdouble detectedNumber = std::numeric_limits<double>::lowest();
    auto* textResult = dynamic_cast<TextMatchingResult*>(result);
    if (textResult != nullptr) {
        detectedNumber = textResult->getRecognizedNumber();
    }

    jdoubleArray out = env->NewDoubleArray(7);
    jdouble buffer[7] = {
            result->isDetected() ? 1.0 : 0.0,
            (double) result->getResultAreaCenterX(),
            (double) result->getResultAreaCenterY(),
            (double) result->getResultAreaWidth(),
            (double) result->getResultAreaHeight(),
            result->getResultConfidence(),
            detectedNumber
    };

    env->SetDoubleArrayRegion(out, 0, 7, buffer);
    return out;
}
