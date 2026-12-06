package si.mojglas.navigationshowcaseapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import si.mojglas.navigationshowcaseapp.R;
import si.mojglas.navigationshowcaseapp.adapter.ItemAdapter;
import si.mojglas.navigationshowcaseapp.model.TechItem;

public class LanguagesFragment extends Fragment {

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

        RecyclerView recyclerView =
                view.findViewById(R.id.recyclerViewLanguages);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        List<TechItem> items = new ArrayList<>();

        // Programski jeziki
        items.add(new TechItem(
                "Java",
                "Objektno usmerjen programski jezik, ki se uporablja za Android aplikacije in druge programe.",
                android.R.drawable.ic_menu_edit
        ));

        items.add(new TechItem(
                "Python",
                "Preprost in priljubljen programski jezik za avtomatizacijo, splet in umetno inteligenco.",
                android.R.drawable.ic_menu_manage
        ));

        items.add(new TechItem(
                "C++",
                "Zmogljiv programski jezik za sistemsko programiranje in razvoj iger.",
                android.R.drawable.ic_menu_view
        ));

        items.add(new TechItem(
                "JavaScript",
                "Programski jezik za ustvarjanje interaktivnih spletnih strani.",
                android.R.drawable.ic_menu_info_details
        ));

        items.add(new TechItem(
                "Kotlin",
                "Sodoben programski jezik, ki se pogosto uporablja za razvoj Android aplikacij.",
                android.R.drawable.ic_menu_preferences
        ));

        ItemAdapter adapter = new ItemAdapter(requireContext(), items);

        recyclerView.setAdapter(adapter);

        return view;
    }
}
