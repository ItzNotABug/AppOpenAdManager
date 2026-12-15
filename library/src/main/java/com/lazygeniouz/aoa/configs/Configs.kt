package com.lazygeniouz.aoa.configs

import android.app.Activity
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAd
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest
import com.lazygeniouz.aoa.AppOpenAdManager
import com.lazygeniouz.aoa.idelay.InitialDelay

/**
 * Bundle class to pass required data to [AppOpenAdManager]
 *
 * @param adUnitId Pass your created AdUnitId
 * @param initialDelay for setting up an Initial Delay
 * @param adRequest Pass a customized AdRequest to override [adUnitId]
 * @param showOnColdStart Checked when the first Ad of each [AppOpenAdManager.loadAppOpenAd] start is
 * preloaded, to decide on a single cold-start show. Return true only while a loading screen is visible.
 * @param showOnCondition Show AppOpenAd only when a specific condition is met
 * @param showInActivities Show [AppOpenAd] only when the visible Activity is in this list
 * @param bufferSize Number of Ads the SDK keeps preloaded. `null` uses the SDK default (currently 2).
 * Must be at least 1. Use 1 if the app caps or spaces its App Open Ads, so no spare Ad is requested.
 * @param stopPreloadingAfterShow Stop preloading as soon as an Ad is shown, so the SDK does not
 * request a replacement Ad. Call [AppOpenAdManager.loadAppOpenAd] again when the next Ad is allowed.
 * Use it if the app caps or spaces its App Open Ads, so refill requests do not lower its show rate.
 *
 */
data class Configs @JvmOverloads constructor(
    val initialDelay: InitialDelay = InitialDelay(),
    val adUnitId: String = AppOpenAdManager.TEST_AD_UNIT_ID,
    val adRequest: AdRequest? = null,
    val showOnColdStart: (() -> Boolean)? = null,
    val showOnCondition: (() -> Boolean)? = null,
    val showInActivities: ArrayList<Class<out Activity>>? = null,
    val bufferSize: Int? = null,
    val stopPreloadingAfterShow: Boolean = false,
) {
    init {
        require(bufferSize == null || bufferSize >= 1) {
            "bufferSize must be at least 1, was $bufferSize."
        }
    }

    companion object {

        /**
         * Should **only be used for testing** as the
         * default parameter values are not meant for Production use.
         */
        @JvmField
        val DEFAULT = Configs()
    }
}