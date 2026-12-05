package com.anmaoff.recycleview;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.anmaoff.recycleview.modelo.Conexion;
import com.anmaoff.recycleview.modelo.producto;

import java.util.ArrayList;

public class Actualizar extends AppCompatActivity {

    EditText txtMClave, txtMCantidad, txtMPrecio, txtMName, txtMDescripcion, txtMResponsable;
    Spinner spCategoria;
    Button btnActualizar, btnEliminar;
    Conexion conexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_actualizar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        conexion = new Conexion(this);

        txtMClave = findViewById(R.id.txtClave2);
        txtMCantidad = findViewById(R.id.txtCantidad2);
        txtMPrecio = findViewById(R.id.txtPrecio2);
        txtMName = findViewById(R.id.txtName2);
        spCategoria = findViewById(R.id.spCategoria);
        txtMDescripcion = findViewById(R.id.txtDescripcion2);
        txtMResponsable = findViewById(R.id.txtResponsable2);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnEliminar = findViewById(R.id.btnEliminar);

        txtMClave.setText(getIntent().getStringExtra("Clave"));
        txtMCantidad.setText(getIntent().getStringExtra("Cantidad"));
        txtMPrecio.setText(getIntent().getStringExtra("Precio"));
        txtMName.setText(getIntent().getStringExtra("Name"));
        txtMDescripcion.setText(getIntent().getStringExtra("Descripcion"));
        txtMResponsable.setText(getIntent().getStringExtra("Responsable"));

        txtMClave.setEnabled(false);

        prepararDatosCategoria();

        // ELIMINAR
        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    producto producto = new producto();

                    // Para eliminar solo se necesita la clave
                    producto.setClave(Integer.parseInt(txtMClave.getText().toString().trim()));

                    boolean eliminado = conexion.eliminar(producto);

                    if (eliminado) {
                        Toast.makeText(Actualizar.this, "Producto eliminado", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(Actualizar.this, "No se encontró el producto con clave " + producto.getClave(), Toast.LENGTH_SHORT).show();
                    }

                    finish();
                } catch (NumberFormatException e) {
                    Toast.makeText(Actualizar.this,
                            "La clave está vacía o no es válida",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // ACTUALIZAR
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (spCategoria.getSelectedItem() == null) {
                        Toast.makeText(Actualizar.this,
                                "No hay categorías registradas",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    producto producto = new producto();

                    producto.setClave(Integer.parseInt(txtMClave.getText().toString().trim()));
                    producto.setCantidad(Integer.parseInt(txtMCantidad.getText().toString().trim()));
                    producto.setPrecio(Double.parseDouble(txtMPrecio.getText().toString().trim()));
                    producto.setName(txtMName.getText().toString().trim());
                    producto.setCategoria(spCategoria.getSelectedItem().toString());
                    producto.setDescripcion(txtMDescripcion.getText().toString().trim());
                    producto.setResponsable(txtMResponsable.getText().toString().trim());

                    conexion.actualizar(producto);

                    Toast.makeText(Actualizar.this, "Producto actualizado", Toast.LENGTH_SHORT).show();
                    finish();
                } catch (NumberFormatException e) {
                    Toast.makeText(Actualizar.this,
                            "Revisa que Cantidad y Precio sean números válidos",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Llena el Spinner y selecciona la categoría que ya tenía el producto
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

        String actual = getIntent().getStringExtra("Categoria");
        int pos = adaptador.getPosition(actual);
        if (pos >= 0) {
            spCategoria.setSelection(pos);
        }
    }
}
