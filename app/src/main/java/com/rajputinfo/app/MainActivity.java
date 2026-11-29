package com.rajputinfo.app;
import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.*;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    private WebView webView;
    @SuppressLint("SetJavaScriptEnabled") @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        
        VideoView v = findViewById(R.id.bgVideo);
        v.setVideoURI(android.net.Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.search_video));
        v.setOnPreparedListener(mp -> { mp.setLooping(true); v.start(); });
        
        webView = findViewById(R.id.webView);
        webView.setBackgroundColor(Color.TRANSPARENT);
        
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        
        webView.setWebViewClient(new WebViewClient() {
            @Override public void onPageFinished(WebView view, String url) {
                view.evaluateJavascript("document.body.style.backgroundColor = 'transparent';", null);
            }
        });
        webView.loadUrl("https://dipakrajput55447-glitch.github.io/Osintwab/index.html");
    }
    @Override public void onBackPressed() { if (webView.canGoBack()) webView.goBack(); else super.onBackPressed(); }
}
