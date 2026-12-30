#ifndef AI_CLICKER_TEXT_RECOGNIZER_RESULT_HPP
#define AI_CLICKER_TEXT_RECOGNIZER_RESULT_HPP

#include <opencv2/core.hpp>

namespace aiclicker {

    /**
     * Output result for the TextDetector class.
     * Note: crop Mat references the original cropped rgb Mat to avoid cloning overhead
     */
    struct TextRecognizerResult {
        TextRecognizerResult() = default;
        TextRecognizerResult(cv::Rect box, std::string txt, float conf)
            : boundingBox(box), text(std::move(txt)), confidence(conf) {}

        /** Box around the text. */
        cv::Rect boundingBox;
        /** Recognized text. Can contains errors, as recognition is not 100% accurate. */
        std::string text;
        /** Confidence of the result. */
        float confidence = 0;
    };

}

#endif //AI_CLICKER_TEXT_RECOGNIZER_RESULT_HPP
