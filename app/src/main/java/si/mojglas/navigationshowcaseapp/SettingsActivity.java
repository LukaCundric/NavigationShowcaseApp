package si.mojglas.navigationshowcaseapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {

    RadioGroup radioGroupTheme;
    TextView txtSettingsInfo;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_settings);

        // Povezava gradnikov z XML
        radioGroupTheme = findViewById(R.id.radioGroupTheme);
        txtSettingsInfo = findViewById(R.id.txtSettingsInfo);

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

        // Označimo trenutno izbrano temo
        if (savedTheme == AppCompatDelegate.MODE_NIGHT_YES) {
            radioGroupTheme.check(R.id.radioDark);
        } else {
            radioGroupTheme.check(R.id.radioLight);
        }

        // Poslušamo spremembe izbire teme
        radioGroupTheme.setOnCheckedChangeListener((group, checkedId) -> {

            int selectedTheme;

            if (checkedId == R.id.radioDark) {
                selectedTheme = AppCompatDelegate.MODE_NIGHT_YES;
            } else {
                selectedTheme = AppCompatDelegate.MODE_NIGHT_NO;
            }

            // Shranimo izbrano temo
            preferences.edit()
                    .putInt("theme", selectedTheme)
                    .apply();

            // Uporabimo izbrano temo
            AppCompatDelegate.setDefaultNightMode(selectedTheme);

            Toast.makeText(
                    this,
                    "Nastavitev teme je shranjena.",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Informacije o aplikaciji
        txtSettingsInfo.setText(
                "UserNavigation\n" +
                        "Različica: 1.0\n\n" +
                        "Aplikacija za spoznavanje računalniških tehnologij."
        );
    }
}
