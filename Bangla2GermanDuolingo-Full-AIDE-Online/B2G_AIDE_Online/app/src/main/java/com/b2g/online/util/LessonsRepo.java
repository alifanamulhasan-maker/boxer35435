package com.b2g.online.util;

import android.content.Context;
import android.util.Log;

import com.b2g.online.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class LessonsRepo {
    private static LessonsRepo instance;
    private final Context ctx;
    private JSONObject data;

    private LessonsRepo(Context ctx) { this.ctx = ctx.getApplicationContext(); }

    public static synchronized LessonsRepo getInstance(Context ctx) {
        if (instance == null) instance = new LessonsRepo(ctx);
        return instance;
    }

    public void ensureDataLoaded() throws Exception {
        if (data != null) return;
        try {
            String base = ctx.getString(R.string.base_lessons_url);
            if (base != null && base.startsWith("http")) {
                String json = httpGet(base);
                data = new JSONObject(json);
                return;
            }
        } catch (Exception e) {
            Log.w("LessonsRepo", "Online fetch failed, using offline lessons: " + e);
        }
        data = new JSONObject(readAsset("lessons.json"));
    }

    public JSONArray getLessonsFor(String level) throws Exception {
        ensureDataLoaded();
        if ("GOETHE_B1".equals(level)) level = "Goethe_B1";
        return data.optJSONArray(level);
    }

    private String httpGet(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(8000);
        conn.setReadTimeout(8000);
        conn.setRequestProperty("Accept", "application/json");
        InputStream in = conn.getInputStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(in));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line);
        br.close();
        return sb.toString();
    }

    private String readAsset(String name) throws Exception {
        InputStream in = ctx.getAssets().open(name);
        BufferedReader br = new BufferedReader(new InputStreamReader(in));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line).append('\n');
        br.close();
        return sb.toString();
    }
}