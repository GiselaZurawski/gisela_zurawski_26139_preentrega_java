package com.techlab.articulo.model;

public class ArticuloAlimenticio extends Articulo {

    //atributo propio
    private int diasParaVencimiento;

    //constructor
    public ArticuloAlimenticio(int codigo, String nombre, double precio, Categoria categoria, int diasVto){
        super(codigo, nombre, precio, categoria);
        this.diasParaVencimiento = diasVto;
    }

    //getters y setters
    public int getDiasParaElVencimiento(){
        return diasParaVencimiento;
    }

    public void setDiasParaElVencimiento(int diasVto){
        this.diasParaVencimiento = diasVto;
    }

    //metodos abstractos
    @Override
    public String getTipoArticulo(){
        return "Alimenticio";
    }

    @Override
    public String getDetalleEspecifico(){
        return "dias para el vencimiento";
    }

    @Override
    public String toString(){
        return super.toString() + "[subtipo alimenticio]";
    }

    @Override
    public double calcularPrecioFinal(){
        if(diasParaVencimiento <=3){
            return getPrecio() * 0.80;
        }

        if(diasParaVencimiento <=7){
            return getPrecio() * 0.90;
        }

        return getPrecio();
    }

}
