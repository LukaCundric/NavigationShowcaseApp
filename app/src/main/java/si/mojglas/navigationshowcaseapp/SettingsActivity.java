package si.mojglas.navigationshowcaseapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {

    RadioGroup radioGroupTheme;
    RadioGroup radioGroupFont;
    RadioGroup radioGroupDisplay;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_settings);

        // Povezava gradnikov z XML
        radioGroupTheme = findViewById(R.id.radioGroupTheme);
        radioGroupFont = findViewById(R.id.radioGroupFont);
        radioGroupDisplay = findViewById(R.id.radioGroupDisplay);

        // Dostop do shranjenih nastavitev
        preferences = getSharedPreferences(
                "UserNavigationSettings",
                MODE_PRIVATE
        );

        // Preberemo shranjeno temo
        int savedTheme = preferences.getInt(
                "theme",
                AppCompatDelegate.MODE_NIGHT_NO
        );

        if (savedTheme == AppCompatDelegate.MODE_NIGHT_YES) {
            radioGroupTheme.check(R.id.radioDark);
        } else {
            radioGroupTheme.check(R.id.radioLight);
        }

        // Preberemo shranjeno velikost pisave
        String savedFont = preferences.getString("font_size", "medium");

        if (savedFont.equals("small")) {
            radioGroupFont.check(R.id.radioFontSmall);
        } else if (savedFont.equals("large")) {
            radioGroupFont.check(R.id.radioFontLarge);
        } else {
            radioGroupFont.check(R.id.radioFontMedium);
        }

        // Preberemo shranjeni način prikaza
        String savedDisplay = preferences.getString("display_mode", "list");

        if (savedDisplay.equals("grid")) {
            radioGroupDisplay.check(R.id.radioGrid);
        } else {
            radioGroupDisplay.check(R.id.radioList);
        }

        // Spreminjanje teme
        radioGroupTheme.setOnCheckedChangeListener((group, checkedId) -> {

            int selectedTheme;

            if (checkedId == R.id.radioDark) {
                selectedTheme = AppCompatDelegate.MODE_NIGHT_YES;
            } else {
                selectedTheme = AppCompatDelegate.MODE_NIGHT_NO;
            }

            preferences.edit()
                    .putInt("theme", selectedTheme)
                    .apply();

            AppCompatDelegate.setDefaultNightMode(selectedTheme);

            Toast.makeText(
                    this,
                    "Tema je shranjena.",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Spreminjanje velikosti pisave
        radioGroupFont.setOnCheckedChangeListener((group, checkedId) -> {

            String selectedFont;

            if (checkedId == R.id.radioFontSmall) {
                selectedFont = "small";
            } else if (checkedId == R.id.radioFontLarge) {
                selectedFont = "large";
            } else {
                selectedFont = "medium";
            }

            preferences.edit()
                    .putString("font_size", selectedFont)
                    .apply();

            Toast.makeText(
                    this,
                    "Velikost pisave je shranjena.",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Spreminjanje privzetega načina prikaza
        radioGroupDisplay.setOnCheckedChangeListener((group, checkedId) -> {

            String selectedDisplay;

            if (checkedId == R.id.radioGrid) {
                selectedDisplay = "grid";
            } else {
                selectedDisplay = "list";
            }

            preferences.edit()
                    .putString("display_mode", selectedDisplay)
                    .apply();

            Toast.makeText(
                    this,
                    "Način prikaza je shranjen.",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
