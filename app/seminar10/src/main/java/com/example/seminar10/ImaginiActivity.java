package com.example.seminar10;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ImaginiActivity extends AppCompatActivity {

    List<Poza> lista;
    List<Bitmap> imagini = new ArrayList<>();
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_imagini);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Aducem toate inregistrarile salvate in baza de date
        db = AppDatabase.getInstance(getApplicationContext());
        List<Poza> pozeDinDb = db.pozaDao().getAll();

        List<String> linkuriImagini = new ArrayList<>();
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT4CfR7YAmvoAhtrkE2l9H7d9lfuUYrAThL0IE4Ihh1ng&s=10");
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQPeyKYFgRL0nK-P-nplPwbFKYjSlOslcfH1lyySCRj-A&s=10");
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQj8d0JUq3JrERlTyeVGPW3wBM0nH_KqQgjXYy2h7HJ2w&s=10");
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRJSZfZSF6uzJmGk-gGtcaM4YuhZemcpodka6N-OcDNcg&s");
        linkuriImagini.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQn7vyXfntrTyfZRo1svYZA1rtOr12vLmSJhWnP9LHY7w&s=10");

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                // Descarcam cele 5 imagini initiale
                for (String link : linkuriImagini) {
                    imagini.add(descarcaBitmap(link));
                }

                // 2. Descarcam imaginile si pentru obiectele aduse din baza de date
                for (Poza p : pozeDinDb) {
                    Bitmap bmp = descarcaBitmap(p.getLinkImagine());
                    p.setImagine(bmp);
                }

                Log.d("IMAGINI", "descarcate: " + imagini.size());
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista = new ArrayList<>();
                        lista.add(new Poza("Supă", imagini.get(0), "https://en.wikipedia.org/wiki/Soup"));
                        lista.add(new Poza("Paste", imagini.get(1), "https://en.wikipedia.org/wiki/Pasta"));
                        lista.add(new Poza("Salată", imagini.get(2), "https://en.wikipedia.org/wiki/Salad"));
                        lista.add(new Poza("Pește", imagini.get(3), "https://en.wikipedia.org/wiki/Fish_as_food"));
                        lista.add(new Poza("Burger", imagini.get(4), "https://en.wikipedia.org/wiki/Hamburger"));

                        // 3. Adaugam obiectele din baza de date in lista afisata in ListView
                        lista.addAll(pozeDinDb);

                        ListView lv = findViewById(R.id.imagini);
                        PozaAdapter adapter = new PozaAdapter(getApplicationContext(), R.layout.item_poza, lista);
                        lv.setAdapter(adapter);

                        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                                Intent it = new Intent(ImaginiActivity.this, WebViewActivity.class);
                                it.putExtra("link", lista.get(i).getLinkPagina());
                                startActivity(it);
                            }
                        });
                    }
                });
            }
        });
    }

    private Bitmap descarcaBitmap(String link) {
        HttpURLConnection con = null;
        try {
            URL url = new URL(link);
            con = (HttpURLConnection) url.openConnection();
            InputStream is = con.getInputStream();
            return BitmapFactory.decodeStream(is);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (con != null) {
                con.disconnect();
            }
        }
    }
}