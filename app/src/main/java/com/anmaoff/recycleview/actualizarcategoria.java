package com.anmaoff.recycleview;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.anmaoff.recycleview.modelo.Conexion;
import com.anmaoff.recycleview.modelo.MdlCategoria;

public class actualizarcategoria extends AppCompatActivity {

    EditText txtClaveCat, txtNombreCat;
    Button btnActualizarCat, btnEliminarCat;
    Conexion conexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_actualizarcategoria);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtClaveCat = findViewById(R.id.txtClaveCat);
        txtNombreCat = findViewById(R.id.txtNombreCat);
        btnActualizarCat = findViewById(R.id.btnActualizarCat);
        btnEliminarCat = findViewById(R.id.btnEliminarCat);
        conexion = new Conexion(this);

        txtClaveCat.setText(getIntent().getStringExtra("Clave"));
        txtNombreCat.setText(getIntent().getStringExtra("Nombre"));
        txtClaveCat.setEnabled(false);

        btnActualizarCat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = txtNombreCat.getText().toString().trim();
                if (nombre.isEmpty()) {
                    Toast.makeText(actualizarcategoria.this,
                            "Escribe el nombre", Toast.LENGTH_SHORT).show();
                    return;
                }
                MdlCategoria c = new MdlCategoria(
                        Integer.parseInt(txtClaveCat.getText().toString()), nombre);
                if (conexion.actualizarCategoria(c)) {
                    Toast.makeText(actualizarcategoria.this,
                            "Categoría actualizada", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(actualizarcategoria.this,
                            "No se pudo actualizar", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnEliminarCat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MdlCategoria c = new MdlCategoria(
                        Integer.parseInt(txtClaveCat.getText().toString()), "");
                if (conexion.eliminarCategoria(c)) {
                    Toast.makeText(actualizarcategoria.this,
                            "Categoría eliminada", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(actualizarcategoria.this,
                            "No se pudo eliminar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
