package com.rajputinfo.app;
import android.content.Intent; import android.os.Bundle; import android.os.Handler; import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity; import org.json.JSONObject;
public class SplashActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_splash);
        VideoView v = findViewById(R.id.videoView);
        v.setVideoURI(android.net.Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.background_video));
        v.setOnPreparedListener(mp -> { mp.setLooping(true); v.start(); });
        
        SessionManager sm = new SessionManager(this);
        String t = sm.getToken(), id = DeviceId.get(this);
        if(t == null) { new Handler().postDelayed(() -> { startActivity(new Intent(this, LoginActivity.class)); finish(); }, 2000); return; }
        new Handler().postDelayed(() -> {
            ApiClient.verify(t, id, new ApiClient.Callback() {
                @Override public void onSuccess(JSONObject j) { startActivity(new Intent(SplashActivity.this, MainActivity.class)); finish(); }
                @Override public void onError(String e) { sm.clear(); startActivity(new Intent(SplashActivity.this, LoginActivity.class)); finish(); }
            });
        }, 2000);
    }
}
