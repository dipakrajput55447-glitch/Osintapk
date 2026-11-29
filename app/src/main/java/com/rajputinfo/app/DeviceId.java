package com.rajputinfo.app;
import android.content.Context; import android.provider.Settings; import java.security.MessageDigest;
public class DeviceId {
    public static String get(Context c) {
        String id = Settings.Secure.getString(c.getContentResolver(), Settings.Secure.ANDROID_ID);
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest((id + android.os.Build.MODEL).getBytes());
            StringBuilder sb = new StringBuilder(); for (byte b : h) sb.append(String.format("%02x", b)); return sb.toString();
        } catch (Exception e) { return id; }
    }
    public static String getLabel() { return android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL; }
}
