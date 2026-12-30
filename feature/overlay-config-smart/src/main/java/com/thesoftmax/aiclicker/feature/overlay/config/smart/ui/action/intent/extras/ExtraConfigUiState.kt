package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.extras

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getIntentExtraTypeDisplayName

import kotlin.math.absoluteValue
import kotlin.reflect.KClass

data class ExtraConfigUiState(
    val canBeSaved: Boolean,
    val key: String,
    val keyError: Boolean,
    val type: ExtraTypeDropdownItem,
    val value: ExtraValueUiState,
    val valueError: Boolean,
)

/** The input of the extra value, changing with its type. */
sealed interface ExtraValueUiState {

    /** @param selected the selected value, null if there is none. */
    data class BooleanSelection(val selected: ExtraBooleanDropdownItem?) : ExtraValueUiState

    /** @param type the type of the value, restricting the text that can be typed. */
    data class TextInput(val type: ExtraValueType, val value: String) : ExtraValueUiState
}

/**
 * The types supported for an intent extra value.
 * @param defaultValue the value of the extra when the user selects this type.
 */
enum class ExtraValueType(val kClass: KClass<out Any>, val defaultValue: Any) {
    BOOLEAN(Boolean::class, false),
    BYTE(Byte::class, 0.toByte()),
    CHAR(Char::class, 'a'),
    DOUBLE(Double::class, 0.0),
    FLOAT(Float::class, 0f),
    INT(Int::class, 0),
    SHORT(Short::class, 0.toShort()),
    STRING(String::class, ""),
}

/** @return the type of this extra value, null if it isn't supported. */
internal fun Any.toExtraValueType(): ExtraValueType? =
    ExtraValueType.entries.firstOrNull { it.kClass.isInstance(this) }

/**
 * Tells if the user can type this input for a value of this type. Incomplete numbers, such as "-", are valid as they
 * are required to type a complete one.
 */
internal fun ExtraValueType.isValidInput(input: CharSequence): Boolean = when (this) {
    ExtraValueType.BOOLEAN -> false
    ExtraValueType.BYTE -> input.isIntegerInput(Byte.MIN_VALUE.toLong()..Byte.MAX_VALUE.toLong())
    ExtraValueType.SHORT -> input.isIntegerInput(Short.MIN_VALUE.toLong()..Short.MAX_VALUE.toLong())
    ExtraValueType.INT -> input.isIntegerInput(Int.MIN_VALUE.toLong()..Int.MAX_VALUE.toLong())
    ExtraValueType.FLOAT -> input.isDecimalInput(Float.MAX_VALUE.toDouble())
    ExtraValueType.DOUBLE -> input.isDecimalInput(Double.MAX_VALUE)
    ExtraValueType.CHAR -> input.length <= 1
    ExtraValueType.STRING -> true
}

private fun CharSequence.isIntegerInput(range: LongRange): Boolean {
    if (!INTEGER_INPUT_REGEX.matches(this)) return false
    if (none(Char::isDigit)) return true
    return toString().toLongOrNull()?.let { it in range } == true
}

private fun CharSequence.isDecimalInput(max: Double): Boolean {
    if (!DECIMAL_INPUT_REGEX.matches(this)) return false
    if (none(Char::isDigit)) return true
    return toString().toDouble().absoluteValue <= max
}

private val INTEGER_INPUT_REGEX = Regex("""-?\d*""")
private val DECIMAL_INPUT_REGEX = Regex("""-?\d*\.?\d*""")

/** Item of the dropdown selecting the type of the extra value. */
data class ExtraTypeDropdownItem(
    val type: ExtraValueType,
) : DropdownItem(title = type.kClass.getIntentExtraTypeDisplayName())

internal val extraTypeDropdownItems: List<ExtraTypeDropdownItem> =
    ExtraValueType.entries.map(::ExtraTypeDropdownItem)

/** Item of the dropdown selecting the value of a boolean extra. */
data class ExtraBooleanDropdownItem(
    val value: Boolean,
) : DropdownItem(
    title =
        if (value) R.string.dropdown_extra_boolean_item_true
        else R.string.dropdown_extra_boolean_item_false,
)

internal val extraBooleanDropdownItems: List<ExtraBooleanDropdownItem> =
    listOf(true, false).map(::ExtraBooleanDropdownItem)
