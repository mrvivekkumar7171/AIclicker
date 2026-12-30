#ifndef AI_CLICKER_DETECTOR_HPP
#define AI_CLICKER_DETECTOR_HPP

#include <opencv2/imgproc/imgproc.hpp>
#include <map>

#include "matching/color/color_matcher.hpp"
#include "matching/color/color_matching_result.hpp"
#include "matching/template/template_matcher.hpp"
#include "matching/template/template_matching_result.hpp"
#include "matching/text/text_matcher.hpp"
#include "matching/text/text_matching_result.hpp"
#include "images/condition_image.hpp"
#include "images/screen_image.hpp"

namespace aiclicker {

    class Detector {

    private:
        std::unique_ptr<ScreenImage> screenImage = std::make_unique<ScreenImage>();
        std::unique_ptr<ConditionImage> conditionImage = std::make_unique<ConditionImage>();

        std::unique_ptr<ColorMatcher> colorMatcher = std::make_unique<ColorMatcher>();
        std::unique_ptr<TemplateMatcher> templateMatcher = std::make_unique<TemplateMatcher>();
        std::unique_ptr<TextMatcher> textMatcher = std::make_unique<TextMatcher>();

    public:

        Detector() = default;

        bool loadModels(const std::string& detectionModelPath, const std::map<std::string, std::string>& recognitionModels);
        void setScreenImage(std::unique_ptr<cv::Mat> screenColorMat, const char* metricsTag);

        TemplateMatchingResult* detectImage(
                std::unique_ptr<cv::Mat> conditionMat,
                int targetConditionWidth,
                int targetConditionHeight,
                const cv::Rect& roi,
                int threshold);

        ColorMatchingResult* detectColor(
                int colorCondition,
                const cv::Rect& roi,
                int threshold);

        TextMatchingResult* detectText(
                const char* textCondition,
                const char* recognitionModelId,
                const cv::Rect &roi,
                int threshold);

        TextMatchingResult* detectNumber(const cv::Rect& roi, int threshold, NumberFormat numberFormat);
    };
}

#endif //AI_CLICKER_DETECTOR_HPP