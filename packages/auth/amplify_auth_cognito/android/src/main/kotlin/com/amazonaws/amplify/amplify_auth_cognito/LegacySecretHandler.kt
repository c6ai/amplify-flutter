package com.amazonaws.amplify.amplify_auth_cognito

import android.content.Context
import io.flutter.plugin.common.PluginRegistry

class LegacySecretHandlerImpl(private val context: Context) : LegacySecretHandler {

    companion object {
        private const val SHARED_PREFERENCES_NAME = "com.amazonaws.amplify.amplify_auth_cognito"
        private const val DEVICE_KEY = "deviceKey"
        private const val DEVICE_GROUP_KEY = "deviceGroupKey"
        private const val DEVICE_PASSWORD = "devicePassword"
        private const val ASF_DEVICE_ID = "asfDeviceId"
    }

    private fun getSharedPreferences() = context.getSharedPreferences(
        SHARED_PREFERENCES_NAME,
        Context.MODE_PRIVATE
    )

    override fun fetchLegacyDeviceSecrets(userPoolConfig: CognitoUserPoolConfig?, callback: (Result<LegacyDeviceDetails?>) -> Unit) {
        val prefs = getSharedPreferences()
        val deviceKey = prefs.getString(DEVICE_KEY, null)
        val deviceGroupKey = prefs.getString(DEVICE_GROUP_KEY, null)
        val devicePassword = prefs.getString(DEVICE_PASSWORD, null)
        val asfDeviceId = prefs.getString(ASF_DEVICE_ID, null)

        val details = if (deviceKey != null && deviceGroupKey != null && devicePassword != null) {
            LegacyDeviceDetails(
                deviceKey, deviceGroupKey, devicePassword, asfDeviceId
            )
        } else {
            null
        }

        callback(Result.success(details))
    }

    override fun deleteLegacyDeviceSecrets(userPoolConfig: CognitoUserPoolConfig?, callback: (Result<Unit>) -> Unit) {
        val prefs = getSharedPreferences()
        prefs.edit()
            .remove(DEVICE_KEY)
            .remove(DEVICE_GROUP_KEY)
            .remove(DEVICE_PASSWORD)
            .remove(ASF_DEVICE_ID)
            .apply()
        callback(Result.success(Unit))
    }
}
