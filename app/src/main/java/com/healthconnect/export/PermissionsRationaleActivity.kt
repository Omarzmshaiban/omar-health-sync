package com.healthconnect.export

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle

/** Shows why this app requests read-only Health Connect access. */
class PermissionsRationaleActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val builder = AlertDialog.Builder(this)
        builder.setTitle(R.string.health_privacy_title)
        builder.setMessage(R.string.health_privacy_message)
        builder.setPositiveButton(android.R.string.ok) { _, _ -> finish() }
        builder.setOnCancelListener { finish() }
        builder.show()
    }
}
