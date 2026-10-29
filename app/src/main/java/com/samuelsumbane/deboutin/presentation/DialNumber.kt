package com.samuelsumbane.deboutin.presentation

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import com.samuelsumbane.deboutin.ui.composables.toastAlert

fun Context.dialNumber(phoneNumber: String) {
    val cleaned = phoneNumber.filter { it.isDigit() || it == '+' }
    val intent = Intent(Intent.ACTION_DIAL, "tel:$cleaned".toUri())

    try {
        startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        toastAlert(this, "Phone app not found")
    }
}