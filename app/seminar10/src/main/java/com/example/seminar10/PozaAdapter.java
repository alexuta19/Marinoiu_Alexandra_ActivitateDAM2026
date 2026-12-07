package com.example.seminar10;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class PozaAdapter extends BaseAdapter {
    private Context context;
    private int resursa;
    private List<Poza> lista;

    public PozaAdapter(Context context, int resursa, List<Poza> lista) {

        this.context = context;
        this.resursa = resursa;
        this.lista = lista;
    }
    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(resursa, parent, false);

        ImageView imgPoza = view.findViewById(R.id.imgPoza);
        TextView txtDescriere = view.findViewById(R.id.txtDescriere);

        Poza poza = lista.get(position);
        txtDescriere.setText(poza.getDescriere());
        imgPoza.setImageBitmap(poza.getImagine());
        return view;
    }
}
