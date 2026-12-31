package com.gomz.carlauncher

import com.google.android.apps.auto.sdk.CarActivity
import com.google.android.apps.auto.sdk.CarActivityService

class GomzCarService : CarActivityService() {
    override fun getCarActivity(): Class<out CarActivity> = GomzCarActivity::class.java
}
