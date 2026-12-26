// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2025-2026 InstallerX Revived contributors
package com.rosan.installer.core.env

import com.rosan.installer.BuildConfig
import com.rosan.installer.core.device.model.Level

object AppConfig {
    val LEVEL: Level = when (BuildConfig.BUILD_LEVEL) {
        1 -> Level.PREVIEW
        2 -> Level.STABLE
        else -> Level.UNSTABLE
    }

    const val OFFICIAL_PACKAGE_NAME = "com.rosan.installer.x.revived"
    const val SOURCE_REPO_OWNER = "SaeedX302"
    const val SOURCE_REPO_NAME = "Sidelo-Installer"
    const val SOURCE_REPO_URL = "https://github.com/$SOURCE_REPO_OWNER/$SOURCE_REPO_NAME"
    const val SOURCE_README_URL = "$SOURCE_REPO_URL/blob/main/docs/README.md"
    const val SOURCE_RELEASES_URL = "$SOURCE_REPO_URL/releases"
    const val SOURCE_ISSUES_URL = "$SOURCE_REPO_URL/issues"
    val isDebug: Boolean = BuildConfig.DEBUG
    const val VERSION_NAME: String = BuildConfig.VERSION_NAME
    const val VERSION_CODE: Int = BuildConfig.VERSION_CODE

    val isRespectPlatformInstallPolicyAvailable = LEVEL == Level.UNSTABLE
    val isLogEnabled = LEVEL == Level.PREVIEW || LEVEL == Level.UNSTABLE || isDebug
}
