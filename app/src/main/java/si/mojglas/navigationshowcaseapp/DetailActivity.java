
package si.mojglas.navigationshowcaseapp;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import si.mojglas.navigationshowcaseapp.model.TechItem;
import si.mojglas.navigationshowcaseapp.storage.TechItemStorage;
import si.mojglas.navigationshowcaseapp.utils.FavoriteManager;

public class DetailActivity extends AppCompatActivity {

    private TextView txtDetailTitle;
    private TextView txtDetailSubtitle;
    private TextView txtDetailCategory;
    private TextView txtDetailDescription;
    private TextView txtDetailExtraInfo;

    private ImageView imgDetailIcon;
    private Button btnFavorite;

    private FavoriteManager favoriteManager;

    private String title;
    private String originalTitle;
    private String subtitle;
    private String category;
    private String description;
    private String extraInfo;

    private int icon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_detail);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbarDetail);

        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Podrobnosti");
        }

        toolbar.setNavigationOnClickListener(v -> finish());

        // Povezava gradnikov
        txtDetailTitle = findViewById(R.id.txtDetailTitle);
        txtDetailSubtitle = findViewById(R.id.txtDetailSubtitle);
        txtDetailCategory = findViewById(R.id.txtDetailCategory);
        txtDetailDescription = findViewById(R.id.txtDetailDescription);
        txtDetailExtraInfo = findViewById(R.id.txtDetailExtraInfo);

        imgDetailIcon = findViewById(R.id.imgDetailIcon);
        btnFavorite = findViewById(R.id.btnFavorite);

        favoriteManager = new FavoriteManager(this);

        // Preberemo podatke iz Intenta
        title = getIntent().getStringExtra("title");

        originalTitle = getIntent().getStringExtra("originalTitle");

        if (originalTitle == null || originalTitle.isEmpty()) {
            originalTitle = title;
        }

        subtitle = getIntent().getStringExtra("subtitle");
        category = getIntent().getStringExtra("category");
        description = getIntent().getStringExtra("description");
        extraInfo = getIntent().getStringExtra("extraInfo");

        icon = getIntent().getIntExtra(
                "icon",
                android.R.drawable.ic_menu_info_details
        );

        prikaziPodatke();
        updateFavoriteButton();

        // Gumb za priljubljene
        btnFavorite.setOnClickListener(v -> preklopiPriljubljene());

        // Registracija kontekstnega menija
        registerForContextMenu(txtDetailTitle);
        registerForContextMenu(txtDetailSubtitle);
        registerForContextMenu(txtDetailCategory);
        registerForContextMenu(txtDetailDescription);
        registerForContextMenu(txtDetailExtraInfo);
        registerForContextMenu(imgDetailIcon);
    }

    // Osvežimo podatke po vrnitvi iz urejanja
    @Override
    protected void onResume() {
        super.onResume();

        List<TechItem> savedItems = TechItemStorage.getItems(this);

        for (TechItem item : savedItems) {

            if (item.getOriginalTitle().equals(originalTitle)) {

                title = item.getTitle();
                subtitle = item.getSubtitle();
                category = item.getCategory();
                description = item.getDescription();
                extraInfo = item.getExtraInfo();
                icon = item.getIcon();

                prikaziPodatke();
                updateFavoriteButton();

                return;
            }
        }

        // Če element ni shranjen kot sprememba,
        // ohranimo podatke, ki smo jih prejeli z Intentom.
        updateFavoriteButton();
    }

    // Prikaz vseh podatkov
    private void prikaziPodatke() {

        txtDetailTitle.setText(
                title != null ? title : "Neznana tehnologija"
        );

        txtDetailSubtitle.setText(
                subtitle != null && !subtitle.isEmpty()
                        ? subtitle : "Brez podnaslova"
        );

        txtDetailCategory.setText(
                category != null && !category.isEmpty()
                        ? category : "Ni določeno"
        );

        txtDetailDescription.setText(
                description != null && !description.isEmpty()
                        ? description : "Opis ni na voljo."
        );

        txtDetailExtraInfo.setText(
                extraInfo != null && !extraInfo.isEmpty()
                        ? extraInfo : "Dodatne informacije niso na voljo."
        );

        imgDetailIcon.setImageResource(icon);
    }

    // Priljubljeni
    private void preklopiPriljubljene() {

        if (favoriteManager.isFavorite(title)) {

            favoriteManager.removeFavorite(originalTitle);
            favoriteManager.removeFavorite(title);

            prikaziSporocilo("Odstranjeno iz priljubljenih.");

        } else {

            TechItem item = new TechItem(
                    title,
                    subtitle,
                    description,
                    category,
                    extraInfo,
                    icon
            );

            item.setOriginalTitle(originalTitle);

            favoriteManager.addFavorite(item);

            prikaziSporocilo("Dodano med priljubljene.");
        }

        updateFavoriteButton();
    }

    private void updateFavoriteButton() {

        if (favoriteManager.isFavorite(title)
                || favoriteManager.isFavorite(originalTitle)) {

            btnFavorite.setText("Odstrani iz priljubljenih");

        } else {

            btnFavorite.setText("Dodaj med priljubljene");
        }
    }

    // Ustvarjanje kontekstnega menija
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        MenuInflater inflater = getMenuInflater();

        inflater.inflate(R.menu.context_menu, menu);

        menu.setHeaderTitle("Možnosti elementa");

        MenuItem favoriteItem =
                menu.findItem(R.id.context_favorite);

        if (favoriteManager.isFavorite(title)
                || favoriteManager.isFavorite(originalTitle)) {

            favoriteItem.setTitle("Odstrani iz priljubljenih");

        } else {

            favoriteItem.setTitle("Dodaj med priljubljene");
        }
    }

    // Izbira možnosti v kontekstnem meniju
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.context_edit) {

            odpriUrejanje();
            return true;

        } else if (id == R.id.context_delete) {

            potrdiBrisanje();
            return true;

        } else if (id == R.id.context_favorite) {

            preklopiPriljubljene();
            return true;

        } else if (id == R.id.context_share) {

            deliElement();
            return true;

        } else if (id == R.id.context_copy) {

            kopirajElement();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Urejanje elementa
    private void odpriUrejanje() {

        Intent intent = new Intent(
                this,
                AddEditActivity.class
        );

        intent.putExtra("edit_mode", true);
        intent.putExtra("title", title);
        intent.putExtra("originalTitle", originalTitle);
        intent.putExtra("subtitle", subtitle);
        intent.putExtra("description", description);
        intent.putExtra("category", category);
        intent.putExtra("extraInfo", extraInfo);
        intent.putExtra("icon", icon);

        startActivity(intent);
    }

    // Preverimo, ali gre za začetni element
    private boolean jeZacetniElement() {

        String[] defaultTitles = {
                "Procesor (CPU)",
                "Grafična kartica (GPU)",
                "Delovni pomnilnik (RAM)",
                "Trdi disk (HDD)",
                "SSD disk",
                "Java",
                "Python",
                "C++",
                "JavaScript",
                "Kotlin",
                "Windows 11",
                "Linux",
                "Android",
                "macOS",
                "Ubuntu"
        };

        for (String defaultTitle : defaultTitles) {

            if (defaultTitle.equals(originalTitle)) {
                return true;
            }
        }

        return false;
    }

    // Potrditev brisanja
    private void potrdiBrisanje() {

        if (jeZacetniElement()) {

            prikaziSporocilo(
                    "Začetnih elementov ni mogoče izbrisati."
            );

            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Izbriši tehnologijo")
                .setMessage(
                        "Ali res želiš izbrisati " + title + "?"
                )
                .setNegativeButton("Prekliči", null)
                .setPositiveButton("Izbriši", (dialog, which) -> {

                    boolean deleted = TechItemStorage.deleteItem(
                            this,
                            originalTitle
                    );

                    if (deleted) {

                        favoriteManager.removeFavorite(title);
                        favoriteManager.removeFavorite(originalTitle);

                        prikaziSporocilo("Element je bil izbrisan.");

                        finish();

                    } else {

                        prikaziSporocilo(
                                "Elementa ni bilo mogoče izbrisati."
                        );
                    }
                })
                .show();
    }

    // Deljenje elementa
    private void deliElement() {

        String shareText =
                title + "\n\n" +
                        "Podnaslov: " + subtitle + "\n\n" +
                        "Kategorija: " + category + "\n\n" +
                        description + "\n\n" +
                        extraInfo;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);

        shareIntent.setType("text/plain");

        shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                shareText
        );

        startActivity(
                Intent.createChooser(
                        shareIntent,
                        "Deli tehnologijo"
                )
        );
    }

    // Kopiranje elementa
    private void kopirajElement() {

        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(
                        Context.CLIPBOARD_SERVICE
                );

        String copyText =
                title + "\n" +
                        subtitle + "\n" +
                        category + "\n" +
                        description + "\n" +
                        extraInfo;

        ClipData clip = ClipData.newPlainText(
                "Tehnologija",
                copyText
        );

        clipboard.setPrimaryClip(clip);

        prikaziSporocilo("Podatki so kopirani.");
    }

    // Toast
    private void prikaziSporocilo(String message) {

        Toast.makeText(
                this,
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    // Navigacija nazaj
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
