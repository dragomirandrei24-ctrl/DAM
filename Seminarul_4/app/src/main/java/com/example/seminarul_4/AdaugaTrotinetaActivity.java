package com.example.seminarul_4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class AdaugaTrotinetaActivity extends AppCompatActivity {

    private EditText etModel;
    private EditText etAutonomie;
    private Switch swPliabila;
    private RadioGroup rgFrana;
    private Spinner spCategorie;
    private RatingBar rbRating;
    private CheckBox cbLumini;
    private CheckBox cbSuport;
    private CheckBox cbCasca;
    private Button btnSalveaza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_trotineta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etModel = findViewById(R.id.etModel);
        etAutonomie = findViewById(R.id.etAutonomie);
        swPliabila = findViewById(R.id.swPliabila);
        rgFrana = findViewById(R.id.rgFrana);
        spCategorie = findViewById(R.id.spCategorie);
        rbRating = findViewById(R.id.rbRating);
        cbLumini = findViewById(R.id.cbLumini);
        cbSuport = findViewById(R.id.cbSuport);
        cbCasca = findViewById(R.id.cbCasca);
        btnSalveaza = findViewById(R.id.btnSalveaza);

        ArrayAdapter<Trotineta.CategorieTrotineta> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                Trotineta.CategorieTrotineta.values()
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategorie.setAdapter(adapter);

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String model = etModel.getText().toString().trim();
                String autonomieStr = etAutonomie.getText().toString().trim();

                if (model.isEmpty() || autonomieStr.isEmpty()) {
                    Toast.makeText(AdaugaTrotinetaActivity.this, getString(R.string.eroare_date), Toast.LENGTH_SHORT).show();
                    return;
                }

                int autonomie = Integer.parseInt(autonomieStr);
                boolean pliabila = swPliabila.isChecked();

                int selectedId = rgFrana.getCheckedRadioButtonId();
                RadioButton rbSelectat = findViewById(selectedId);
                String tipFrana = rbSelectat != null ? rbSelectat.getText().toString() : "";

                Trotineta.CategorieTrotineta categorie = (Trotineta.CategorieTrotineta) spCategorie.getSelectedItem();
                float rating = rbRating.getRating();

                List<String> dotariList = new ArrayList<>();
                if (cbLumini.isChecked()) {
                    dotariList.add(cbLumini.getText().toString());
                }
                if (cbSuport.isChecked()) {
                    dotariList.add(cbSuport.getText().toString());
                }
                if (cbCasca.isChecked()) {
                    dotariList.add(cbCasca.getText().toString());
                }
                String[] dotari = dotariList.toArray(new String[0]);

                Trotineta trotineta = new Trotineta(model, autonomie, pliabila, tipFrana, categorie, rating, dotari);

                Intent intent = new Intent();
                intent.putExtra("TROTINETA", trotineta);
                setResult(RESULT_OK, intent);
                finish();
            }
        });
    }
}
