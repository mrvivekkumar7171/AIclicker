#ifndef AI_CLICKER_TEXT_MATCHING_RESULT_HPP
#define AI_CLICKER_TEXT_MATCHING_RESULT_HPP

#include <opencv2/core/types.hpp>
#include "../../detection_result.hpp"

namespace aiclicker {

    class TextMatchingResult: public DetectionResult {
    private:
        static constexpr double invalidNumber = std::numeric_limits<double>::lowest();

        bool detected;
        int centerX;
        int centerY;
        cv::Rect area;
        float recognizerConfidence;
        double recognizedNumber = invalidNumber;

    public:
        void updateResults(
                const cv::Rect& detectionArea,
                const cv::Rect& boundingBox,
                float confidence,
                double numberRecognized = invalidNumber);
        void markResultAsDetected();
        void reset();

        [[nodiscard]] bool isDetected() const override;
        [[nodiscard]] double getResultConfidence() const override;
        [[nodiscard]] cv::Rect getResultArea() const override;
        [[nodiscard]] int getResultAreaCenterX() const override;
        [[nodiscard]] int getResultAreaCenterY() const override;
        [[nodiscard]] int getResultAreaWidth() const override;
        [[nodiscard]] int getResultAreaHeight() const override;
        [[nodiscard]] double getRecognizedNumber() const;
    };
} // aiclicker

#endif //AI_CLICKER_TEXT_MATCHING_RESULT_HPP
