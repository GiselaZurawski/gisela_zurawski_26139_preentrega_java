package com.techlab.articulo.model;

import com.techlab.articulo.interfaces.Calculable;

public abstract class Articulo implements Calculable {

    //atributos
    private int codigo;
    private String nombre;
    private double precio;
    private Categoria categoria;

    //methods
    
    //constructor vacio
    public Articulo(){}

    //constructor con parametros
    public Articulo(int cod, String name, double price, Categoria categ){
        this.codigo = cod;
        this.nombre = name;
        this.precio = price;
        this.categoria = categ;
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

    public Categoria getCategoria(){
        return categoria;
    }

    public void setCategoria(Categoria categ){
        this.categoria = categ;
    }

    //metodo abstracto
    public abstract String getTipoArticulo();
    public abstract String getDetalleEspecifico();

    @Override
    public String toString(){
        return "Articulo {" + 
        "codigo= " + codigo +
        ", nombre= " + nombre +
        ", precio= " + precio +
        ", categoria= " + categoria.getNombre() +
        ", tipo= " + this.getTipoArticulo() +
        ", detalle= " + this.getDetalleEspecifico() +
        ", precio final= " + calcularPrecioFinal() +
        "}";
    }

}
