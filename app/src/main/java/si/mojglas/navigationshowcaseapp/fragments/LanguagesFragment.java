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

public class LanguagesFragment extends Fragment {

    private RecyclerView recyclerView;
    private ItemAdapter adapter;

    private List<TechItem> defaultItems;
    private List<TechItem> items;

    public LanguagesFragment() {
        // Prazen konstruktor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_languages,
                container,
                false
        );

        recyclerView = view.findViewById(R.id.recyclerViewLanguages);

        // Začetni programski jeziki
        defaultItems = new ArrayList<>();

        defaultItems.add(new TechItem(
                "Java",
                "Objektno usmerjen jezik",
                "Objektno usmerjen programski jezik, ki se uporablja za Android aplikacije in druge programe.",
                "Programski jeziki",
                "Java omogoča razvoj aplikacij za različne platforme.",
                android.R.drawable.ic_menu_edit
        ));

        defaultItems.add(new TechItem(
                "Python",
                "Preprost in priljubljen jezik",
                "Preprost in priljubljen programski jezik za avtomatizacijo, splet in umetno inteligenco.",
                "Programski jeziki",
                "Python je znan po enostavni in berljivi sintaksi.",
                android.R.drawable.ic_menu_manage
        ));

        defaultItems.add(new TechItem(
                "C++",
                "Zmogljiv programski jezik",
                "Zmogljiv programski jezik za sistemsko programiranje in razvoj iger.",
                "Programski jeziki",
                "C++ omogoča neposrednejši nadzor nad pomnilnikom.",
                android.R.drawable.ic_menu_view
        ));

        defaultItems.add(new TechItem(
                "JavaScript",
                "Spletno programiranje",
                "Programski jezik za ustvarjanje interaktivnih spletnih strani.",
                "Programski jeziki",
                "JavaScript se pogosto uporablja pri razvoju spletnih aplikacij.",
                android.R.drawable.ic_menu_info_details
        ));

        defaultItems.add(new TechItem(
                "Kotlin",
                "Sodoben programski jezik",
                "Sodoben programski jezik, ki se pogosto uporablja za razvoj Android aplikacij.",
                "Programski jeziki",
                "Kotlin je uradno podprt jezik za razvoj Android aplikacij.",
                android.R.drawable.ic_menu_preferences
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

        // Dodamo začetne programske jezike
        items.addAll(defaultItems);

        // Preberemo shranjene elemente
        List<TechItem> savedItems =
                TechItemStorage.getItems(requireContext());

        // Dodamo samo programske jezike
        for (TechItem item : savedItems) {

            if ("Programski jeziki".equals(item.getCategory())) {
                items.add(item);
            }
        }

        // Posodobimo notranji seznam adapterja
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
