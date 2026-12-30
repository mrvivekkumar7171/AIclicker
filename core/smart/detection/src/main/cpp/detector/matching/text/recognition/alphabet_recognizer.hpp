#ifndef AI_CLICKER_ALPHABET_RECOGNIZER_HPP
#define AI_CLICKER_ALPHABET_RECOGNIZER_HPP

#include <memory>
#include <net.h>
#include <string>

namespace aiclicker {

    class AlphabetRecognizer {
    public:
        /** */
        bool loadModel(const std::string& modelId, const std::string &modelPath);

        [[nodiscard]] ncnn::Extractor create_extractor() const;

        [[nodiscard]] std::vector<std::string> getDictionary() const;

        [[nodiscard]] bool isRtlAlphabet() const;

    private:
        /** Unique identifier for the recognition model. */
        std::string modelIdentifier;
        /** NCNN text recognizer network. */
        std::unique_ptr<ncnn::Net> ncnnRecognizer = std::make_unique<ncnn::Net>();
        /** Character dictionary used to map model indices to characters. */
        std::vector<std::string> dictionary;

        /** Loads the NCNN model parameters and weights. */
        bool loadModelParams(const std::string &modelPath);

        /** Loads the character dictionary file. */
        bool loadDictionary(const std::string &dictionaryPath);
    };
}


#endif //AI_CLICKER_ALPHABET_RECOGNIZER_HPP
