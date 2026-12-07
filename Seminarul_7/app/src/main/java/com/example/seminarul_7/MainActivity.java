package com.example.seminarul_7;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private static final String URL_TEXT = "https://jsonplaceholder.typicode.com/posts/1";
    private static final String URL_IMAGE = "https://httpbin.org/image/png";

    private TextView textView;
    private ImageView imageView;
    private Button buttonDescarca;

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

        textView = findViewById(R.id.textView);
        imageView = findViewById(R.id.imageView);
        buttonDescarca = findViewById(R.id.buttonDescarca);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        buttonDescarca.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                executor.execute(() -> {
                    try {
                        String txt = downloadText(URL_TEXT);
                        Bitmap bitmap = downloadImage(URL_IMAGE);

                        handler.post(() -> {
                            textView.setText(txt);
                            imageView.setImageBitmap(bitmap);
                        });
                    } catch (Exception e) {
                        handler.post(() -> Toast.makeText(
                                MainActivity.this,
                                "Eroare la descarcare: " + e.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show());
                    }
                });
            }
        });
    }

    public static Bitmap downloadImage(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(5000);
        Bitmap bitmap = BitmapFactory.decodeStream(conn.getInputStream());
        conn.disconnect();
        return bitmap;
    }

    public static String downloadText(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);

        Scanner scanner = new Scanner(conn.getInputStream()).useDelimiter("\\A");
        String result = scanner.hasNext() ? scanner.next() : "";

        scanner.close();
        conn.disconnect();
        return result;
    }
}
