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

    private final SharedPreferences preferences;

    public FavoriteManager(Context context) {
        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );
    }

    // Pridobivanje vseh priljubljenih elementov
    public List<TechItem> getFavorites() {

        List<TechItem> favorites = new ArrayList<>();
        String json = preferences.getString(KEY_FAVORITES, "[]");

        try {
            JSONArray array = new JSONArray(json);

            for (int i = 0; i < array.length(); i++) {

                JSONObject object = array.getJSONObject(i);

                TechItem item = new TechItem(
                        object.optString("title"),
                        object.optString("subtitle"),
                        object.optString("description"),
                        object.optString("category"),
                        object.optString("extraInfo"),
                        object.optInt(
                                "icon",
                                android.R.drawable.ic_menu_info_details
                        )
                );

                item.setOriginalTitle(
                        object.optString("originalTitle", item.getTitle())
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

        if (isFavorite(item.getTitle())
                || isFavorite(item.getOriginalTitle())) {
            return;
        }

        List<TechItem> favorites = getFavorites();
        favorites.add(item);

        saveFavorites(favorites);
    }

    // Odstranjevanje priljubljenega elementa
    // Preverja tako trenutni kot prvotni naslov
    public void removeFavorite(String title) {

        List<TechItem> favorites = getFavorites();

        for (int i = favorites.size() - 1; i >= 0; i--) {

            TechItem item = favorites.get(i);

            if (item.getTitle().equals(title)
                    || item.getOriginalTitle().equals(title)) {

                favorites.remove(i);
            }
        }

        saveFavorites(favorites);
    }

    // Preverjanje, ali je element priljubljen
    public boolean isFavorite(String title) {

        if (title == null) {
            return false;
        }

        List<TechItem> favorites = getFavorites();

        for (TechItem item : favorites) {

            if (item.getTitle().equals(title)
                    || item.getOriginalTitle().equals(title)) {
                return true;
            }
        }

        return false;
    }

    // Posodobitev priljubljenega elementa po urejanju
    public void updateFavorite(String oldTitle, TechItem updatedItem) {

        List<TechItem> favorites = getFavorites();

        for (int i = 0; i < favorites.size(); i++) {

            TechItem favorite = favorites.get(i);

            if (favorite.getTitle().equals(oldTitle)
                    || favorite.getOriginalTitle().equals(oldTitle)) {

                updatedItem.setOriginalTitle(oldTitle);
                favorites.set(i, updatedItem);

                saveFavorites(favorites);
                return;
            }
        }
    }

    // Shranjevanje seznama v SharedPreferences
    private void saveFavorites(List<TechItem> favorites) {

        JSONArray array = new JSONArray();

        try {

            for (TechItem item : favorites) {

                JSONObject object = new JSONObject();

                object.put("title", item.getTitle());
                object.put("subtitle", item.getSubtitle());
                object.put("description", item.getDescription());
                object.put("category", item.getCategory());
                object.put("extraInfo", item.getExtraInfo());
                object.put("icon", item.getIcon());
                object.put("originalTitle", item.getOriginalTitle());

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
