package com.rajputinfo.app;
import android.os.Handler; import android.os.Looper;
import org.json.JSONObject; import java.io.IOException;
import okhttp3.*;
public class ApiClient {
    public static final String BASE_URL = "https://twilight-waterfall-1fc6.lsttbchenal.workers.dev";
    private static final OkHttpClient client = new OkHttpClient();
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    private static final Handler main = new Handler(Looper.getMainLooper());
    public interface Callback { void onSuccess(JSONObject json); void onError(String message); }
    public static void login(String u, String p, String id, String label, Callback cb) {
        try {
            JSONObject b = new JSONObject(); b.put("username", u); b.put("password", p); b.put("deviceId", id); b.put("deviceLabel", label);
            Request r = new Request.Builder().url(BASE_URL + "/api/login").post(RequestBody.create(b.toString(), JSON)).build();
            client.newCall(r).enqueue(new okhttp3.Callback() {
                @Override public void onFailure(Call c, IOException e) { main.post(() -> cb.onError("Network Error")); }
                @Override public void onResponse(Call c, Response res) {
                    try (ResponseBody rb = res.body()) {
                        JSONObject j = new JSONObject(rb.string());
                        if (res.isSuccessful()) main.post(() -> cb.onSuccess(j));
                        else main.post(() -> cb.onError(j.optString("error", "Failed")));
                    } catch (Exception e) { main.post(() -> cb.onError("Parse Error")); }
                }
            });
        } catch (Exception e) { main.post(() -> cb.onError(e.getMessage())); }
    }
    public static void verify(String t, String id, Callback cb) {
        Request r = new Request.Builder().url(BASE_URL + "/api/verify?deviceId=" + id).addHeader("Authorization", "Bearer " + t).build();
        client.newCall(r).enqueue(new okhttp3.Callback() {
            @Override public void onFailure(Call c, IOException e) { main.post(() -> cb.onError("Network Error")); }
            @Override public void onResponse(Call c, Response res) {
                try (ResponseBody rb = res.body()) {
                    JSONObject j = new JSONObject(rb.string());
                    if (res.isSuccessful()) main.post(() -> cb.onSuccess(j));
                    else main.post(() -> cb.onError("Invalid Session"));
                } catch (Exception e) { main.post(() -> cb.onError("Parse Error")); }
            }
        });
    }
}
