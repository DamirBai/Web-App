package com.example.webapp

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {

    private lateinit var editTextUrl: EditText
    private lateinit var buttonSearch: Button
    private lateinit var webView: WebView
    private lateinit var toolbar: Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextUrl = findViewById(R.id.editTextUrl)
        buttonSearch = findViewById(R.id.buttonSearch)
        webView = findViewById(R.id.webView)
        toolbar = findViewById(R.id.toolbar)

        setSupportActionBar(toolbar)

        supportActionBar?.title = "Web Browser"

        webView.settings.javaScriptEnabled = true

        webView.webViewClient = WebViewClient()

        webView.webChromeClient = object : WebChromeClient() {
            override fun onReceivedTitle(
                view: WebView?,
                title: String?
            ) {
                supportActionBar?.title =
                    title ?: "Web Browser"
            }
        }

        buttonSearch.setOnClickListener {

            var url = editTextUrl.text.toString()

            if (
                !url.startsWith("http://") &&
                !url.startsWith("https://")
            ) {
                url = "https://$url"
            }

            webView.loadUrl(url)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(
            R.menu.menu_main,
            menu
        )

        return true
    }

    override fun onOptionsItemSelected(
        item: MenuItem
    ): Boolean {

        when (item.itemId) {

            R.id.colorBlue -> {
                buttonSearch.setBackgroundColor(
                    getColor(R.color.blue)
                )
            }

            R.id.colorGreen -> {
                buttonSearch.setBackgroundColor(
                    getColor(R.color.green)
                )
            }

            R.id.colorViolet -> {
                buttonSearch.setBackgroundColor(
                    getColor(R.color.violet)
                )
            }

            R.id.colorBrown -> {
                buttonSearch.setBackgroundColor(
                    getColor(R.color.brown)
                )
            }

            R.id.colorYellow -> {
                buttonSearch.setBackgroundColor(
                    getColor(R.color.yellow)
                )
            }

            R.id.colorOrange -> {
                buttonSearch.setBackgroundColor(
                    getColor(R.color.orange)
                )
            }
        }

        return true
    }
}