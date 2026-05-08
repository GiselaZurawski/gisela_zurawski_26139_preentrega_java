package com.techlab.articulo.model;

public class Articulo {

    //atributos
    private int codigo;
    private String nombre;
    private double precio;

    //methods
    
    //constructor vacio
    public Articulo(){};

    //constructor con parametros
    public Articulo(int cod, String name, double price){
        this.codigo = cod;
        this.nombre = name;
        this.precio = price;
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

    public double getPrecio(){
        return precio;
    }

    public void setPrecio(double prec){
        this.precio = prec;
    }


}
