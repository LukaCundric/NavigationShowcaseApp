
package si.mojglas.navigationshowcaseapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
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

        // Preberemo shranjeno nastavitev teme
        SharedPreferences preferences =
                getSharedPreferences("UserNavigationSettings", MODE_PRIVATE);

        int savedTheme = preferences.getInt(
                "theme",
                androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO
        );

        // Uporabimo shranjeno temo pred prikazom zaslona
        androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(savedTheme);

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

                    appBarLayout.setPadding(
                            0,
                            systemBars.top,
                            0,
                            0
                    );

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

        // Nastavitev zavihkov in fragmentov
        setupViewPager();

        // Nastavitev navigacijskega predala
        setupNavigation();

        // Gumb za dodajanje
        fabAdd.setOnClickListener(v -> odpriDodajanje());
    }

    // Ustvarjanje in povezovanje zavihkov
    private void setupViewPager() {

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);

        viewPager.setAdapter(adapter);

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

    // Ustvarjanje menija v zgornji orodni vrstici
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.options_menu, menu);

        // Nastavitev iskalnika
        MenuItem searchItem = menu.findItem(R.id.action_search);

        SearchView searchView =
                (SearchView) searchItem.getActionView();

        if (searchView != null) {

            searchView.setQueryHint("Poišči tehnologijo...");

            searchView.setOnQueryTextListener(
                    new SearchView.OnQueryTextListener() {

                        @Override
                        public boolean onQueryTextSubmit(String query) {

                            Intent intent = new Intent(
                                    MainActivity.this,
                                    SearchActivity.class
                            );

                            intent.putExtra("query", query);

                            startActivity(intent);

                            searchView.clearFocus();

                            return true;
                        }

                        @Override
                        public boolean onQueryTextChange(String newText) {
                            return false;
                        }
                    }
            );
        }

        return true;
    }

    // Obravnava klikov v zgornjem meniju
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.action_add) {

            odpriDodajanje();
            return true;

        } else if (id == R.id.sort_az) {

            shraniRazvrscanje("az", "Razvrščanje po naslovu A–Ž");
            return true;

        } else if (id == R.id.sort_za) {

            shraniRazvrscanje("za", "Razvrščanje po naslovu Ž–A");
            return true;

        } else if (id == R.id.sort_category) {

            shraniRazvrscanje("category", "Razvrščanje po kategoriji");
            return true;

        } else if (id == R.id.display_list) {

            spremeniPrikaz("list", "Prikaz seznama");
            return true;

        } else if (id == R.id.display_grid) {

            spremeniPrikaz("grid", "Prikaz mreže");
            return true;

        } else if (id == R.id.action_settings) {

            Intent intent = new Intent(
                    MainActivity.this,
                    SettingsActivity.class
            );

            startActivity(intent);
            return true;

        } else if (id == R.id.action_about) {

            prikaziOProgramu();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Shranjevanje načina razvrščanja
    private void shraniRazvrscanje(String sortMode, String message) {

        SharedPreferences preferences =
                getSharedPreferences("UserNavigationSettings", MODE_PRIVATE);

        preferences.edit()
                .putString("sort_order", sortMode)
                .apply();

        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

        // Osvežimo zaslon
        recreate();
    }

    // Spreminjanje prikaza seznama ali mreže
    private void spremeniPrikaz(String displayMode, String message) {

        SharedPreferences preferences =
                getSharedPreferences("UserNavigationSettings", MODE_PRIVATE);

        preferences.edit()
                .putString("display_mode", displayMode)
                .apply();

        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

        // Ponovno ustvarimo aktivnost, da se uporabi nova nastavitev
        recreate();
    }

    // Začasna povezava gumba za dodajanje
    private void odpriDodajanje() {

        Intent intent = new Intent(
                MainActivity.this,
                AddEditActivity.class
        );

        startActivity(intent);
    }

    // Okno O aplikaciji
    private void prikaziOProgramu() {

        new AlertDialog.Builder(this)
                .setTitle("O aplikaciji UserNavigation")
                .setMessage(
                        "UserNavigation\n\n" +
                                "Različica: 1.0\n\n" +
                                "Avtor: Luka Cundrič\n\n" +
                                "Aplikacija omogoča spoznavanje računalniških " +
                                "komponent, programskih jezikov in operacijskih sistemov."
                )
                .setPositiveButton("V redu", null)
                .show();
    }

    // Obravnava izbire v navigacijskem predalu
    private void setupNavigation() {

        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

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

                Intent intent = new Intent(
                        MainActivity.this,
                        SettingsActivity.class
                );

                startActivity(intent);

            } else if (id == R.id.nav_share) {

                // Ustvarimo Intent za deljenje
                Intent shareIntent = new Intent(Intent.ACTION_SEND);

                shareIntent.setType("text/plain");

                String shareText =
                        "Preizkusi aplikacijo UserNavigation!\n\n" +
                                "UserNavigation je aplikacija za spoznavanje " +
                                "računalniških tehnologij. Vsebuje katalog " +
                                "komponent, programskih jezikov in operacijskih sistemov.";

                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

                Intent chooser = Intent.createChooser(
                        shareIntent,
                        "Deli aplikacijo UserNavigation"
                );

                startActivity(chooser);

            } else if (id == R.id.nav_about) {

                prikaziOProgramu();
            }

            // Zapremo navigacijski predal
            drawerLayout.closeDrawers();

            return true;
        });
    }
}
