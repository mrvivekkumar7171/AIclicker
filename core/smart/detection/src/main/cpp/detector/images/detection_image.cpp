#include <opencv2/imgproc/imgproc.hpp>
#include "detection_image.hpp"

using namespace aiclicker;


const cv::Mat& DetectionImage::getColorMat() const {
    return colorMat;
}

const cv::Mat& DetectionImage::getGrayMat() const {
    if (!grayValid && !colorMat.empty()) {
        cv::cvtColor(colorMat, grayMat, cv::COLOR_RGBA2GRAY);
        grayValid = true;
    }
    return grayMat;
}

const cv::Mat& DetectionImage::getHsvMat() const {
    if (!hsvValid && !colorMat.empty()) {
        cv::Mat rgbMat;
        cv::cvtColor(colorMat, rgbMat, cv::COLOR_RGBA2RGB);
        cv::cvtColor(rgbMat, hsvMat, cv::COLOR_RGB2HSV);
        hsvValid = true;
    }
    return hsvMat;
}

cv::Scalar DetectionImage::getHsvMean() const {
    const cv::Mat& hsv = getHsvMat();
    if (hsv.empty()) return {};
    return cv::mean(hsv);
}

cv::Rect DetectionImage::getRoi() const {
    return {0, 0, colorMat.cols, colorMat.rows};
}

bool DetectionImage::empty() const {
    return colorMat.empty();
}
