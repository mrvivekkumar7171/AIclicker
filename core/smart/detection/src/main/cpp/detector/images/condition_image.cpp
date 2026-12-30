#include <opencv2/imgproc/imgproc.hpp>
#include "condition_image.hpp"

using namespace aiclicker;

void ConditionImage::processNewData(std::unique_ptr<cv::Mat> newData, int targetWidth, int targetHeight) {
    if (!newData || newData->empty()) return;

    if (newData->cols == targetWidth && newData->rows == targetHeight) {
        this->colorMat = std::move(*newData);
    } else {
        cv::resize(
                *newData,
                this->colorMat,
                cv::Size(targetWidth, targetHeight),
                0, 0,
                cv::INTER_AREA);
    }

    grayValid = false;
    hsvValid = false;
}
