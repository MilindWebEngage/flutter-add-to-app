package com.milind.flutter_add_to_app

import android.app.Application
import android.content.Context
import android.util.Log
import com.webengage.sdk.android.WebEngage
import com.webengage.sdk.android.WebEngageActivityLifeCycleCallbacks
import com.webengage.sdk.android.WebEngageConfig
import com.webengage.sdk.android.actions.render.InAppNotificationData
import com.webengage.sdk.android.callbacks.InAppNotificationCallbacks


class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        val webEngageConfig = WebEngageConfig.Builder()
            .setWebEngageKey("d3a4b5a9")
            .setDebugMode(true) // only in development mode
            .build()
        registerActivityLifecycleCallbacks(
            WebEngageActivityLifeCycleCallbacks(
                this,
                webEngageConfig
            )
        )
        WebEngage.registerInAppNotificationCallback( InAppNotificationCallbackImpl());
    }

}

class InAppNotificationCallbackImpl : InAppNotificationCallbacks {
    override fun onInAppNotificationPrepared(
        p0: Context?,
        p1: InAppNotificationData?
    ): InAppNotificationData? {
        Log.d("TAG", "onInAppNotificationPrepared: ")
        return p1
    }

    override fun onInAppNotificationShown(
        p0: Context?,
        p1: InAppNotificationData?
    ) {
        Log.d("TAG", "onInAppNotificationShown: ")
    }

    override fun onInAppNotificationClicked(
        p0: Context?,
        p1: InAppNotificationData?,
        p2: String?
    ): Boolean {
        Log.d("TAG", "onInAppNotificationClicked: ")
        return true
    }

    override fun onInAppNotificationDismissed(
        p0: Context?,
        p1: InAppNotificationData?
    ) {
        Log.d("TAG", "onInAppNotificationDismissed: ")
    }

}