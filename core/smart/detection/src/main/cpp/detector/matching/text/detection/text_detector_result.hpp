#ifndef AI_CLICKER_TEXT_DETECTOR_RESULT_HPP
#define AI_CLICKER_TEXT_DETECTOR_RESULT_HPP

#include <opencv2/core.hpp>

namespace aiclicker {

    /**
     * Output result for the TextDetector class.
     * Note: crop Mat references the original cropped rgb Mat to avoid cloning overhead
     */
    struct TextDetectorResult {
        TextDetectorResult() = default;
        TextDetectorResult(const cv::Rect& box, cv::Mat boxCrop) : boundingBox(box), crop(std::move(boxCrop)) {}

        /** Box around detected text. */
        cv::Rect boundingBox;
        /** RGB view of the text within the screenCrop. */
        cv::Mat crop;
    };

}

#endif //AI_CLICKER_TEXT_DETECTOR_RESULT_HPP
