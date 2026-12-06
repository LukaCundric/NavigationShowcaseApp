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

public class ComponentsFragment extends Fragment {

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

        RecyclerView recyclerView =
                view.findViewById(R.id.recyclerViewComponents);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        List<TechItem> items = new ArrayList<>();

        // Računalniške komponente
        items.add(new TechItem(
                "Procesor (CPU)",
                "Osrednja procesna enota, ki izvaja ukaze in obdeluje podatke.",
                android.R.drawable.ic_menu_manage
        ));

        items.add(new TechItem(
                "Grafična kartica (GPU)",
                "Komponenta za obdelavo grafike, slik in videoposnetkov.",
                android.R.drawable.ic_menu_view
        ));

        items.add(new TechItem(
                "Delovni pomnilnik (RAM)",
                "Začasno shranjuje podatke in programe, ki jih računalnik uporablja.",
                android.R.drawable.ic_menu_info_details
        ));

        items.add(new TechItem(
                "Trdi disk (HDD)",
                "Magnetni medij za trajno shranjevanje podatkov.",
                android.R.drawable.ic_menu_save
        ));

        items.add(new TechItem(
                "SSD disk",
                "Hitri pomnilniški pogon za shranjevanje podatkov brez gibljivih delov.",
                android.R.drawable.ic_menu_upload
        ));

        ItemAdapter adapter = new ItemAdapter(requireContext(), items);

        recyclerView.setAdapter(adapter);

        return view;
    }
}
