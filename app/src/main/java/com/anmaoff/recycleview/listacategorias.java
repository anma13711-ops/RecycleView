package com.anmaoff.recycleview;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.anmaoff.recycleview.modelo.Conexion;
import com.anmaoff.recycleview.vistas.AdaptadorCategoria;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class listacategorias extends AppCompatActivity {

    RecyclerView listaCat;
    FloatingActionButton btnAgregarCat;
    Conexion conexion;
    ArrayList<String> claves;
    ArrayList<String> nombres;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listacategorias);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listaCat = findViewById(R.id.listaCat);
        btnAgregarCat = findViewById(R.id.btnAgregarCat);
        conexion = new Conexion(this);

        btnAgregarCat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(listacategorias.this, registrocategoria.class));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        claves = new ArrayList<String>();
        nombres = new ArrayList<String>();

        prepararDatos();

        listaCat.setAdapter(new AdaptadorCategoria(this, claves, nombres));
        listaCat.setLayoutManager(new LinearLayoutManager(this));
    }

    void prepararDatos() {
        Cursor cursor = conexion.consultarCategorias();
        if (cursor.getCount() != 0) {
            while (cursor.moveToNext()) {
                claves.add("" + cursor.getInt(0));
                nombres.add(cursor.getString(1));
            }
        }
        cursor.close();
    }
}
