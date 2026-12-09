package com.example.seminar10;

import android.graphics.Bitmap;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "preparate") //practic ii zicem sa creeze o baza de date cu numele preparate
public class Poza {

    @PrimaryKey(autoGenerate = true)
    private int id;//ii da automat fiecarui preparat un numar de ordine unic ca sa nu se incurce in ele

    //apoi punem coloanele in tabel
    private String descriere;
    private String linkImagine;
    private String linkPagina;

    //ii spunem sa ignore imaginea propriu zisa, doar se incarca pe ecran din link;
    @Ignore
    private Bitmap imagine;

    // Constructor folosit de Room pentru baza de date
    public Poza(String descriere, String linkImagine, String linkPagina) {
        this.descriere = descriere;
        this.linkImagine = linkImagine;
        this.linkPagina = linkPagina;
    }

    //  ca sa nu dea eroare in ImaginiActivity
    @Ignore
    public Poza(String descriere, Bitmap imagine, String linkPagina) {
        this.descriere = descriere;
        this.imagine = imagine;
        this.linkPagina = linkPagina;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public String getLinkImagine() {
        return linkImagine;
    }

    public void setLinkImagine(String linkImagine) {
        this.linkImagine = linkImagine;
    }

    public String getLinkPagina() {
        return linkPagina;
    }

    public void setLinkPagina(String linkPagina) {
        this.linkPagina = linkPagina;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public void setImagine(Bitmap imagine) {
        this.imagine = imagine;
    }

    //transforma datele despre poza in text
    @Override
    public String toString() {
        return descriere + ";" + linkImagine + ";" + linkPagina;
    }
}