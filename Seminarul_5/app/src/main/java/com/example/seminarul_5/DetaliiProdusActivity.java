package com.example.seminarul_5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetaliiProdusActivity extends AppCompatActivity {

    private TextView tvDetaliiProdus;
    private Button btnInapoi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalii_produs);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvDetaliiProdus = findViewById(R.id.tvDetaliiProdus);
        btnInapoi = findViewById(R.id.btnInapoi);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            Produs produs = extras.getParcelable("PRODUS");
            if (produs != null) {
                tvDetaliiProdus.setText(produs.toString());
            }
        }

        btnInapoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
