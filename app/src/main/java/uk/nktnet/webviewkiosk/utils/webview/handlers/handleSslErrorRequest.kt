package uk.nktnet.webviewkiosk.utils.webview.handlers

import android.annotation.SuppressLint
import android.content.Context
import android.net.http.SslError
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.webkit.SslErrorHandler
import androidx.appcompat.app.AlertDialog
import android.view.ViewGroup.LayoutParams
import android.webkit.WebView

@SuppressLint("SetTextI18n")
fun handleSslErrorRequest(
    context: Context,
    webView: WebView?,
    handler: SslErrorHandler?,
    error: SslError?,
) {
    // ⚠️ Opasno: automatski nastavlja unatoč SSL grešci
    handler?.proceed()
}