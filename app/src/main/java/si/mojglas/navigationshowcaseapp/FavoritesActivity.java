package si.mojglas.navigationshowcaseapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import si.mojglas.navigationshowcaseapp.adapter.ItemAdapter;
import si.mojglas.navigationshowcaseapp.model.TechItem;
import si.mojglas.navigationshowcaseapp.utils.FavoriteManager;

public class FavoritesActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView txtEmptyFavorites;

    FavoriteManager favoriteManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_favorites);

        // Povezava gradnikov
        recyclerView = findViewById(R.id.recyclerViewFavorites);
        txtEmptyFavorites = findViewById(R.id.txtEmptyFavorites);

        // Ustvarimo upravljalnik priljubljenih
        favoriteManager = new FavoriteManager(this);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Pridobimo shranjene elemente
        List<TechItem> favorites = favoriteManager.getFavorites();

        if (favorites.isEmpty()) {

            recyclerView.setVisibility(android.view.View.GONE);
            txtEmptyFavorites.setVisibility(android.view.View.VISIBLE);

        } else {

            recyclerView.setVisibility(android.view.View.VISIBLE);
            txtEmptyFavorites.setVisibility(android.view.View.GONE);

            ItemAdapter adapter = new ItemAdapter(this, favorites);

            recyclerView.setAdapter(adapter);
        }
    }
}
