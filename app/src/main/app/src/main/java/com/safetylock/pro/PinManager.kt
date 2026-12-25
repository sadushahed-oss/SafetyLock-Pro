package com.safetylock.pro

import android.content.Context
import android.util.Base64
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

class PinManager(context: Context) {

    private val prefs = context.getSharedPreferences(
        "safety_lock_settings",
        Context.MODE_PRIVATE
    )

    private fun hashPin(pin: String, salt: ByteArray): ByteArray {
        val spec = PBEKeySpec(pin.toCharArray(), salt, 120000, 256)
        return SecretKeyFactory
            .getInstance("PBKDF2WithHmacSHA256")
            .generateSecret(spec)
            .encoded
    }

    fun hasPin(): Boolean {
        return prefs.contains("pin_hash")
    }

    fun setPin(pin: String): Boolean {
        if (!pin.matches(Regex("\\d{4,8}"))) return false

        val salt = ByteArray(16)
        SecureRandom().nextBytes(salt)

        val hash = hashPin(pin, salt)

        prefs.edit()
            .putString("pin_salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            .putString("pin_hash", Base64.encodeToString(hash, Base64.NO_WRAP))
            .apply()

        return true
    }

    fun verifyPin(pin: String): Boolean {
        val saltString = prefs.getString("pin_salt", null) ?: return false
        val hashString = prefs.getString("pin_hash", null) ?: return false

        val salt = Base64.decode(saltString, Base64.NO_WRAP)
        val savedHash = Base64.decode(hashString, Base64.NO_WRAP)
        val enteredHash = hashPin(pin, salt)

        return MessageDigest.isEqual(savedHash, enteredHash)
    }
}
