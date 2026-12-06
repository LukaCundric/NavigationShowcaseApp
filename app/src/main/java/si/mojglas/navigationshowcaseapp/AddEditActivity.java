package si.mojglas.navigationshowcaseapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputLayout;

import si.mojglas.navigationshowcaseapp.model.TechItem;
import si.mojglas.navigationshowcaseapp.storage.TechItemStorage;
import si.mojglas.navigationshowcaseapp.utils.FavoriteManager;

public class AddEditActivity extends AppCompatActivity {

    private TextInputLayout tilTitle;
    private TextInputLayout tilSubtitle;
    private TextInputLayout tilDescription;
    private TextInputLayout tilExtraInfo;

    private EditText etTitle;
    private EditText etSubtitle;
    private EditText etDescription;
    private EditText etExtraInfo;

    private Spinner spCategory;

    private Button btnSave;
    private Button btnCancel;

    private MaterialToolbar toolbar;
    private AppBarLayout appBarLayout;

    private boolean isEditMode = false;

    private String originalTitle;
    private int originalIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_add_edit);

        appBarLayout = findViewById(R.id.appBarLayout);
        toolbar = findViewById(R.id.toolbar);
        View rootLayout = findViewById(R.id.rootLayout);

        ViewCompat.setOnApplyWindowInsetsListener(
                rootLayout, (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    if (appBarLayout != null) {
                        appBarLayout.setPadding(
                                0,
                                systemBars.top,
                                0,
                                0
                        );
                    }

                    v.setPadding(
                            systemBars.left,
                            0,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        tilTitle = findViewById(R.id.tilTitle);
        tilSubtitle = findViewById(R.id.tilSubtitle);
        tilDescription = findViewById(R.id.tilDescription);
        tilExtraInfo = findViewById(R.id.tilExtraInfo);

        etTitle = findViewById(R.id.etTitle);
        etSubtitle = findViewById(R.id.etSubtitle);
        etDescription = findViewById(R.id.etDescription);
        etExtraInfo = findViewById(R.id.etExtraInfo);

        spCategory = findViewById(R.id.spCategory);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        String[] categories = {
                "Komponente",
                "Programski jeziki",
                "Operacijski sistemi"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spCategory.setAdapter(adapter);

        isEditMode = getIntent().getBooleanExtra("edit_mode", false);

        if (isEditMode) {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Uredi tehnologijo");
            }
            nastaviUrejanje();
        } else {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Dodaj tehnologijo");
            }
        }

        btnSave.setOnClickListener(v -> shraniElement());

        btnCancel.setOnClickListener(v -> finish());
    }

    // Napolnimo obrazec s podatki
    private void nastaviUrejanje() {

        originalTitle = getIntent().getStringExtra("originalTitle");

        if (originalTitle == null || originalTitle.isEmpty()) {
            originalTitle = getIntent().getStringExtra("title");
        }

        originalIcon = getIntent().getIntExtra(
                "icon",
                android.R.drawable.ic_menu_info_details
        );

        etTitle.setText(getIntent().getStringExtra("title"));
        etSubtitle.setText(getIntent().getStringExtra("subtitle"));
        etDescription.setText(getIntent().getStringExtra("description"));
        etExtraInfo.setText(getIntent().getStringExtra("extraInfo"));

        String category = getIntent().getStringExtra("category");

        if (category != null) {

            for (int i = 0; i < spCategory.getCount(); i++) {

                if (spCategory.getItemAtPosition(i)
                        .toString().equals(category)) {

                    spCategory.setSelection(i);
                    break;
                }
            }
        }

        btnSave.setText("Shrani spremembe");
    }

    // Shranimo nov ali urejen element
    private void shraniElement() {

        String title = etTitle.getText().toString().trim();
        String subtitle = etSubtitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String extraInfo = etExtraInfo.getText().toString().trim();

        String category = spCategory.getSelectedItem().toString();

        if (title.isEmpty()) {
            tilTitle.setError("Vnesi ime tehnologije");
            etTitle.requestFocus();
            return;
        } else {
            tilTitle.setError(null);
        }

        if (subtitle.isEmpty()) {
            tilSubtitle.setError("Vnesi podnaslov");
            etSubtitle.requestFocus();
            return;
        } else {
            tilSubtitle.setError(null);
        }

        if (description.isEmpty()) {
            tilDescription.setError("Vnesi opis");
            etDescription.requestFocus();
            return;
        } else {
            tilDescription.setError(null);
        }

        if (extraInfo.isEmpty()) {
            tilExtraInfo.setError("Vnesi dodatne informacije");
            etExtraInfo.requestFocus();
            return;
        } else {
            tilExtraInfo.setError(null);
        }

        int icon = isEditMode
                ? originalIcon
                : android.R.drawable.ic_menu_info_details;

        TechItem item = new TechItem(
                title,
                subtitle,
                description,
                category,
                extraInfo,
                icon
        );

        if (isEditMode) {

            boolean updated = TechItemStorage.updateItem(
                    this,
                    originalTitle,
                    item
            );

            if (updated) {

                // Posodobimo tudi priljubljeni element
                FavoriteManager favoriteManager =
                        new FavoriteManager(this);

                favoriteManager.updateFavorite(
                        originalTitle,
                        item
                );

                Toast.makeText(
                        this,
                        "Tehnologija je bila posodobljena.",
                        Toast.LENGTH_SHORT
                ).show();

                setResult(RESULT_OK);
                finish();

            } else {

                Toast.makeText(
                        this,
                        "Elementa ni bilo mogoče posodobiti.",
                        Toast.LENGTH_SHORT
                ).show();
            }

        } else {

            boolean added = TechItemStorage.addItem(this, item);

            if (!added) {
                tilTitle.setError("Tehnologija s tem imenom že obstaja.");
                etTitle.requestFocus();
                return;
            }

            Toast.makeText(
                    this,
                    "Tehnologija je bila uspešno dodana.",
                    Toast.LENGTH_SHORT
            ).show();

            setResult(RESULT_OK);
            finish();
        }
    }
}
