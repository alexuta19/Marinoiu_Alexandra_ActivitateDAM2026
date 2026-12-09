package com.example.seminar10;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class AdaugaPozaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_poza);

        EditText etDescriere = findViewById(R.id.etDescriere);
        EditText etLinkImagine = findViewById(R.id.etLinkImagine);
        EditText etLinkPagina = findViewById(R.id.etLinkPagina);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String descriere = etDescriere.getText().toString().trim();
                String linkImg = etLinkImagine.getText().toString().trim();
                String linkPag = etLinkPagina.getText().toString().trim();

                if (descriere.isEmpty() || linkImg.isEmpty() || linkPag.isEmpty()) {
                    Toast.makeText(AdaugaPozaActivity.this, "Completează toate câmpurile!", Toast.LENGTH_SHORT).show();
                    return;
                }

                //  creeaza obiectul si il salveaza in baza de date Room
                Poza pozaNoua = new Poza(descriere, linkImg, linkPag);
                AppDatabase.getInstance(getApplicationContext()).pozaDao().insert(pozaNoua);

                // salvam obiectul si in fisier (il adaugam la finalul fisierului)
                try {
                    FileOutputStream fos = openFileOutput("preparate.txt", MODE_APPEND);
                    //preparate txt e numele fisierului in care vor fi introduse datele, el e creat daca nu exista
                    //mode append inseamna ca nu se rescrie fisierul mereu cand il deschidem

                    OutputStreamWriter osw = new OutputStreamWriter(fos);
                    BufferedWriter bw = new BufferedWriter(osw);
                    //ne da metodele newline sau write
                    bw.write(pozaNoua.toString());
                    //adauga in fisier linia de text despre poza
                    bw.newLine(); //adauga linie noua in fisier si dupa inchide fisierul
                    bw.close();
                } catch (IOException e) {
                    e.printStackTrace(); //daca da eroare si nu merge o sa apara in log cat
                }

                Toast.makeText(AdaugaPozaActivity.this, "Salvat în baza de date!", Toast.LENGTH_SHORT).show();
                finish(); // Inchide ecranul si revine la MainActivity
            }
        });
    }
}