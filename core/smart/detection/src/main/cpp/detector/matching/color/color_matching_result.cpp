#include <opencv2/imgproc/imgproc_c.h>
#include <opencv2/imgproc/imgproc.hpp>
#include "color_matching_result.hpp"

using namespace aiclicker;


void ColorMatchingResult::updateResults(
        const cv::Rect& detectionArea,
        double diffResult
) {
    area.x = detectionArea.x;
    area.y = detectionArea.y;
    area.width = detectionArea.width;
    area.height = detectionArea.height;
    centerX = area.x + ((int) (area.width / 2));
    centerY = area.y + ((int) (area.height / 2));
    colorDiffResult = diffResult;
}

void ColorMatchingResult::markResultAsDetected() {
    detected = true;
}

void ColorMatchingResult::reset() {
    detected = false;
    centerX = 0;
    centerY = 0;
    area.x = 0;
    area.y = 0;
    area.width = 0;
    area.height = 0;
    colorDiffResult = 0;
}

bool ColorMatchingResult::isDetected() const {
    return detected;
}

double ColorMatchingResult::getResultConfidence() const {
    return 1 - colorDiffResult;
}

cv::Rect ColorMatchingResult::getResultArea() const {
    return area;
}

int ColorMatchingResult::getResultAreaCenterX() const {
    return centerX;
}

int ColorMatchingResult::getResultAreaCenterY() const {
    return centerY;
}

int ColorMatchingResult::getResultAreaWidth() const {
    return area.width;
}

int ColorMatchingResult::getResultAreaHeight() const {
    return area.height;
}
