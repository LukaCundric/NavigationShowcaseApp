package si.mojglas.navigationshowcaseapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import si.mojglas.navigationshowcaseapp.adapter.ViewPagerAdapter;

public class MainActivity extends AppCompatActivity {

    // Gradniki glavnega zaslona
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    MaterialToolbar toolbar;
    AppBarLayout appBarLayout;
    TabLayout tabLayout;
    ViewPager2 viewPager;
    FloatingActionButton fabAdd;

    // Navigacijski gumb
    ActionBarDrawerToggle drawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // Povezava Java gradnikov z XML
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        toolbar = findViewById(R.id.toolbar);
        appBarLayout = findViewById(R.id.appBarLayout);
        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        fabAdd = findViewById(R.id.fabAdd);

        // Ureditev sistemskih robov zaslona
        ViewCompat.setOnApplyWindowInsetsListener(
                drawerLayout, (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    // Zgornji odmik za Toolbar in AppBarLayout
                    appBarLayout.setPadding(
                            0,
                            systemBars.top,
                            0,
                            0
                    );

                    // Levi, desni in spodnji odmik glavnega zaslona
                    v.setPadding(
                            systemBars.left,
                            0,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        // Nastavitev Toolbar
        setSupportActionBar(toolbar);

        // Nastavitev navigacijskega predala
        drawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.drawer_open,
                R.string.drawer_close
        );

        drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();

        // Nastavitev treh zavihkov in fragmentov
        setupViewPager();

        // Poslušanje klikov v navigacijskem predalu
        setupNavigation();

        // Gumb za dodajanje
        fabAdd.setOnClickListener(v ->
                Toast.makeText(
                        this,
                        "Dodajanje elementov bomo uredili v naslednjem koraku.",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }

    // Ustvarjanje in povezovanje zavihkov
    private void setupViewPager() {

        // Ustvarimo adapter za tri fragmente
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);

        // Adapter povežemo z ViewPager2
        viewPager.setAdapter(adapter);

        // Povežemo zavihke in ViewPager2
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {

                    switch (position) {

                        case 0:
                            tab.setText(R.string.category_components);
                            break;

                        case 1:
                            tab.setText(R.string.category_languages);
                            break;

                        case 2:
                            tab.setText(R.string.category_systems);
                            break;
                    }

                }).attach();
    }

    // Obravnava izbire v navigacijskem predalu
    private void setupNavigation() {

        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            // Iskanje tehnologij
            if (id == R.id.nav_search) {

                Intent intent = new Intent(
                        MainActivity.this,
                        SearchActivity.class
                );

                startActivity(intent);

            } else if (id == R.id.nav_home) {

                tabLayout.selectTab(tabLayout.getTabAt(0));

                Toast.makeText(
                        this,
                        "Glavni zaslon",
                        Toast.LENGTH_SHORT
                ).show();

            } else if (id == R.id.nav_components) {

                tabLayout.selectTab(tabLayout.getTabAt(0));

            } else if (id == R.id.nav_languages) {

                tabLayout.selectTab(tabLayout.getTabAt(1));

            } else if (id == R.id.nav_systems) {

                tabLayout.selectTab(tabLayout.getTabAt(2));

            } else if (id == R.id.nav_favorites) {

                Intent intent = new Intent(
                        MainActivity.this,
                        FavoritesActivity.class
                );

                startActivity(intent);

            } else if (id == R.id.nav_settings) {

                Toast.makeText(
                        this,
                        "Nastavitve bomo izdelali pozneje.",
                        Toast.LENGTH_SHORT
                ).show();

            } else if (id == R.id.nav_share) {

                Toast.makeText(
                        this,
                        "Deljenje aplikacije bomo uredili pozneje.",
                        Toast.LENGTH_SHORT
                ).show();

            } else if (id == R.id.nav_share) {

            // Ustvarimo Intent za deljenje
            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            // Določimo vrsto vsebine
            shareIntent.setType("text/plain");

            // Besedilo, ki ga bomo delili
            String shareText =
                    "Preizkusi aplikacijo UserNavigation!\n\n" +
                            "UserNavigation je aplikacija za spoznavanje " +
                            "računalniških tehnologij. Vsebuje katalog " +
                            "komponent, programskih jezikov in operacijskih sistemov.";

            // Dodamo besedilo v Intent
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

            // Odpremo Androidov meni za deljenje
            Intent chooser = Intent.createChooser(
                    shareIntent,
                    "Deli aplikacijo UserNavigation"
            );

            startActivity(chooser);

            // Zapremo navigacijski predal
            drawerLayout.closeDrawers();

            return true;
        });
    }
}
