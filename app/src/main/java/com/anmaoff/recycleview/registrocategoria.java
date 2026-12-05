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

public class registrocategoria extends AppCompatActivity {

    EditText txtClaveCat, txtNombreCat;
    Button btnGuardarCat;
    Conexion conexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registrocategoria);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtClaveCat = findViewById(R.id.txtClaveCat);
        txtNombreCat = findViewById(R.id.txtNombreCat);
        btnGuardarCat = findViewById(R.id.btnGuardarCat);
        conexion = new Conexion(this);

        btnGuardarCat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String clave = txtClaveCat.getText().toString().trim();
                String nombre = txtNombreCat.getText().toString().trim();

                if (clave.isEmpty() || nombre.isEmpty()) {
                    Toast.makeText(registrocategoria.this,
                            "Llena todos los campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    MdlCategoria c = new MdlCategoria(Integer.parseInt(clave), nombre);
                    if (conexion.agregarCategoria(c)) {
                        Toast.makeText(registrocategoria.this,
                                "Categoría guardada", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(registrocategoria.this,
                                "La clave ya existe", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(registrocategoria.this,
                            "La clave debe ser un número", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
