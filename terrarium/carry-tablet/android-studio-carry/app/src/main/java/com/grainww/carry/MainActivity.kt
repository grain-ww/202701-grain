package com.grainww.carry

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * Grain Terrarium Vantage Carry Tablet -- Kotlin Emulator Shell.
 *
 * Connects strictly to the encrypted Comlink RC tunnel forwarded onto the
 * macOS host loopback (reachable inside Android Emulator at 10.0.2.2:8742).
 * Zero external trackers, zero telemetry, Oat/Hibiscus/Lavender RLCD chrome.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private val fieldnoteUrl = "http://10.0.2.2:8742/"

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#F5EFE6"))
        }

        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setBackgroundColor(Color.parseColor("#4A1942"))
            setPadding(24, 16, 24, 16)
        }

        val title = TextView(this).apply {
            text = "GRAIN CARRY  |  Comlink RC -> fieldnote Puddle (10.0.2.2:8742)"
            setTextColor(Color.parseColor("#F5EFE6"))
            textSize = 15f
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f,
            )
        }

        val reloadBtn = Button(this).apply {
            text = "Refresh"
            setBackgroundColor(Color.parseColor("#9B7EDE"))
            setTextColor(Color.parseColor("#1D1020"))
            setOnClickListener { webView.loadUrl(fieldnoteUrl) }
        }

        bar.addView(title)
        bar.addView(reloadBtn)

        webView = WebView(this).apply {
            setBackgroundColor(Color.parseColor("#F5EFE6"))
            settings.javaScriptEnabled = false
            settings.domStorageEnabled = false
            settings.allowFileAccess = false
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?,
                ): Boolean {
                    val host = request?.url?.host ?: return true
                    return host != "10.0.2.2" && host != "127.0.0.1"
                }
            }
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f,
            )
        }

        root.addView(bar)
        root.addView(webView)
        setContentView(root)
        webView.loadUrl(fieldnoteUrl)
    }
}
