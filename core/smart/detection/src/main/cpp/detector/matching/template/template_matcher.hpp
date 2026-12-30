#ifndef AI_CLICKER_TEMPLATE_MATCHER_HPP
#define AI_CLICKER_TEMPLATE_MATCHER_HPP

#include <opencv2/core/types.hpp>

#include "../../images/condition_image.hpp"
#include "../../images/screen_image.hpp"
#include "template_matching_result.hpp"

namespace aiclicker {

    class TemplateMatcher {

    private:
        TemplateMatchingResult currentMatchingResult;

        void parseMatchingResult(
                const ScreenImage& screenImage,
                const ConditionImage& condition,
                const cv::Rect& detectionArea,
                int threshold,
                cv::Mat& matchingResult);

        static bool isConfidenceValid(double confidence, int threshold);
        static double getColorDiff(const cv::Mat& hsvImage, const cv::Scalar& conditionHsvMean);

    public:
        void reset();
        static bool isRoiValidForMatching(
                const cv::Rect& screenRoi,
                const cv::Rect& conditionRoi,
                const cv::Rect& roi);
        void matchTemplate(
                const ScreenImage& screenImage,
                const ConditionImage& condition,
                const cv::Rect& detectionArea,
                int threshold);

        TemplateMatchingResult* getMatchingResults();

    };
}

#endif //AI_CLICKER_TEMPLATE_MATCHER_HPP
