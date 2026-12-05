package com.anmaoff.recycleview;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.anmaoff.recycleview.modelo.Conexion;
import com.anmaoff.recycleview.modelo.producto;

import java.util.ArrayList;

public class registro extends AppCompatActivity {

    EditText txtClave, txtCantidad, txtPrecio, txtName, txtDescripcion, txtResponsable;
    Spinner spCategoria;
    Button btnGuardar;
    Conexion conexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro);

        conexion = new Conexion(this);

        txtClave = findViewById(R.id.txtClave2);
        txtCantidad = findViewById(R.id.txtCantidad2);
        txtPrecio = findViewById(R.id.txtPrecio2);
        txtName = findViewById(R.id.txtName2);
        spCategoria = findViewById(R.id.spCategoria);
        txtDescripcion = findViewById(R.id.txtDescripcion2);
        txtResponsable = findViewById(R.id.txtResponsable2);
        btnGuardar = findViewById(R.id.btnActualizar);

        prepararDatosCategoria();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (spCategoria.getSelectedItem() == null) {
                        Toast.makeText(registro.this,
                                "Primero registra una categoría",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    producto producto = new producto();

                    producto.setClave(Integer.parseInt(txtClave.getText().toString().trim()));
                    producto.setCantidad(Integer.parseInt(txtCantidad.getText().toString().trim()));
                    producto.setPrecio(Double.parseDouble(txtPrecio.getText().toString().trim()));
                    producto.setName(txtName.getText().toString().trim());
                    producto.setCategoria(spCategoria.getSelectedItem().toString());
                    producto.setDescripcion(txtDescripcion.getText().toString().trim());
                    producto.setResponsable(txtResponsable.getText().toString().trim());

                    if (conexion.agregar(producto)) {
                        Toast.makeText(registro.this, "Producto guardado", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(registro.this, "La clave ya existe", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(registro.this,
                            "Revisa que Clave, Cantidad y Precio sean números válidos",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Llena el Spinner con las categorías registradas en la base de datos
    void prepararDatosCategoria() {
        ArrayList<String> nombresCat = new ArrayList<String>();

        Cursor cursor = conexion.consultarCategorias();
        if (cursor.getCount() != 0) {
            while (cursor.moveToNext()) {
                nombresCat.add(cursor.getString(1));
            }
        }
        cursor.close();

        ArrayAdapter<String> adaptador = new ArrayAdapter<String>(
                getApplicationContext(),
                android.R.layout.simple_spinner_dropdown_item,
                nombresCat);
        spCategoria.setAdapter(adaptador);
    }
}
