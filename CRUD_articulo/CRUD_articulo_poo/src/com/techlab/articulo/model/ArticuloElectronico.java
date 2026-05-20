package com.techlab.articulo.model;

public class ArticuloElectronico extends Articulo {

    //atributos propios
    private int garantiaMeses;

    //constructor
    public ArticuloElectronico(int cod, String name, double price, Categoria categ, int garanMeses){
        super(cod, name, price, categ);
        this.garantiaMeses = garanMeses;
    }

    //getters y setters propios
    public int getGarantiaMeses(){
        return garantiaMeses;
    }

    public void setGarantiaMeses(int meses){
        this.garantiaMeses = meses;
    }

    @Override
    public String getTipoArticulo(){
        return "Electronico";
    }

    @Override
    public String getDetalleEspecifico(){
        return "Garantia: " + garantiaMeses + " meses";
    }

    public String nroTelMesaDeAyudaParaReclamos(){
        return "0800-123-4567";
    }

    @Override
    public String toString(){
        return super.toString() + "[subtipo electronico]";
    }

    @Override
    public double calcularPrecioFinal(){
        if(garantiaMeses > 12){
            return getPrecio() * 1.10;
        }
        return getPrecio();
    }
}
