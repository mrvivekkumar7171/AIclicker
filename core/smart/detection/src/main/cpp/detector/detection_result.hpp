#ifndef AI_CLICKER_DETECTION_RESULT_HPP
#define AI_CLICKER_DETECTION_RESULT_HPP

#include <opencv2/core/types.hpp>

namespace aiclicker {
     class DetectionResult {

     public:
         [[nodiscard]] virtual bool isDetected() const = 0;
         [[nodiscard]] virtual double getResultConfidence() const = 0;
         [[nodiscard]] virtual cv::Rect getResultArea() const = 0;
         [[nodiscard]] virtual int getResultAreaCenterX() const = 0;
         [[nodiscard]] virtual int getResultAreaCenterY() const = 0;
         [[nodiscard]] virtual int getResultAreaWidth() const = 0;
         [[nodiscard]] virtual int getResultAreaHeight() const = 0;
     };
}
#endif //AI_CLICKER_DETECTION_RESULT_HPP
