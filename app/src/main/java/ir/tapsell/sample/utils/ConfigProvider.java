package ir.tapsell.sample.utils;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import ir.tapsell.sample.DefaultConfigs;
import ir.tapsell.sample.model.Zone;
import ir.tapsell.sample.model.ZoneType;

/**
 * App key + zone config source for the sample screens.
 * <p>
 * Reads {@code assets/tapsell.json} (same format as the TapsellPlusAndroidSample).
 * Whatever the file does not provide falls back to {@link DefaultConfigs}.
 */
public final class ConfigProvider {

    private static final String TAG = "ConfigProvider";
    private static final String CONFIG_FILE_NAME = "tapsell.json";
    private static final String[] KEY_NAMES = {"app-key", "secret-key", "tapsell_key"};

    private static String key;
    private static List<Zone> zones;

    private ConfigProvider() {
    }

    /**
     * @return the Tapsell key for {@code Tapsell.initialize(...)}.
     */
    public static String getKey(Context context) {
        load(context);
        return key;
    }

    /**
     * @return the tapsell.json zones matching {@code type}, or the matching
     * {@link DefaultConfigs} zones when there are none. Never empty.
     */
    public static List<Zone> zonesFor(Context context, ZoneType type) {
        load(context);
        List<Zone> matches = filter(zones, type);
        return matches.isEmpty() ? filter(DefaultConfigs.ZONES, type) : matches;
    }

    private static List<Zone> filter(List<Zone> zones, ZoneType type) {
        List<Zone> matches = new ArrayList<>();
        for (Zone zone : zones) {
            if (type == zone.type)
                matches.add(zone);
        }
        return matches;
    }

    private static synchronized void load(Context context) {
        if (zones != null) {
            return;
        }
        JSONObject root = readJson(context);
        key = parseKey(root);
        zones = parseZones(root);
    }

    private static String parseKey(JSONObject root) {
        for (String name : KEY_NAMES) {
            String value = root.optString(name, "").trim();
            if (!value.isEmpty()) {
                return value;
            }
        }
        return DefaultConfigs.TAPSELL_KEY;
    }

    private static List<Zone> parseZones(JSONObject root) {
        List<Zone> zones = new ArrayList<>();
        JSONArray arr = root.optJSONArray("zones");
        for (int i = 0; arr != null && i < arr.length(); i++) {
            JSONObject obj = arr.optJSONObject(i);
            if (obj == null) {
                continue;
            }
            String name = obj.optString("name", "").trim();
            String type = obj.optString("type", "").trim();
            String id = obj.optString("id", "").trim();
            ZoneType zoneType = parseType(type);
            if (!name.isEmpty() && zoneType != null && !id.isEmpty()) {
                zones.add(new Zone(name, zoneType, id));
            }
        }
        return zones;
    }

    /** @return the matching {@link ZoneType}, or null for an unknown type. */
    private static ZoneType parseType(String type) {
        try {
            return ZoneType.valueOf(type.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            Log.w(TAG, "Skipping zone with unknown type: " + type);
            return null;
        }
    }

    /**
     * @return the parsed tapsell.json, or an empty object when it is absent or invalid.
     */
    private static JSONObject readJson(Context context) {
        try (InputStream stream = context.getAssets().open(CONFIG_FILE_NAME);
             BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            return new JSONObject(sb.toString());
        } catch (Exception e) {
            Log.i(TAG, "Cannot read " + CONFIG_FILE_NAME + ", using default configs", e);
            return new JSONObject();
        }
    }
}
