package si.mojglas.navigationshowcaseapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import si.mojglas.navigationshowcaseapp.model.TechItem;
import si.mojglas.navigationshowcaseapp.utils.FavoriteManager;

public class DetailActivity extends AppCompatActivity {

    TextView txtDetailTitle;
    TextView txtDetailDescription;
    ImageView imgDetailIcon;
    Button btnFavorite;

    FavoriteManager favoriteManager;

    String title;
    String description;
    int icon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_detail);

        // Povezava gradnikov z XML
        txtDetailTitle = findViewById(R.id.txtDetailTitle);
        txtDetailDescription = findViewById(R.id.txtDetailDescription);
        imgDetailIcon = findViewById(R.id.imgDetailIcon);
        btnFavorite = findViewById(R.id.btnFavorite);

        // Ustvarimo upravljalnik priljubljenih
        favoriteManager = new FavoriteManager(this);

        // Preberemo podatke iz prejšnjega zaslona
        title = getIntent().getStringExtra("title");
        description = getIntent().getStringExtra("description");

        icon = getIntent().getIntExtra(
                "icon",
                android.R.drawable.ic_menu_info_details
        );

        // Prikaz podatkov
        if (title != null) {
            txtDetailTitle.setText(title);
        }

        if (description != null) {
            txtDetailDescription.setText(description);
        }

        imgDetailIcon.setImageResource(icon);

        // Posodobimo napis gumba
        updateFavoriteButton();

        // Klik na gumb za priljubljene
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
                        description,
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

    // Posodobitev besedila gumba
    private void updateFavoriteButton() {

        if (favoriteManager.isFavorite(title)) {

            btnFavorite.setText("Odstrani iz priljubljenih");

        } else {

            btnFavorite.setText("Dodaj med priljubljene");
        }
    }
}
