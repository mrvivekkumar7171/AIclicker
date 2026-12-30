#ifndef AI_CLICKER_COLOR_MATCHER_HPP
#define AI_CLICKER_COLOR_MATCHER_HPP

#include "color_matching_result.hpp"
#include "../../images/condition_image.hpp"
#include "../../images/screen_image.hpp"

namespace aiclicker {

    class ColorMatcher {

    private:
        ColorMatchingResult currentMatchingResult;

    public:
        void reset();
        static bool isRoiValidForMatching(const cv::Rect& screenRoi, const cv::Rect& roi);
        void matchColor(
                const ScreenImage& screenImage,
                const cv::Scalar& conditionColor,
                const cv::Rect& detectionArea,
                int threshold);

        ColorMatchingResult* getMatchingResults();

    };
}

#endif //AI_CLICKER_COLOR_MATCHER_HPP
