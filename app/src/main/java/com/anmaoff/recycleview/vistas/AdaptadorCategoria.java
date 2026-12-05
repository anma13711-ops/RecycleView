package com.anmaoff.recycleview.vistas;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.anmaoff.recycleview.R;
import com.anmaoff.recycleview.actualizarcategoria;

import java.util.ArrayList;

public class AdaptadorCategoria extends RecyclerView.Adapter<AdaptadorCategoria.Vista> {

    public Context context;
    private ArrayList<String> claves;
    private ArrayList<String> nombres;

    public AdaptadorCategoria(Context context, ArrayList<String> claves, ArrayList<String> nombres) {
        this.context = context;
        this.claves = claves;
        this.nombres = nombres;
    }

    @NonNull
    @Override
    public AdaptadorCategoria.Vista onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View v = inflater.inflate(R.layout.elemento_categoria, parent, false);
        return new Vista(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AdaptadorCategoria.Vista holder, int position) {
        holder.txtClaveCat.setText(claves.get(position));
        holder.txtNombreCat.setText(nombres.get(position));

        holder.fila.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                if (pos == RecyclerView.NO_POSITION) return;

                Intent intent = new Intent(context, actualizarcategoria.class);
                intent.putExtra("Clave", claves.get(pos));
                intent.putExtra("Nombre", nombres.get(pos));
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return nombres.size();
    }

    public class Vista extends RecyclerView.ViewHolder {

        TextView txtClaveCat, txtNombreCat;
        ConstraintLayout fila;

        public Vista(@NonNull View itemView) {
            super(itemView);
            txtClaveCat = itemView.findViewById(R.id.txtClaveCat);
            txtNombreCat = itemView.findViewById(R.id.txtNombreCat);
            fila = itemView.findViewById(R.id.filaCat);
        }
    }
}
