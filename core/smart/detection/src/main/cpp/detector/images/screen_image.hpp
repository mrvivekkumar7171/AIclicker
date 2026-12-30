#ifndef AI_CLICKER_SCREEN_IMAGE_HPP
#define AI_CLICKER_SCREEN_IMAGE_HPP

#include "detection_image.hpp"

namespace aiclicker {

    class ScreenImage : public DetectionImage {

    private:
        static cv::Mat cropMat(const cv::Mat& mat, const cv::Rect& roi);

    public:
        void processNewData(std::unique_ptr<cv::Mat> newData, const char* metricsTag);

        [[nodiscard]] cv::Mat cropColor(const cv::Rect& roi) const;
        [[nodiscard]] cv::Mat cropGray(const cv::Rect& roi) const;
        [[nodiscard]] cv::Mat cropHsv(const cv::Rect& roi) const;
    };
}

#endif //AI_CLICKER_SCREEN_IMAGE_HPP
