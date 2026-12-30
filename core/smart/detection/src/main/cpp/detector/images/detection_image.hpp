#ifndef AI_CLICKER_DETECTION_IMAGE_HPP
#define AI_CLICKER_DETECTION_IMAGE_HPP

#include <opencv2/core/types.hpp>

namespace aiclicker {

    class DetectionImage {

    protected:
        cv::Mat colorMat;
        mutable cv::Mat grayMat;
        mutable bool grayValid = false;
        mutable cv::Mat hsvMat;
        mutable bool hsvValid = false;

    public:
        virtual ~DetectionImage() = default;

        [[nodiscard]] const cv::Mat& getColorMat() const;
        [[nodiscard]] const cv::Mat& getGrayMat() const;
        [[nodiscard]] const cv::Mat& getHsvMat() const;
        [[nodiscard]] cv::Scalar getHsvMean() const;
        [[nodiscard]] cv::Rect getRoi() const;
        [[nodiscard]] bool empty() const;
    };
}

#endif //AI_CLICKER_DETECTION_IMAGE_HPP
