package com.rajputinfo.app;
import android.content.Intent; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import org.json.JSONObject;
public class LoginActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_login);
        VideoView v = findViewById(R.id.videoView);
        v.setVideoURI(android.net.Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.background_video));
        v.setOnPreparedListener(mp -> { mp.setLooping(true); v.start(); });
        
        EditText u = findViewById(R.id.usernameField), p = findViewById(R.id.passwordField);
        Button btn = findViewById(R.id.loginBtn); TextView err = findViewById(R.id.errorText);
        
        btn.setOnClickListener(x -> {
            btn.setText("LOADING..."); err.setText("");
            ApiClient.login(u.getText().toString(), p.getText().toString(), DeviceId.get(this), DeviceId.getLabel(), new ApiClient.Callback() {
                @Override public void onSuccess(JSONObject j) {
                    new SessionManager(LoginActivity.this).save(j.optString("token"));
                    startActivity(new Intent(LoginActivity.this, MainActivity.class)); finish();
                }
                @Override public void onError(String e) { btn.setText("LOGIN"); err.setText(e); }
            });
        });
    }
}
