#ifndef KLICK_R_CONDITION_IMAGE_HPP
#define KLICK_R_CONDITION_IMAGE_HPP

#include "detection_image.hpp"

namespace aiclicker {

    class ConditionImage : public DetectionImage {

    public:
        void processNewData(std::unique_ptr<cv::Mat> newData, int targetWidth, int targetHeight);
    };
}

#endif //KLICK_R_CONDITION_IMAGE_HPP
