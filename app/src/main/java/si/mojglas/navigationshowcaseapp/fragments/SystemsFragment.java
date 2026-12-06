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

public class SystemsFragment extends Fragment {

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

        RecyclerView recyclerView =
                view.findViewById(R.id.recyclerViewSystems);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        List<TechItem> items = new ArrayList<>();

        // Operacijski sistemi
        items.add(new TechItem(
                "Windows 11",
                "Operacijski sistem podjetja Microsoft za osebne računalnike.",
                android.R.drawable.ic_menu_view
        ));

        items.add(new TechItem(
                "Linux",
                "Družina odprtokodnih operacijskih sistemov.",
                android.R.drawable.ic_menu_manage
        ));

        items.add(new TechItem(
                "Android",
                "Operacijski sistem za mobilne naprave, ki temelji na Linuxovem jedru.",
                android.R.drawable.ic_menu_info_details
        ));

        items.add(new TechItem(
                "macOS",
                "Operacijski sistem podjetja Apple za računalnike Mac.",
                android.R.drawable.ic_menu_preferences
        ));

        items.add(new TechItem(
                "Ubuntu",
                "Priljubljena distribucija operacijskega sistema Linux.",
                android.R.drawable.ic_menu_compass
        ));

        ItemAdapter adapter = new ItemAdapter(requireContext(), items);

        recyclerView.setAdapter(adapter);

        return view;
    }
}
