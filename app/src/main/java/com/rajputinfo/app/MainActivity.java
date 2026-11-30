package com.rajputinfo.app;
import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.*;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    private WebView webView;
    @SuppressLint("SetJavaScriptEnabled") @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        
        webView = findViewById(R.id.webView);
        webView.setBackgroundColor(Color.parseColor("#050505")); 
        
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setCacheMode(WebSettings.LOAD_NO_CACHE); 
        
        webView.clearCache(true); 
        
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                String token = new SessionManager(MainActivity.this).getToken();
                String deviceId = DeviceId.get(MainActivity.this);
                if (token != null) {
                    String js = "localStorage.setItem('rj_token', '" + token + "'); " +
                                "localStorage.setItem('rj_device', '" + deviceId + "'); " +
                                "if(typeof injectLogin === 'function') injectLogin('" + token + "', '" + deviceId + "');";
                    view.evaluateJavascript(js, null);
                }
            }
        });
        // Added timestamp to bypass cache
        webView.loadUrl("https://dipakrajput55447-glitch.github.io/Osintwab/index.html?t=" + System.currentTimeMillis());
    }
    @Override public void onBackPressed() { if (webView.canGoBack()) webView.goBack(); else super.onBackPressed(); }
}
