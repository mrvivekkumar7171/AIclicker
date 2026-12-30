#ifndef AI_CLICKER_CONDITION_IMAGE_HPP
#define AI_CLICKER_CONDITION_IMAGE_HPP

#include "detection_image.hpp"

namespace aiclicker {

    class ConditionImage : public DetectionImage {

    public:
        void processNewData(std::unique_ptr<cv::Mat> newData, int targetWidth, int targetHeight);
    };
}

#endif //AI_CLICKER_CONDITION_IMAGE_HPP
