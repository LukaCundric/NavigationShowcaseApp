package si.mojglas.navigationshowcaseapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import si.mojglas.navigationshowcaseapp.model.TechItem;
import si.mojglas.navigationshowcaseapp.storage.TechItemStorage;

public class AddEditActivity extends AppCompatActivity {

    private EditText etTitle;
    private EditText etSubtitle;
    private EditText etDescription;
    private EditText etExtraInfo;

    private Spinner spCategory;

    private Button btnSave;
    private Button btnCancel;

    private boolean isEditMode = false;
    private String originalTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_edit);

        // Povezava gradnikov
        etTitle = findViewById(R.id.etTitle);
        etSubtitle = findViewById(R.id.etSubtitle);
        etDescription = findViewById(R.id.etDescription);
        etExtraInfo = findViewById(R.id.etExtraInfo);

        spCategory = findViewById(R.id.spCategory);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        // Možnosti kategorij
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

        // Preverimo, ali urejamo obstoječi element
        isEditMode = getIntent().getBooleanExtra("edit_mode", false);

        if (isEditMode) {
            nastaviUrejanje();
        }

        // Gumb za shranjevanje
        btnSave.setOnClickListener(v -> shraniElement());

        // Gumb za preklic
        btnCancel.setOnClickListener(v -> finish());
    }

    // Napolnimo obrazec s podatki elementa
    private void nastaviUrejanje() {

        originalTitle = getIntent().getStringExtra("title");

        etTitle.setText(originalTitle);

        etSubtitle.setText(
                getIntent().getStringExtra("subtitle")
        );

        etDescription.setText(
                getIntent().getStringExtra("description")
        );

        etExtraInfo.setText(
                getIntent().getStringExtra("extraInfo")
        );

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

        // Preverjanje obveznih polj
        if (title.isEmpty()) {
            etTitle.setError("Vnesi ime tehnologije");
            etTitle.requestFocus();
            return;
        }

        if (subtitle.isEmpty()) {
            etSubtitle.setError("Vnesi podnaslov");
            etSubtitle.requestFocus();
            return;
        }

        if (description.isEmpty()) {
            etDescription.setError("Vnesi opis");
            etDescription.requestFocus();
            return;
        }

        if (extraInfo.isEmpty()) {
            etExtraInfo.setError("Vnesi dodatne informacije");
            etExtraInfo.requestFocus();
            return;
        }

        // Ustvarimo objekt
        TechItem item = new TechItem(
                title,
                subtitle,
                description,
                category,
                extraInfo,
                android.R.drawable.ic_menu_info_details
        );

        if (isEditMode) {

            // Posodobimo obstoječi element
            boolean updated = TechItemStorage.updateItem(
                    this,
                    originalTitle,
                    item
            );

            if (updated) {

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
                        "Elementa ni bilo mogoče najti.",
                        Toast.LENGTH_SHORT
                ).show();
            }

        } else {

            // Dodamo nov element
            TechItemStorage.addItem(this, item);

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
