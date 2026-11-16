package li.mofanx.sctrl.shizuku

import android.Manifest
import android.content.pm.IPackageManager
import android.content.pm.PackageInfo
import li.mofanx.sctrl.META
import li.mofanx.sctrl.app
import li.mofanx.sctrl.permission.Manifest_permission_GET_APP_OPS_STATS
import li.mofanx.sctrl.permission.canQueryPkgState
import li.mofanx.sctrl.util.AndroidTarget


class SafePackageManager(private val value: IPackageManager) {
    companion object {

        fun newBinder() = getShizukuService("package")?.let {
            SafePackageManager(IPackageManager.Stub.asInterface(it))
        }

        private var canUseGetInstalledApps = true
    }

    val isSafeMode get() = safeInvokeShizuku { value.isSafeMode }

    fun getInstalledPackages(
        flags: Int,
        userId: Int = currentUserId,
    ): List<PackageInfo> = safeInvokeShizuku {
        if (AndroidTarget.CINNAMON_BUN) {
            value.getInstalledPackagesV17(flags.toLong(), userId).list
        } else if (AndroidTarget.TIRAMISU) {
            value.getInstalledPackages(flags.toLong(), userId).list
        } else {
            value.getInstalledPackages(flags, userId).list
        }
    } ?: emptyList()

    @Suppress("unused")
    fun getPackageInfo(
        packageName: String,
        flags: Int,
        userId: Int,
    ): PackageInfo? = safeInvokeShizuku {
        if (AndroidTarget.TIRAMISU) {
            value.getPackageInfo(packageName, flags.toLong(), userId)
        } else {
            value.getPackageInfo(packageName, flags, userId)
        }
    }

    fun getApplicationEnabledSetting(
        packageName: String,
        userId: Int,
    ): Int = safeInvokeShizuku {
        value.getApplicationEnabledSetting(packageName, userId)
    } ?: 0

    private fun grantRuntimePermission(
        packageName: String,
        permissionName: String,
        userId: Int = currentUserId,
    ) = safeInvokeShizuku {
        value.grantRuntimePermission(
            packageName,
            permissionName,
            userId
        )
    }

    private fun grantSelfPermission(name: String, skipCheck: Boolean = false) {
        if (!skipCheck) {
            if (app.checkGrantedPermission(name)) return
        }
        grantRuntimePermission(
            packageName = META.appId,
            permissionName = name,
        )
    }

    fun allowAllSelfPermission() {
        if (canUseGetInstalledApps && !canQueryPkgState.value) {
            try {
                grantSelfPermission("com.android.permission.GET_INSTALLED_APPS", skipCheck = true)
            } catch (_: Exception) {
                canUseGetInstalledApps = false
            }
        }
        listOfNotNull(
            Manifest_permission_GET_APP_OPS_STATS,
            Manifest.permission.WRITE_SECURE_SETTINGS,
            if (AndroidTarget.TIRAMISU) Manifest.permission.POST_NOTIFICATIONS else null,
        ).forEach { name ->
            try {
                grantSelfPermission(name)
            } catch (_: Exception) {
            }
        }
    }
}
