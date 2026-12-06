package si.mojglas.navigationshowcaseapp.utils;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import si.mojglas.navigationshowcaseapp.model.TechItem;

public class FavoriteManager {

    private static final String PREF_NAME = "UserNavigationFavorites";
    private static final String KEY_FAVORITES = "favorites";

    private SharedPreferences preferences;

    public FavoriteManager(Context context) {

        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );
    }

    // Pridobivanje vseh priljubljenih elementov
    public List<TechItem> getFavorites() {

        List<TechItem> favorites = new ArrayList<>();

        String json = preferences.getString(
                KEY_FAVORITES,
                "[]"
        );

        try {

            JSONArray array = new JSONArray(json);

            for (int i = 0; i < array.length(); i++) {

                JSONObject object = array.getJSONObject(i);

                TechItem item = new TechItem(
                        object.getString("title"),
                        object.getString("description"),
                        object.getInt("icon")
                );

                favorites.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return favorites;
    }

    // Dodajanje priljubljenega elementa
    public void addFavorite(TechItem item) {

        if (isFavorite(item.getTitle())) {
            return;
        }

        List<TechItem> favorites = getFavorites();

        favorites.add(item);

        saveFavorites(favorites);
    }

    // Odstranjevanje priljubljenega elementa
    public void removeFavorite(String title) {

        List<TechItem> favorites = getFavorites();

        for (int i = 0; i < favorites.size(); i++) {

            if (favorites.get(i).getTitle().equals(title)) {

                favorites.remove(i);
                break;
            }
        }

        saveFavorites(favorites);
    }

    // Preverjanje, ali je element že priljubljen
    public boolean isFavorite(String title) {

        List<TechItem> favorites = getFavorites();

        for (TechItem item : favorites) {

            if (item.getTitle().equals(title)) {
                return true;
            }
        }

        return false;
    }

    // Shranjevanje seznama v SharedPreferences
    private void saveFavorites(List<TechItem> favorites) {

        JSONArray array = new JSONArray();

        try {

            for (TechItem item : favorites) {

                JSONObject object = new JSONObject();

                object.put("title", item.getTitle());
                object.put("description", item.getDescription());
                object.put("icon", item.getIcon());

                array.put(object);
            }

            preferences.edit()
                    .putString(KEY_FAVORITES, array.toString())
                    .apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
