package si.mojglas.navigationshowcaseapp.storage;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import si.mojglas.navigationshowcaseapp.model.TechItem;

public class TechItemStorage {

    private static final String PREFS_NAME = "TechItemStorage";
    private static final String KEY_ITEMS = "custom_items";

    // Pridobimo SharedPreferences
    private static SharedPreferences getPreferences(Context context) {

        return context.getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
        );
    }

    // Shranimo seznam elementov
    public static void saveItems(Context context, List<TechItem> items) {

        JSONArray jsonArray = new JSONArray();

        try {

            for (TechItem item : items) {

                JSONObject object = new JSONObject();

                object.put("title", item.getTitle());
                object.put("subtitle", item.getSubtitle());
                object.put("description", item.getDescription());
                object.put("category", item.getCategory());
                object.put("extraInfo", item.getExtraInfo());
                object.put("icon", item.getIcon());

                jsonArray.put(object);
            }

            getPreferences(context)
                    .edit()
                    .putString(KEY_ITEMS, jsonArray.toString())
                    .apply();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    // Preberemo vse shranjene elemente
    public static List<TechItem> getItems(Context context) {

        List<TechItem> items = new ArrayList<>();

        String json = getPreferences(context)
                .getString(KEY_ITEMS, "[]");

        try {

            JSONArray jsonArray = new JSONArray(json);

            for (int i = 0; i < jsonArray.length(); i++) {

                JSONObject object = jsonArray.getJSONObject(i);

                TechItem item = new TechItem(
                        object.optString("title"),
                        object.optString("subtitle"),
                        object.optString("description"),
                        object.optString("category"),
                        object.optString("extraInfo"),
                        object.optInt("icon", android.R.drawable.ic_menu_info_details)
                );

                items.add(item);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        return items;
    }

    // Dodamo nov element
    public static void addItem(Context context, TechItem item) {

        List<TechItem> items = getItems(context);

        items.add(item);

        saveItems(context, items);
    }

    // Uredimo obstoječi element
    public static boolean updateItem(
            Context context,
            String originalTitle,
            TechItem updatedItem) {

        List<TechItem> items = getItems(context);

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getTitle().equals(originalTitle)) {

                items.set(i, updatedItem);

                saveItems(context, items);

                return true;
            }
        }

        return false;
    }

    // Izbrišemo element
    public static boolean deleteItem(Context context, String title) {

        List<TechItem> items = getItems(context);

        boolean removed = false;

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getTitle().equals(title)) {

                items.remove(i);

                removed = true;

                break;
            }
        }

        if (removed) {
            saveItems(context, items);
        }

        return removed;
    }

    // Izbrišemo vse uporabniško dodane elemente
    public static void deleteAllItems(Context context) {

        getPreferences(context)
                .edit()
                .remove(KEY_ITEMS)
                .apply();
    }
}
