package com.anmaoff.recycleview.modelo;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class Conexion extends SQLiteOpenHelper {

    private Context context;
    private static final String BD = "Inventario.DB";
    private static final int version = 2;

    public Conexion(@Nullable Context context) {
        super(context, BD, null, version);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String query = "CREATE TABLE registro (Clave INT PRIMARY KEY, Name TEXT, Cantidad INT, Precio DOUBLE, Categoria TEXT, Descripcion TEXT, Responsable TEXT)";
        db.execSQL(query);

        db.execSQL("CREATE TABLE categorias (Clave INT PRIMARY KEY, Nombre TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        // Versión 2: se agrega la tabla categorias sin borrar los productos
        if (oldVersion < 2) {
            db.execSQL("CREATE TABLE IF NOT EXISTS categorias (Clave INT PRIMARY KEY, Nombre TEXT)");
        }

    }

    public boolean agregar(producto producto) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("Clave", producto.getClave());
        values.put("Name", producto.getName());
        values.put("Cantidad", producto.getCantidad());
        values.put("Precio", producto.getPrecio());
        values.put("Categoria", producto.getCategoria());
        values.put("Descripcion", producto.getDescripcion());
        values.put("Responsable", producto.getResponsable());

        return db.insert("registro", null, values) != -1;

    }

    public boolean actualizar(producto producto) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("Name", producto.getName());
        values.put("Cantidad", producto.getCantidad());
        values.put("Precio", producto.getPrecio());
        values.put("Categoria", producto.getCategoria());
        values.put("Descripcion", producto.getDescripcion());
        values.put("Responsable", producto.getResponsable());

        int resultado = db.update("registro", values, "Clave = ?",
                new String[]{String.valueOf(producto.getClave())});

        return resultado > 0;
    }

    public Cursor consultar() {

        String query = "Select * from registro";
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = null;

        if (cursor == null) {
            cursor = db.rawQuery(query, null);

        }

        return cursor;

    }

    // CORREGIDO: antes estaba "Clave = ?" + producto.getClave() (SQL inválido)
    public boolean eliminar(producto producto) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("registro", "Clave = ?",
                new String[]{String.valueOf(producto.getClave())});
        return resultado > 0;
    }

    // ---------------- CATEGORIAS ----------------

    public boolean agregarCategoria(MdlCategoria c) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("Clave", c.getClave());
        values.put("Nombre", c.getNombre());
        return db.insert("categorias", null, values) != -1;
    }

    public Cursor consultarCategorias() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM categorias", null);
    }

    public boolean actualizarCategoria(MdlCategoria c) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("Nombre", c.getNombre());
        int resultado = db.update("categorias", values, "Clave = ?",
                new String[]{String.valueOf(c.getClave())});
        return resultado > 0;
    }

    public boolean eliminarCategoria(MdlCategoria c) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("categorias", "Clave = ?",
                new String[]{String.valueOf(c.getClave())});
        return resultado > 0;
    }

}
