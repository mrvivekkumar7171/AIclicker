package com.thesoftmax.aiclicker.core.database.serialization

import android.util.Log

import com.thesoftmax.aiclicker.core.database.entity.BroadcastSourceType
import com.thesoftmax.aiclicker.core.database.entity.IntentTargetType

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/** Adding a target doesn't change the database version, so a backup can contain one unknown to this version. */
internal object IntentTargetTypeSerializer : EnumWithFallbackSerializer<IntentTargetType>(
    serialName = "IntentTargetType",
    values = IntentTargetType.entries,
    fallback = IntentTargetType.RAW,
)

/** Adding a source doesn't change the database version, so a backup can contain one unknown to this version. */
internal object BroadcastSourceTypeSerializer : EnumWithFallbackSerializer<BroadcastSourceType>(
    serialName = "BroadcastSourceType",
    values = BroadcastSourceType.entries,
    fallback = BroadcastSourceType.RAW,
)

/** Serializes an enum by its name, reading the unknown names as [fallback] instead of failing the deserialization. */
internal sealed class EnumWithFallbackSerializer<T : Enum<T>>(
    serialName: String,
    private val values: List<T>,
    private val fallback: T,
) : KSerializer<T> {

    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor(serialName, PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: T) =
        encoder.encodeString(value.name)

    override fun deserialize(decoder: Decoder): T {
        val name = decoder.decodeString()
        return values.find { it.name == name } ?: let {
            Log.w(TAG, "Unknown ${descriptor.serialName} $name, using $fallback")
            fallback
        }
    }
}

private const val TAG = "EnumWithFallbackSerializer"
