#ifndef AI_CLICKER_COLOR_MATCHING_RESULT_HPP
#define AI_CLICKER_COLOR_MATCHING_RESULT_HPP

#include <opencv2/core/types.hpp>
#include "../../detection_result.hpp"

namespace aiclicker {

    class ColorMatchingResult: public DetectionResult {
    private:
        bool detected;
        int centerX;
        int centerY;
        cv::Rect area;
        double colorDiffResult;

    public:
        void updateResults(const cv::Rect& detectionArea, double diffResult);
        void markResultAsDetected();
        void reset();

        [[nodiscard]] bool isDetected() const override;
        [[nodiscard]] double getResultConfidence() const override;
        [[nodiscard]] cv::Rect getResultArea() const override;
        [[nodiscard]] int getResultAreaCenterX() const override;
        [[nodiscard]] int getResultAreaCenterY() const override;
        [[nodiscard]] int getResultAreaWidth() const override;
        [[nodiscard]] int getResultAreaHeight() const override;
    };
} // aiclicker

#endif //AI_CLICKER_COLOR_MATCHING_RESULT_HPP
