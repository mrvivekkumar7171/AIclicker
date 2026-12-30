package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters

import androidx.annotation.StringRes
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

@StringRes
internal fun OCRAlphabet.getDisplayNameResId(): Int =
    when (this) {
        OCRAlphabet.ARABIC -> R.string.item_alphabet_name_arabic
        OCRAlphabet.CHINESE_SIMPLIFIED -> R.string.item_alphabet_name_chinese_simplified
        OCRAlphabet.CHINESE_TRADITIONAL -> R.string.item_alphabet_name_chinese_traditional
        OCRAlphabet.CYRILLIC -> R.string.item_alphabet_name_cyrillic
        OCRAlphabet.DEVANAGARI -> R.string.item_alphabet_name_devanagari
        OCRAlphabet.JAPANESE -> R.string.item_alphabet_name_japanese
        OCRAlphabet.KANNADA -> R.string.item_alphabet_name_kannada
        OCRAlphabet.KOREAN -> R.string.item_alphabet_name_korean
        OCRAlphabet.LATIN -> R.string.item_alphabet_name_latin
        OCRAlphabet.TAMIL -> R.string.item_alphabet_name_tamil
        OCRAlphabet.TELUGU -> R.string.item_alphabet_name_telugu
    }

@StringRes
internal fun OCRAlphabet.getDescriptionResId(): Int =
    when (this) {
        OCRAlphabet.ARABIC -> R.string.item_alphabet_name_arabic_desc
        OCRAlphabet.CHINESE_SIMPLIFIED -> R.string.item_alphabet_name_chinese_simplified_desc
        OCRAlphabet.CHINESE_TRADITIONAL -> R.string.item_alphabet_name_chinese_traditional_desc
        OCRAlphabet.CYRILLIC -> R.string.item_alphabet_name_cyrillic_desc
        OCRAlphabet.DEVANAGARI -> R.string.item_alphabet_name_devanagari_desc
        OCRAlphabet.JAPANESE -> R.string.item_alphabet_name_japanese_desc
        OCRAlphabet.KANNADA -> R.string.item_alphabet_name_kannada_desc
        OCRAlphabet.KOREAN -> R.string.item_alphabet_name_korean_desc
        OCRAlphabet.LATIN -> R.string.item_alphabet_name_latin_desc
        OCRAlphabet.TAMIL -> R.string.item_alphabet_name_tamil_desc
        OCRAlphabet.TELUGU -> R.string.item_alphabet_name_telugu_desc
    }