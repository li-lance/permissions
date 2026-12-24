package com.seraphim.android.core.permissions

import android.os.Bundle
import com.seraphim.android.core.permissions.databinding.AndroidCorePermissionsActivityBinding

class SeraphimPermissionsActivity :
    PermissionsActivity(R.layout.android_core_permissions_activity) {
    private lateinit var binding: AndroidCorePermissionsActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = AndroidCorePermissionsActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        with(binding) {
            tvPermissionTitle.text =
                intent.getStringExtra(EXTRA_PERMISSIONS_TITLE) ?: "Permissions Required"
            tvPermissionDesc.text =
                intent.getStringExtra(EXTRA_PERMISSIONS_DESCRIPTION)
                    ?: "Please grant the required permissions to continue."
            btnRequestPermission.setOnClickListener {
                verifyPermissions()
            }
            btnDeny.setOnClickListener {
                finish()
            }
        }
    }

    override fun onPermissionsGranted() {
        setResult(RESULT_OK)
    }

    override fun onPermissionsDenied() {
    }
}
