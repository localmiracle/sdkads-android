package online.sdkads.sample

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import online.sdkads.SDKAds
import online.sdkads.SDKAdsBannerView
import online.sdkads.SDKAdsShowResult

/** For a test app with its own sdkads.json and testMode enabled. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setGravity(Gravity.CENTER)
        }
        setContentView(screen)
        val status = TextView(this).apply {
            setGravity(Gravity.CENTER)
            text = "SDK Ads " + SDKAds.VERSION
        }
        screen.addView(status)
        fun button(title: String, click: () -> Unit) {
            screen.addView(Button(this).apply {
                text = title
                setOnClickListener { click() }
            })
        }
        if ("sdkads.json" !in assets.list("").orEmpty()) {
            status.text = "Add sdkads.json to app/src/debug/assets and rebuild."
            return
        }
        // SDKAdsInitProvider reads the config before the first activity.
        screen.addView(SDKAdsBannerView(this), LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT)
        fun report(result: SDKAdsShowResult, rewardRequested: Boolean) {
            status.text = when (result) {
                SDKAdsShowResult.NoFill -> "No ad available"
                is SDKAdsShowResult.Network -> "Pass this slot to your configured network"
                is SDKAdsShowResult.Finished ->
                    if (rewardRequested && result.rewarded) "Test reward earned" else "Ad closed"
            }
        }
        button("Interstitial") { SDKAds.showInterstitial(this) { report(it, false) } }
        button("Watch for a test reward") { SDKAds.showRewarded(this) { report(it, true) } }
        button("Diagnostics") { SDKAds.openDebugPanel(this) }
    }
}
