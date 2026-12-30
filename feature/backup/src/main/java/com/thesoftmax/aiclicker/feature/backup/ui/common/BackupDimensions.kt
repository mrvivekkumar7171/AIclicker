package com.thesoftmax.aiclicker.feature.backup.ui.common

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** The backup screens are single column: on large screens, their content is centered with this maximum width. */
internal val BackupContentMaxWidth = 600.dp

internal val BackupButtonHeight = 48.dp

internal val BackupCardPadding = 20.dp

/** Shape of a row in a list of scenarios: the list has round outer corners, its rows are separated by small gaps. */
internal fun backupListRowShape(isFirst: Boolean, isLast: Boolean): Shape =
    RoundedCornerShape(
        topStart = if (isFirst) OuterCornerRadius else InnerCornerRadius,
        topEnd = if (isFirst) OuterCornerRadius else InnerCornerRadius,
        bottomStart = if (isLast) OuterCornerRadius else InnerCornerRadius,
        bottomEnd = if (isLast) OuterCornerRadius else InnerCornerRadius,
    )

/** Vertical space between the rows of a list of scenarios. */
internal val BackupListRowSpacing = 2.dp

private val OuterCornerRadius = 20.dp
private val InnerCornerRadius = 4.dp
