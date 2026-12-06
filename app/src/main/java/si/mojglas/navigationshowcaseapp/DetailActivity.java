package si.mojglas.navigationshowcaseapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView txtDetailTitle;
    TextView txtDetailDescription;
    ImageView imgDetailIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_detail);

        // Povezava gradnikov z XML
        txtDetailTitle = findViewById(R.id.txtDetailTitle);
        txtDetailDescription = findViewById(R.id.txtDetailDescription);
        imgDetailIcon = findViewById(R.id.imgDetailIcon);

        // Preberemo podatke iz prejšnjega zaslona
        String title = getIntent().getStringExtra("title");
        String description = getIntent().getStringExtra("description");
        int icon = getIntent().getIntExtra(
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
    }
}
