package com.safetylock.pro

import android.content.Context
import android.util.Base64
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

class PinManager(context: Context) {

    private val prefs = context.getSharedPreferences(
        "safetylock_prefs",
        Context.MODE_PRIVATE
    )

    fun hasPin(): Boolean {
        return prefs.contains("pin_hash") &&
            prefs.contains("pin_salt")
    }

    fun savePin(pin: String) {
        val salt = ByteArray(16)
        SecureRandom().nextBytes(salt)

        val hash = hashPin(pin, salt)

        prefs.edit()
            .putString("pin_salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            .putString("pin_hash", Base64.encodeToString(hash, Base64.NO_WRAP))
            .apply()
    }

    fun verifyPin(pin: String): Boolean {
        val saltText = prefs.getString("pin_salt", null) ?: return false
        val hashText = prefs.getString("pin_hash", null) ?: return false

        val salt = Base64.decode(saltText, Base64.NO_WRAP)
        val savedHash = Base64.decode(hashText, Base64.NO_WRAP)
        val enteredHash = hashPin(pin, salt)

        return MessageDigest.isEqual(savedHash, enteredHash)
    }

    private fun hashPin(pin: String, salt: ByteArray): ByteArray {
        val spec = PBEKeySpec(pin.toCharArray(), salt, 120000, 256)
        return SecretKeyFactory
            .getInstance("PBKDF2WithHmacSHA256")
            .generateSecret(spec)
            .encoded
    }
}
