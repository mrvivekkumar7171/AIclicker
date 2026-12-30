#ifndef AI_CLICKER_TEMPLATE_MATCHING_RESULT_HPP
#define AI_CLICKER_TEMPLATE_MATCHING_RESULT_HPP

#include <opencv2/core/types.hpp>
#include "../../detection_result.hpp"

namespace aiclicker {

    class TemplateMatchingResult: public DetectionResult {
    private:
        bool detected;
        double minVal;
        double maxVal;
        cv::Point minLoc;
        cv::Point maxLoc;
        int centerX;
        int centerY;
        cv::Rect area;

    public:
        void updateResults(
                const cv::Rect& detectionArea,
                const cv::Mat& condition,
                cv::Mat& matchingResults);
        void markResultAsDetected();
        void reset();

        [[nodiscard]] bool isDetected() const override;
        [[nodiscard]] double getResultConfidence() const override;
        [[nodiscard]] cv::Rect getResultArea() const override;
        [[nodiscard]] int getResultAreaCenterX() const override;
        [[nodiscard]] int getResultAreaCenterY() const override;
        [[nodiscard]] int getResultAreaWidth() const override;
        [[nodiscard]] int getResultAreaHeight() const override;

        void invalidateCurrentResult(const cv::Mat& condition, cv::Mat& results) const;
    };
} // aiclicker

#endif //AI_CLICKER_TEMPLATE_MATCHING_RESULT_HPP
