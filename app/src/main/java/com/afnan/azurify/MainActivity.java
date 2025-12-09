package com.afnan.azurify;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.JavascriptInterface;
import android.content.SharedPreferences;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        WebView webView = findViewById(R.id.webView);
        webView.setBackgroundColor(0xFF000000);
        webView.getSettings().setJavaScriptEnabled(true);

        // Add JS interface to handle splash and first launch
        webView.addJavascriptInterface(new Object() {
            SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);

            @JavascriptInterface
            public void onSplashFinished() {
                runOnUiThread(() -> {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        // Change status and navigation bar colors
                        getWindow().setStatusBarColor(0xFF3A4A6F);
                        getWindow().setNavigationBarColor(0xFF1F2A47);
                    }
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        // Ensure light icons are removed if background is dark
                        getWindow().getDecorView().setSystemUiVisibility(0);
                    }
                });
            }

            @JavascriptInterface
            public String isFirstLaunch() {
                // Returns "true" if this is the first launch
                return prefs.getBoolean("firstLaunch", true) ? "true" : "false";
            }

            @JavascriptInterface
            public void setFirstLaunchDone() {
                // Marks the first launch as done
                prefs.edit().putBoolean("firstLaunch", false).apply();
            }

        }, "Android");

        // Load your HTML music player from assets
        webView.loadUrl("file:///android_asset/Music Player.html");
    }
} 