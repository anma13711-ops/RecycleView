package com.anmaoff.recycleview.modelo;

public class MdlCategoria {
    private int clave;
    private String nombre;

    public MdlCategoria() {
    }

    public MdlCategoria(int clave, String nombre) {
        this.clave = clave;
        this.nombre = nombre;
    }

    public int getClave() {
        return clave;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
