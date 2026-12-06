package si.mojglas.navigationshowcaseapp;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import si.mojglas.navigationshowcaseapp.model.TechItem;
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
    private String subtitle;
    private String category;
    private String description;
    private String extraInfo;

    private int icon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_detail);

        Toolbar toolbar = findViewById(R.id.toolbarDetail);

        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Podrobnosti");
        }

        toolbar.setNavigationOnClickListener(v -> finish());
        // Navigacija nazaj
        ActionBar actionBar = getSupportActionBar();

        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setTitle("Podrobnosti");
        }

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
        subtitle = getIntent().getStringExtra("subtitle");
        category = getIntent().getStringExtra("category");
        description = getIntent().getStringExtra("description");
        extraInfo = getIntent().getStringExtra("extraInfo");

        icon = getIntent().getIntExtra(
                "icon",
                android.R.drawable.ic_menu_info_details
        );

        // Prikaz podatkov
        prikaziPodatke();

        // Gumb za priljubljene
        updateFavoriteButton();

        btnFavorite.setOnClickListener(v -> {

            if (favoriteManager.isFavorite(title)) {

                favoriteManager.removeFavorite(title);

                Toast.makeText(
                        this,
                        "Element je odstranjen iz priljubljenih.",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                TechItem item = new TechItem(
                        title,
                        subtitle,
                        description,
                        category,
                        extraInfo,
                        icon
                );

                favoriteManager.addFavorite(item);

                Toast.makeText(
                        this,
                        "Element je dodan med priljubljene.",
                        Toast.LENGTH_SHORT
                ).show();
            }

            updateFavoriteButton();
        });
    }

    // Prikaz vseh podatkov tehnologije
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

    // Posodobitev gumba priljubljenih
    private void updateFavoriteButton() {

        if (favoriteManager.isFavorite(title)) {
            btnFavorite.setText("Odstrani iz priljubljenih");
        } else {
            btnFavorite.setText("Dodaj med priljubljene");
        }
    }

    // Navigacija nazaj
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
