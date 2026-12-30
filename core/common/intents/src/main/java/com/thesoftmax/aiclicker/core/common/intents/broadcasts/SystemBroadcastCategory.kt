package com.thesoftmax.aiclicker.core.common.intents.broadcasts

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.intents.R

/**
 * Groups of [SystemBroadcast], in display order.
 *
 * @param nameRes the name of the group.
 */
enum class SystemBroadcastCategory(@param:StringRes val nameRes: Int) {
    SCREEN(R.string.system_broadcast_category_screen),
    POWER(R.string.system_broadcast_category_power),
    CONNECTIVITY(R.string.system_broadcast_category_connectivity),
    SOUND(R.string.system_broadcast_category_sound),
    TIME(R.string.system_broadcast_category_time),
    APPLICATIONS(R.string.system_broadcast_category_applications),
    STORAGE(R.string.system_broadcast_category_storage),
    DEVICE(R.string.system_broadcast_category_device),
    USERS(R.string.system_broadcast_category_users),
}
