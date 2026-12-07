package com.example.seminarul_3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextInput;
    private Switch switchConfirmare;
    private Button buttonActualizeaza;
    private TextView textViewRezultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextInput = findViewById(R.id.editTextInput);
        switchConfirmare = findViewById(R.id.switchConfirmare);
        buttonActualizeaza = findViewById(R.id.buttonActualizeaza);
        textViewRezultat = findViewById(R.id.textViewRezultat);

        buttonActualizeaza.setEnabled(false);

        switchConfirmare.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                buttonActualizeaza.setEnabled(isChecked);
            }
        });

        buttonActualizeaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textIntrodus = editTextInput.getText().toString().trim();

                if (!textIntrodus.isEmpty()) {
                    textViewRezultat.setText(textIntrodus);
                    Toast.makeText(MainActivity.this, getString(R.string.toast_confirmare), Toast.LENGTH_SHORT).show();
                } else {
                    editTextInput.setError(getString(R.string.eroare_camp_gol));
                }
            }
        });
    }
}
