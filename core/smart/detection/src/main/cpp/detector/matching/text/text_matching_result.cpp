#include <opencv2/imgproc/imgproc_c.h>
#include <opencv2/imgproc/imgproc.hpp>
#include "text_matching_result.hpp"

using namespace aiclicker;


void TextMatchingResult::updateResults(
        const cv::Rect& detectionArea,
        const cv::Rect& boundingBox,
        float confidence,
        double numberRecognized
) {
    area.x = detectionArea.x + boundingBox.x;
    area.y = detectionArea.y + boundingBox.y;
    area.width = boundingBox.width;
    area.height = boundingBox.height;
    centerX = area.x + ((int) (area.width / 2));
    centerY = area.y + ((int) (area.height / 2));
    recognizerConfidence = confidence;
    recognizedNumber = numberRecognized;
}

void TextMatchingResult::markResultAsDetected() {
    detected = true;
}

void TextMatchingResult::reset() {
    detected = false;
    centerX = 0;
    centerY = 0;
    area.x = 0;
    area.y = 0;
    area.width = 0;
    area.height = 0;
    recognizerConfidence = 0.0;
    recognizedNumber = invalidNumber;
}

bool TextMatchingResult::isDetected() const {
    return detected;
}

double TextMatchingResult::getResultConfidence() const {
    return recognizerConfidence;
}

cv::Rect TextMatchingResult::getResultArea() const {
    return area;
}

int TextMatchingResult::getResultAreaCenterX() const {
    return centerX;
}

int TextMatchingResult::getResultAreaCenterY() const {
    return centerY;
}

int TextMatchingResult::getResultAreaWidth() const {
    return area.width;
}

int TextMatchingResult::getResultAreaHeight() const {
    return area.height;
}

double TextMatchingResult::getRecognizedNumber() const {
    return recognizedNumber;
}

