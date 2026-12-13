package com.jdreverse.client;

import android.content.Context;
import android.content.res.AssetManager;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 从 assets/data/*.json 读取还原数据。 */
public class DataRepository {

    private final Context context;
    private Stats stats;
    private final List<Entry> entries = new ArrayList<>();

    public DataRepository(Context context) {
        this.context = context;
    }

    public void load() throws IOException, JSONException {
        AssetManager assets = context.getAssets();

        JSONObject statsJson = new JSONObject(readAsset(assets, "data/stats.json"));
        stats = new Stats(
                statsJson.optInt("obf_packages"),
                statsJson.optInt("obf_classes"),
                statsJson.optInt("restored_packages"),
                statsJson.optDouble("restored_ratio"),
                statsJson.optInt("readable_java"),
                statsJson.optInt("index_rows"));

        // 语义映射：混淆包 → 语义包 + 说明
        Map<String, Entry> mapping = new HashMap<>();
        JSONArray mapArray = new JSONArray(readAsset(assets, "data/mapping.json"));
        for (int i = 0; i < mapArray.length(); i++) {
            JSONObject o = mapArray.getJSONObject(i);
            mapping.put(o.optString("obf"), new Entry(
                    o.optString("obf"),
                    o.optInt("class_count"),
                    o.optString("semantic", ""),
                    o.optInt("restored_java"),
                    true,
                    o.optString("desc", "")));
        }

        JSONArray pkgArray = new JSONArray(readAsset(assets, "data/packages.json"));
        for (int i = 0; i < pkgArray.length(); i++) {
            JSONObject o = pkgArray.getJSONObject(i);
            String obf = o.optString("obf_package");
            Entry known = mapping.get(obf);
            String semantic = known != null ? known.semantic : o.optString("semantic_package", "");
            String desc = known != null ? known.desc : "";
            entries.add(new Entry(
                    obf,
                    o.optInt("class_count"),
                    semantic,
                    o.optInt("restored_java"),
                    "restored".equals(o.optString("status")),
                    desc));
        }
    }

    private String readAsset(AssetManager assets, String name) throws IOException {
        try (InputStream in = assets.open(name);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
            return out.toString(StandardCharsets.UTF_8.name());
        }
    }

    public Stats stats() {
        return stats;
    }

    public List<Entry> entries() {
        return entries;
    }

    public static class Stats {
        public final int obfPackages;
        public final int obfClasses;
        public final int restoredPackages;
        public final double restoredRatio;
        public final int readableJava;
        public final int indexRows;

        public Stats(int obfPackages, int obfClasses, int restoredPackages,
                     double restoredRatio, int readableJava, int indexRows) {
            this.obfPackages = obfPackages;
            this.obfClasses = obfClasses;
            this.restoredPackages = restoredPackages;
            this.restoredRatio = restoredRatio;
            this.readableJava = readableJava;
            this.indexRows = indexRows;
        }
    }
}
