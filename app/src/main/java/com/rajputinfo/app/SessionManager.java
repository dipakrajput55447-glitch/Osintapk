package com.rajputinfo.app;
import android.content.Context; import android.content.SharedPreferences;
public class SessionManager {
    private final SharedPreferences sp;
    public SessionManager(Context c) { sp = c.getSharedPreferences("s", Context.MODE_PRIVATE); }
    public void save(String t) { sp.edit().putString("t", t).apply(); }
    public String getToken() { return sp.getString("t", null); }
    public void clear() { sp.edit().clear().apply(); }
}
