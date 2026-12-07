package com.example.seminarul_2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LifecycleTag";
    private Button buttonSecond;
    private Button buttonThird;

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

        Log.v(TAG, "onCreate() apelata");

        buttonSecond = findViewById(R.id.buttonSecond);
        buttonThird = findViewById(R.id.buttonThird);

        buttonSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("Mesaj", "Salut din activitatea 1");
                startActivity(intent);
            }
        });

        buttonThird.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
                startActivityForResult(intent, 5);
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i(TAG, "onStart() apelata");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume() apelata");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.w(TAG, "onPause() apelata");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.e(TAG, "onStop() apelata");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 5 && resultCode == RESULT_OK) {
            if (data != null) {
                String textPrimit = data.getStringExtra("Raspuns");
                Toast.makeText(this, "Primit din Activity3: " + textPrimit, Toast.LENGTH_LONG).show();
            }
        }
    }
}
