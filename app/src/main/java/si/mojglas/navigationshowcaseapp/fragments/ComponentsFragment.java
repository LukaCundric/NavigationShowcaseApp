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

public class ComponentsFragment extends Fragment {

    private RecyclerView recyclerView;
    private ItemAdapter adapter;

    // Začetne tehnologije
    private List<TechItem> defaultItems;

    // Vsi elementi, ki jih prikazujemo
    private List<TechItem> items;

    public ComponentsFragment() {
        // Prazen konstruktor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_components,
                container,
                false
        );

        recyclerView = view.findViewById(R.id.recyclerViewComponents);

        // Ustvarimo seznam začetnih komponent
        defaultItems = new ArrayList<>();

        defaultItems.add(new TechItem(
                "Procesor (CPU)",
                "Osrednja procesna enota",
                "Osrednja procesna enota, ki izvaja ukaze in obdeluje podatke.",
                "Komponente",
                "Procesor je pogosto imenovan tudi možgani računalnika.",
                android.R.drawable.ic_menu_manage
        ));

        defaultItems.add(new TechItem(
                "Grafična kartica (GPU)",
                "Obdelava grafike",
                "Komponenta za obdelavo grafike, slik in videoposnetkov.",
                "Komponente",
                "Grafična kartica je pomembna pri igranju iger in obdelavi videa.",
                android.R.drawable.ic_menu_view
        ));

        defaultItems.add(new TechItem(
                "Delovni pomnilnik (RAM)",
                "Začasni pomnilnik",
                "Začasno shranjuje podatke in programe, ki jih računalnik uporablja.",
                "Komponente",
                "Več RAM-a omogoča hkratno uporabo več programov.",
                android.R.drawable.ic_menu_info_details
        ));

        defaultItems.add(new TechItem(
                "Trdi disk (HDD)",
                "Magnetno shranjevanje",
                "Magnetni medij za trajno shranjevanje podatkov.",
                "Komponente",
                "HDD vsebuje mehanske in gibljive dele.",
                android.R.drawable.ic_menu_save
        ));

        defaultItems.add(new TechItem(
                "SSD disk",
                "Hitro shranjevanje",
                "Hitri pomnilniški pogon za shranjevanje podatkov brez gibljivih delov.",
                "Komponente",
                "SSD je praviloma hitrejši od klasičnega HDD-ja.",
                android.R.drawable.ic_menu_upload
        ));

        // Ustvarimo adapter
        items = new ArrayList<>();

        adapter = new ItemAdapter(
                requireContext(),
                items
        );

        recyclerView.setAdapter(adapter);

        // Prikažemo začetne in shranjene elemente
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

        // Dodamo začetne elemente in njihove shranjene spremembe
        for (TechItem defaultItem : defaultItems) {

            TechItem displayedItem = defaultItem;

            for (TechItem savedItem : savedItems) {

                if (savedItem.getOriginalTitle().equals(
                        defaultItem.getTitle())) {

                    displayedItem = savedItem;
                    break;
                }
            }

            if ("Komponente".equals(displayedItem.getCategory())) {
                items.add(displayedItem);
            }
        }

        // Dodamo še elemente, ki jih je ustvaril uporabnik
        for (TechItem savedItem : savedItems) {

            if ("Komponente".equals(savedItem.getCategory())) {

                boolean isDefaultItem = false;

                for (TechItem defaultItem : defaultItems) {

                    if (savedItem.getOriginalTitle().equals(
                            defaultItem.getTitle())) {

                        isDefaultItem = true;
                        break;
                    }
                }

                if (!isDefaultItem) {
                    items.add(savedItem);
                }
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

    // Ob vrnitvi ponovno naložimo seznam
    @Override
    public void onResume() {
        super.onResume();

        if (isAdded() && adapter != null) {
            osveziSeznam();
            nastaviPrikaz();
        }
    }
}