package si.mojglas.navigationshowcaseapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import si.mojglas.navigationshowcaseapp.adapter.ItemAdapter;
import si.mojglas.navigationshowcaseapp.model.TechItem;
import si.mojglas.navigationshowcaseapp.storage.TechItemStorage;

public class SearchActivity extends AppCompatActivity {

    EditText editSearch;
    RecyclerView recyclerView;
    TextView txtNoResults;

    ItemAdapter adapter;
    List<TechItem> allItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_search);

        // Povezava gradnikov
        editSearch = findViewById(R.id.editSearch);
        recyclerView = findViewById(R.id.recyclerViewSearch);
        txtNoResults = findViewById(R.id.txtNoResults);

        // Nastavitev RecyclerView
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // Pridobimo vse tehnologije
        allItems = getAllTechnologies();

        // Ustvarimo adapter
        adapter = new ItemAdapter(this, allItems);

        recyclerView.setAdapter(adapter);

        // Poslušanje sprememb v iskalnem polju
        editSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s,
                    int start,
                    int count,
                    int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s,
                    int start,
                    int before,
                    int count) {

                filterTechnologies(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        String initialQuery = getIntent().getStringExtra("query");

        if (initialQuery != null && !initialQuery.isEmpty()) {
            editSearch.setText(initialQuery);
            editSearch.setSelection(editSearch.length());
        }
    }

    // Seznam vseh tehnologij
    private List<TechItem> getAllTechnologies() {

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
                "Začasno shranjuje podatke in programe.",
                android.R.drawable.ic_menu_info_details
        ));

        items.add(new TechItem(
                "Trdi disk (HDD)",
                "Magnetni medij za trajno shranjevanje podatkov.",
                android.R.drawable.ic_menu_save
        ));

        items.add(new TechItem(
                "SSD disk",
                "Hitri pomnilniški pogon za shranjevanje podatkov.",
                android.R.drawable.ic_menu_upload
        ));

        // Programski jeziki
        items.add(new TechItem(
                "Java",
                "Objektno usmerjen programski jezik za razvoj aplikacij.",
                android.R.drawable.ic_menu_edit
        ));

        items.add(new TechItem(
                "Python",
                "Programski jezik za avtomatizacijo, splet in umetno inteligenco.",
                android.R.drawable.ic_menu_manage
        ));

        items.add(new TechItem(
                "C++",
                "Programski jezik za sistemsko programiranje in razvoj iger.",
                android.R.drawable.ic_menu_view
        ));

        items.add(new TechItem(
                "JavaScript",
                "Programski jezik za interaktivne spletne strani.",
                android.R.drawable.ic_menu_info_details
        ));

        items.add(new TechItem(
                "Kotlin",
                "Programski jezik za razvoj Android aplikacij.",
                android.R.drawable.ic_menu_preferences
        ));

        // Operacijski sistemi
        items.add(new TechItem(
                "Windows 11",
                "Operacijski sistem podjetja Microsoft.",
                android.R.drawable.ic_menu_view
        ));

        items.add(new TechItem(
                "Linux",
                "Družina odprtokodnih operacijskih sistemov.",
                android.R.drawable.ic_menu_manage
        ));

        items.add(new TechItem(
                "Android",
                "Operacijski sistem za mobilne naprave.",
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
        // Dodamo uporabniško dodane in spremenjene elemente
        List<TechItem> savedItems = TechItemStorage.getItems(this);

        for (TechItem savedItem : savedItems) {

            boolean replaced = false;
            String originalTitle = savedItem.getOriginalTitle();

            // Preverimo, ali gre za spremenjen začetni element
            for (int i = 0; i < items.size(); i++) {

                if (items.get(i).getTitle().equals(originalTitle)) {
                    items.set(i, savedItem);
                    replaced = true;
                    break;
                }
            }

            // Če ni začetni element, ga dodamo kot novega
            if (!replaced) {
                items.add(savedItem);
            }
        }
        return items;
    }

    // Filtriranje tehnologij
    private void filterTechnologies(String query) {

        List<TechItem> filteredItems = new ArrayList<>();

        String searchText = query.toLowerCase().trim();

        for (TechItem item : allItems) {

            if (item.getTitle().toLowerCase().contains(searchText)
                    || item.getDescription().toLowerCase().contains(searchText)) {

                filteredItems.add(item);
            }
        }

        adapter.updateList(filteredItems);

        // Prikaz sporočila, če ni rezultatov
        if (filteredItems.isEmpty()) {

            txtNoResults.setVisibility(android.view.View.VISIBLE);

        } else {

            txtNoResults.setVisibility(android.view.View.GONE);
        }
    }
}
