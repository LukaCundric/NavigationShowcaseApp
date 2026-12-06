package si.mojglas.navigationshowcaseapp.fragments;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import si.mojglas.navigationshowcaseapp.R;
import si.mojglas.navigationshowcaseapp.adapter.ItemAdapter;
import si.mojglas.navigationshowcaseapp.model.TechItem;
import si.mojglas.navigationshowcaseapp.storage.TechItemStorage;
import si.mojglas.navigationshowcaseapp.utils.ItemSortHelper;

public class SystemsFragment extends Fragment {

    private RecyclerView recyclerView;
    private ItemAdapter adapter;

    private List<TechItem> defaultItems;
    private List<TechItem> items;

    public SystemsFragment() {
        // Prazen konstruktor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_systems,
                container,
                false
        );

        recyclerView = view.findViewById(R.id.recyclerViewSystems);

        // Začetni operacijski sistemi
        defaultItems = new ArrayList<>();

        defaultItems.add(new TechItem(
                "Windows 11",
                "Microsoftov operacijski sistem",
                "Operacijski sistem podjetja Microsoft za osebne računalnike.",
                "Operacijski sistemi",
                "Windows 11 je namenjen osebnim in poslovnim računalnikom.",
                android.R.drawable.ic_menu_view
        ));

        defaultItems.add(new TechItem(
                "Linux",
                "Odprtokodni operacijski sistem",
                "Družina odprtokodnih operacijskih sistemov.",
                "Operacijski sistemi",
                "Linux se uporablja na strežnikih, računalnikih in drugih napravah.",
                android.R.drawable.ic_menu_manage
        ));

        defaultItems.add(new TechItem(
                "Android",
                "Mobilni operacijski sistem",
                "Operacijski sistem za mobilne naprave, ki temelji na Linuxovem jedru.",
                "Operacijski sistemi",
                "Android se uporablja na telefonih, tablicah in drugih napravah.",
                android.R.drawable.ic_menu_info_details
        ));

        defaultItems.add(new TechItem(
                "macOS",
                "Applov operacijski sistem",
                "Operacijski sistem podjetja Apple za računalnike Mac.",
                "Operacijski sistemi",
                "macOS je namenjen računalnikom Apple Mac.",
                android.R.drawable.ic_menu_preferences
        ));

        defaultItems.add(new TechItem(
                "Ubuntu",
                "Distribucija Linuxa",
                "Priljubljena distribucija operacijskega sistema Linux.",
                "Operacijski sistemi",
                "Ubuntu je priljubljen tako pri domačih uporabnikih kot razvijalcih.",
                android.R.drawable.ic_menu_compass
        ));

        // Ustvarimo seznam in adapter
        items = new ArrayList<>();

        adapter = new ItemAdapter(
                requireContext(),
                items
        );

        recyclerView.setAdapter(adapter);

        // Naložimo začetne in shranjene elemente
        osveziSeznam();

        // Nastavimo prikaz
        nastaviPrikaz();

        return view;
    }

    // Ponovno naložimo vse elemente
    private void osveziSeznam() {

        if (items == null || adapter == null) {
            return;
        }

        items.clear();

        List<TechItem> savedItems =
                TechItemStorage.getItems(requireContext());

        // Prikažemo začetne operacijske sisteme.
        // Upoštevamo njihove shranjene spremembe.
        for (TechItem defaultItem : defaultItems) {

            TechItem displayedItem = defaultItem;

            for (TechItem savedItem : savedItems) {

                if (savedItem.getOriginalTitle().equals(
                        defaultItem.getTitle())) {

                    displayedItem = savedItem;
                    break;
                }
            }

            if ("Operacijski sistemi".equals(displayedItem.getCategory())) {
                items.add(displayedItem);
            }
        }

        // Dodamo nove operacijske sisteme.
        for (TechItem savedItem : savedItems) {

            boolean isDefaultItem = false;

            for (TechItem defaultItem : defaultItems) {

                if (savedItem.getOriginalTitle().equals(
                        defaultItem.getTitle())) {

                    isDefaultItem = true;
                    break;
                }
            }

            if (!isDefaultItem
                    && "Operacijski sistemi".equals(savedItem.getCategory())) {

                items.add(savedItem);
            }
        }

        // Razvrstimo elemente glede na izbrano nastavitev
        ItemSortHelper.sortItems(requireContext(), items);

        // Posodobimo prikaz
        adapter.updateList(items);
    }

    // Nastavitev seznama ali mreže
    private void nastaviPrikaz() {

        if (recyclerView == null) {
            return;
        }

        SharedPreferences preferences = requireContext()
                .getSharedPreferences(
                        "UserNavigationSettings",
                        android.content.Context.MODE_PRIVATE
                );

        String displayMode = preferences.getString(
                "display_mode",
                "list"
        );

        if (displayMode.equals("grid")) {

            recyclerView.setLayoutManager(
                    new GridLayoutManager(requireContext(), 2)
            );

        } else {

            recyclerView.setLayoutManager(
                    new LinearLayoutManager(requireContext())
            );
        }
    }

    // Ob vrnitvi ponovno naložimo shranjene elemente
    @Override
    public void onResume() {
        super.onResume();

        if (isAdded() && adapter != null) {
            osveziSeznam();
            nastaviPrikaz();
        }
    }
}