package com.techlab.articulo.model;

public class Categoria {

    //atributos
    int codigo;
    String nombre;
    String descripcion;

    //constructor vacio
    public Categoria(){
    };

    //constructor con parametros
    public Categoria(int cod, String name, String descrip){
        this.codigo = cod;
        this.nombre = name;
        this.descripcion = descrip;
    }

    //getters y setters
    public int getCodigo(){
        return codigo;
    }

    public void setCodigo(int cod){
        this.codigo = cod;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String name){
        this.nombre = name;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public void setDescripcion(String descr){
        this.descripcion = descr;
    }

    @Override
    public String toString(){
        return "Categoria{" +
            "codigo=" + codigo +
            ",nombre="  + nombre +
            ",descripcion=" + descripcion +
            "}";
    }
}
