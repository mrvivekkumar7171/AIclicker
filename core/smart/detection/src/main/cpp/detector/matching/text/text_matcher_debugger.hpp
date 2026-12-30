#ifndef AI_CLICKER_TEXT_MATCHER_DEBUGGER_HPP
#define AI_CLICKER_TEXT_MATCHER_DEBUGGER_HPP

#include <opencv2/core.hpp>
#include "detection/text_detector_result.hpp"

// Manual switch for visual debugging. Set to 1 to enable image saving.
// Also requires adding imgcodecs to OpenCV -DBUILD_LIST in core/smart/detection/build.gradle.kts.
#define VISUAL_DEBUG 0

#if defined(NDEBUG) || !VISUAL_DEBUG // Skip debugging methods in release builds or when visual debug is disabled

inline void saveScoreMap(const cv::Mat& scoreMap) {}
inline void saveBinaryMap(const cv::Mat& binary) {}
inline void saveVisualDebug(const cv::Mat& roi, const std::vector<std::vector<cv::Point>>& contours, float scaleX, float scaleY) {}
inline void saveCrops(const std::vector<aiclicker::TextDetectorResult>& results) {}

#else

#include <opencv2/imgcodecs.hpp>
#include <opencv2/imgproc.hpp>
#include "../../../logs/log.h"

inline void saveScoreMap(const cv::Mat& scoreMap) {
    cv::Mat debugScore;
    scoreMap.convertTo(debugScore, CV_8UC1, 255.0);
    cv::imwrite("/sdcard/Download/ocr_score.png", debugScore);
}

inline void saveBinaryMap(const cv::Mat& binary) {
    cv::imwrite("/sdcard/Download/ocr_binary.png", binary);
}

inline void saveVisualDebug(
        const cv::Mat& roi,
        const std::vector<std::vector<cv::Point>>& contours,
        float scaleX,
        float scaleY)
{
    cv::Mat debugImage = roi.clone();
    for (const auto& contour : contours) {
        cv::RotatedRect rect = cv::minAreaRect(contour);
        cv::Point2f pts[4];
        rect.points(pts);
        for (int j = 0; j < 4; j++) {
            cv::Point2f p1(pts[j].x * scaleX, pts[j].y * scaleY);
            cv::Point2f p2(pts[(j + 1) % 4].x * scaleX, pts[(j + 1) % 4].y * scaleY);
            cv::line(debugImage, p1, p2, cv::Scalar(0, 255, 0), 2);
        }
    }
    cv::imwrite("/sdcard/Download/ocr_boxes.png", debugImage);
}

inline void saveCrops(const std::vector<aiclicker::TextDetectorResult>& results) {
    for (size_t i = 0; i < results.size(); i++) {
        std::string cropPath ="/sdcard/Download/crop_" +std::to_string(i) +".png";
        cv::imwrite(cropPath, results[i].crop);
    }
}
#endif // NDEBUG

#endif //AI_CLICKER_TEXT_MATCHER_DEBUGGER_HPP
