package com.example.seminarul_5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Date;

public class AdaugaProdusActivity extends AppCompatActivity {

    private EditText etDenumire;
    private EditText etCantitate;
    private CheckBox cbDisponibil;
    private Spinner spCategorie;
    private DatePicker dpDataExpirare;
    private Button btnSalveaza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_produs);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etDenumire = findViewById(R.id.etDenumire);
        etCantitate = findViewById(R.id.etCantitate);
        cbDisponibil = findViewById(R.id.cbDisponibil);
        spCategorie = findViewById(R.id.spCategorie);
        dpDataExpirare = findViewById(R.id.dpDataExpirare);
        btnSalveaza = findViewById(R.id.btnSalveaza);

        ArrayAdapter<Produs.CategorieProdus> adapterSpinner = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                Produs.CategorieProdus.values()
        );
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategorie.setAdapter(adapterSpinner);

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String denumire = etDenumire.getText().toString().trim();
                String cantitateStr = etCantitate.getText().toString().trim();

                if (denumire.isEmpty() || cantitateStr.isEmpty()) {
                    Toast.makeText(AdaugaProdusActivity.this, getString(R.string.eroare_campuri), Toast.LENGTH_SHORT).show();
                    return;
                }

                int cantitate = Integer.parseInt(cantitateStr);
                boolean disponibil = cbDisponibil.isChecked();
                Produs.CategorieProdus categorie = (Produs.CategorieProdus) spCategorie.getSelectedItem();

                Calendar calendar = Calendar.getInstance();
                calendar.set(dpDataExpirare.getYear(), dpDataExpirare.getMonth(), dpDataExpirare.getDayOfMonth());
                Date dataExpirare = calendar.getTime();

                Produs produs = new Produs(denumire, cantitate, disponibil, categorie, dataExpirare);

                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putParcelable("PRODUS", produs);
                intent.putExtras(bundle);
                setResult(RESULT_OK, intent);
                finish();
            }
        });
    }
}
