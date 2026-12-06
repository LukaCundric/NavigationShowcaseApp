package si.mojglas.navigationshowcaseapp.utils;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Collections;
import java.util.List;

import si.mojglas.navigationshowcaseapp.model.TechItem;

public class ItemSortHelper {

    public static void sortItems(Context context, List<TechItem> items) {

        SharedPreferences preferences = context.getSharedPreferences(
                "UserNavigationSettings",
                Context.MODE_PRIVATE
        );

        String sortOrder = preferences.getString("sort_order", "az");

        if ("az".equals(sortOrder)) {

            Collections.sort(items, (first, second) ->
                    first.getTitle().compareToIgnoreCase(second.getTitle())
            );

        } else if ("za".equals(sortOrder)) {

            Collections.sort(items, (first, second) ->
                    second.getTitle().compareToIgnoreCase(first.getTitle())
            );

        } else if ("subtitle".equals(sortOrder)) {

            Collections.sort(items, (first, second) -> {

                String firstSubtitle = first.getSubtitle();
                String secondSubtitle = second.getSubtitle();

                if (firstSubtitle == null) {
                    firstSubtitle = "";
                }

                if (secondSubtitle == null) {
                    secondSubtitle = "";
                }

                return firstSubtitle.compareToIgnoreCase(secondSubtitle);
            });
        }
    }
}