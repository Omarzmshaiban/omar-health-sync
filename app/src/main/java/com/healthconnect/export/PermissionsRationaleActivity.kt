package com.healthconnect.export

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle

/** Shows why this app requests read-only Health Connect access. */
class PermissionsRationaleActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AlertDialog.Builder(this)
            .setTitle(R.string.health_privacy_title)
            .setMessage(R.string.health_privacy_message)
            .setPositiveButton(android.R.string.ok) { _, _ -> finish() }
            .setOnCancelListener { finish() }
            .show()
    }
}
