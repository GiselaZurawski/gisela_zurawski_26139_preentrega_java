package com.techlab.articulo.model;

import java.util.Scanner;
import java.util.ArrayList;

public class MenuCategoria {

    //A MEDIO HACER, ME FALTA TERMINAR

    public void mostrarMenuCategoria(){

        Scanner sc = new Scanner(System.in);
        ArrayList<Categoria> listaCategorias= new ArrayList<>();

        int opcion;

        do{
            System.out.println("\n**********************************************");
            System.out.println("\n            MENU DE CATEGORIAS                ");
            System.out.println("\n**********************************************");
            System.out.println("\n1- Ingresar Categoria");
            System.out.println("\n2- Listar Categorias");
            System.out.println("\n3- Modificar Categoria");
            System.out.println("\n4- Eliminar Categoria");
            System.out.println("\n0- Salir del Menu");

            opcion = leerEntero(sc, "Elija una opcion");

            switch (opcion) {
                case 1:
                    ingresarCategoria(sc, "Ingrese el codigo de la nueva categoria");
                    break;
                case 2:
                    listarCategorias(listaCategorias);
                    break;
                case 3:
                    modificarCategoria(sc, "Ingrese el codigo de la categoria que desea modificar");
                    break;
                case 4:
                    eliminarCategoria(sc, "Ingrese el codigo de la categoria que desea eliminar");
                    break;
                case 0:
                    System.out.println("\nsaliendo del menu");
                    break;
                default:
                    System.out.println("\nDebe elegir una categoria valida");
            }

        }while(opcion !=0);
    }

}
