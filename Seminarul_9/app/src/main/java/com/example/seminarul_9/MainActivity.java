package com.example.seminarul_9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Xml;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

import java.io.StringReader;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private EditText etUrl;
    private Button btnIncarca;
    private ListView listView;
    private List<Motocicleta> listaMotociclete;
    private ArrayAdapter<Motocicleta> adapter;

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

        etUrl = findViewById(R.id.etUrl);
        btnIncarca = findViewById(R.id.btnIncarca);
        listView = findViewById(R.id.listView);

        listaMotociclete = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaMotociclete);
        listView.setAdapter(adapter);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        btnIncarca.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String urlText = etUrl.getText().toString().trim();
                if (urlText.isEmpty()) {
                    etUrl.setError(getString(R.string.eroare_url));
                    return;
                }

                executor.execute(() -> {
                    try {
                        String raw = downloadText(urlText);
                        List<Motocicleta> parsed;
                        if (raw.trim().startsWith("<")) {
                            parsed = parsareXml(raw);
                        } else {
                            parsed = parsareJsonClasic(raw);
                        }

                        handler.post(() -> {
                            listaMotociclete.clear();
                            if (parsed != null) {
                                listaMotociclete.addAll(parsed);
                            }
                            adapter.notifyDataSetChanged();
                            Toast.makeText(
                                    MainActivity.this,
                                    "Elemente incarcate: " + listaMotociclete.size(),
                                    Toast.LENGTH_SHORT
                            ).show();
                        });
                    } catch (Exception e) {
                        handler.post(() -> Toast.makeText(
                                MainActivity.this,
                                "Eroare la incarcare: " + e.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show());
                    }
                });
            }
        });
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

    public static List<Motocicleta> parsareJsonClasic(String jsonText) throws Exception {
        List<Motocicleta> lista = new ArrayList<>();
        JSONArray array = new JSONArray(jsonText);

        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);

            String model = obj.getString("model");
            int an = obj.getInt("an");
            boolean asigurata = obj.getBoolean("asigurata");

            lista.add(new Motocicleta(model, an, asigurata));
        }
        return lista;
    }

    public static List<Motocicleta> parsareJsonGson(String jsonText) {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<Motocicleta>>() {}.getType();
        return gson.fromJson(jsonText, listType);
    }

    public static List<Motocicleta> parsareXml(String xmlText) throws Exception {
        List<Motocicleta> lista = new ArrayList<>();
        XmlPullParser parser = Xml.newPullParser();
        parser.setInput(new StringReader(xmlText));

        Motocicleta motoCurenta = null;
        String textCurent = "";
        int event = parser.getEventType();
        while (event != XmlPullParser.END_DOCUMENT) {
            String tag = parser.getName();
            if (event == XmlPullParser.START_TAG && "moto".equals(tag)) {
                motoCurenta = new Motocicleta();
            } else if (event == XmlPullParser.TEXT) {
                textCurent = parser.getText();
            } else if (event == XmlPullParser.END_TAG && motoCurenta != null) {
                if ("model".equals(tag)) {
                    motoCurenta.setModel(textCurent);
                } else if ("an".equals(tag)) {
                    motoCurenta.setAn(Integer.parseInt(textCurent.trim()));
                } else if ("asigurata".equals(tag)) {
                    motoCurenta.setAsigurata(Boolean.parseBoolean(textCurent.trim()));
                } else if ("moto".equals(tag)) {
                    lista.add(motoCurenta);
                }
            }
            event = parser.next();
        }
        return lista;
    }
}
