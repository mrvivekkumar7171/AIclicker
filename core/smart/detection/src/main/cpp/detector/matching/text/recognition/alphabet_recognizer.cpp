#include "alphabet_recognizer.hpp"
#include "../../../../logs/log.h"

#include <fstream>

using namespace aiclicker;

bool AlphabetRecognizer::loadModel(const std::string& modelId, const std::string& modelPath) {
    ncnnRecognizer->opt.num_threads = 1;
    ncnnRecognizer->opt.use_packing_layout = true;
    ncnnRecognizer->opt.lightmode = true;
    modelIdentifier = modelId;

    if (!loadModelParams(modelPath) || !loadDictionary(modelPath + "/dict.txt")) {
        LOGE("AlphabetRecognizer", "Initialization failed for %s", modelPath.c_str());
        return false;
    }

    LOGI("TextRecognizer", "Alphabet recognition model loaded %s", modelPath.c_str());
    return true;
}

bool AlphabetRecognizer::loadModelParams(const std::string& modelPath) {
    std::string paramPath = modelPath + "/rec.ncnn.param";
    std::string binPath = modelPath + "/rec.ncnn.bin";

    int paramResult = ncnnRecognizer->load_param(paramPath.c_str());
    int binResult = ncnnRecognizer->load_model(binPath.c_str());

    if (paramResult != 0 || binResult != 0) {
        LOGE("AlphabetRecognizer", "Failed to load recognition model from %s", modelPath.c_str());
        return false;
    }

    return true;
}

bool AlphabetRecognizer::loadDictionary(const std::string& dictionaryPath) {
    std::ifstream file(dictionaryPath);
    if (!file.is_open()) {
        LOGE("AlphabetRecognizer", "Failed to open dictionary at %s", dictionaryPath.c_str());
        return false;
    }

    dictionary.clear();
    dictionary.emplace_back(""); // index 0 = blank token for CTC

    std::string line;
    while (std::getline(file, line)) {
        if (!line.empty() && line.back() == '\r') line.pop_back();
        dictionary.push_back(line);
    }

    return true;
}

ncnn::Extractor AlphabetRecognizer::create_extractor() const {
    return ncnnRecognizer->create_extractor();
}

std::vector<std::string> AlphabetRecognizer::getDictionary() const {
    return dictionary;
}

bool AlphabetRecognizer::isRtlAlphabet() const {
    if (modelIdentifier == "ARABIC") return true;
    return false;
}
