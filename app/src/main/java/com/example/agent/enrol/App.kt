package com.example.agent.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("payout-customer-enrol", "engine ready=$ok ($message)") }
    }
}
