package com.mlab.social.data.local

import com.mlab.social.domain.model.UserInfo
import com.mlab.social.utils.fromJson
import com.mlab.social.utils.toJson
import com.russhwolf.settings.Settings

class LocalSettings {
    val settings = Settings()

    private var _token: String? = null
    private var _userInfo: UserInfo? = null

    val isUserLoggedIn
        get() = token != null

    var token
        get() = _token ?: settings.getStringOrNull("token").also { _token = it }
        set(value) = settings.putOrRemove("token", value).also { _token = value }

    var userInfo
        get() = _userInfo ?: (settings.getStringOrNull("userInfo").fromJson<UserInfo>() ?: UserInfo()).also { _userInfo = it }
        set(value) = settings.putOrRemove("userInfo", value).also { _userInfo = value }

    var userId
        get() = settings.getLong("userId", 0)
        set(value) = settings.putLong("userId", value)

    var userName
        get() = settings.getString("userName", "")
        set(value) = settings.putString("userName", value)

    var userEmail
        get() = settings.getString("userEmail", "")
        set(value) = settings.putString("userEmail", value)

    fun clear() {
        settings.clear()
    }

    inline fun <reified T> Settings.putOrRemove(key: String, value: T?) {
        if (value == null) {
            remove(key)
            return
        }
        when(value::class) {
            Int::class -> putInt(key, value as Int)
            Long::class -> putLong(key, value as Long)
            String::class -> putString(key, value as String)
            Float::class -> putFloat(key, value as Float)
            Double::class -> putDouble(key, value as Double)
            Boolean::class -> putBoolean(key, value as Boolean)
            else -> putString(key, value.toJson())
        }
    }

}