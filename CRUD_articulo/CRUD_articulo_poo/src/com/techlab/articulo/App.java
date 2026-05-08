package com.techlab.articulo;

import java.util.Scanner;
import java.util.ArrayList;
import com.techlab.articulo.model.Articulo;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner sc = new Scanner(System.in); 
        ArrayList<Articulo> listaArticulos = new ArrayList<>();
        int opcion; //opcion del menu

        do{
            System.out.println("\n====================================");
            System.out.println("\nMENU DE OPCIONES DE ARTICULO");
            System.out.println("\n====================================");
            System.out.println("1-Ingresar Articulo");
            System.out.println("2-Listar Articulos");
            System.out.println("3-Consultar un Articulo");
            System.out.println("4-Modificar un Articulo");
            System.out.println("5-Eliminar un Articulo");
            System.out.println("0-Salir");
            System.out.println("======================================");

            opcion = leerEntero(sc, "Ingrese una opcion");
            
            switch(opcion) {
                case 1:
                    ingresarArticulo(sc, listaArticulos);
                    break;
                case 2:
                    listarArticulos(listaArticulos);
                    break;
                case 3:
                    consultarArticulo(sc, listaArticulos);
                    break;
                case 4:
                    modificarArticulo(sc, listaArticulos);
                    break;
                case 5:
                    elimminarArticulo(sc, listaArticulos);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema");
                default:
                    System.out.println("\nERROR! La opcion ingresada no es valida");
            }
        }while(opcion !=0);

        sc.close();
    }

        //METODOS:

        //INGRESAR UN ARTICULO
        public static void ingresarArticulo(Scanner sc, ArrayList<Articulo> lista){

            System.out.println("\nINGRESAR ARTICULO");
            int cod = leerEntero(sc, "Ingrese el codigo del articulo");

            if(buscarArticuloPorCodigo(lista, cod)!=null){
                System.out.println("Ya existe un articulo con ese codigo");
                return;
            }

            String nombre = leerTextoNoVacio(sc, "Ingrese el nombre del articulo");

            double precio = leerDoubleNoNegativo(sc, "Ingrese el precio del articulo");

            Articulo art = new Articulo(cod, nombre, precio);
            lista.add(art);

            System.out.println("Articulo ingresado correctamente");
        }

        //LISTAR ARTICULOS
        public static void listarArticulos(ArrayList<Articulo> lista){

            System.out.println("\nLISTAR ARTICULOS");
            if(lista.isEmpty()){
                System.out.println("No hay articulos cargados");
                return;
            }
            
            for(Articulo art: lista){
                System.out.println(art.toString());
            }
               
        }

        //CONSULTAR ARTICULO
        public static void consultarArticulo(Scanner sc, ArrayList<Articulo> lista){
            System.out.println("\nCONSULTAR ARTICULO");
            if(lista.isEmpty()){
                System.out.println("No hay articulos cargados");
                return;
            }

            int cod = leerEntero(sc, "Ingrese el codigo del articulo que desea consultar");

            Articulo art = buscarArticuloPorCodigo(lista, cod);

           if(art==null){
            System.out.println("El articulo no existe");
           }else{
            System.out.println("Articulo encontrado:");
            System.out.println(art);
           }
        }

        //MODIFICAR ARTICULO
        public static void modificarArticulo(Scanner sc, ArrayList<Articulo> lista){
            System.out.println("\nMODIFICAR ARTICULO");
             if(lista.isEmpty()){
                System.out.println("No hay articulos cargados");
                return;
            }

            int cod = leerEntero(sc, "Ingrese el codigo del articulo que desea modificar");

            Articulo art = buscarArticuloPorCodigo(lista, cod);
            if(art==null){
                System.out.println("El articulo no existe");
                return;
            }else{
                String nombreNuevo = leerTextoNoVacio(sc, "Ingrese el nuevo nombre");
                double pcioNuevo = leerDoubleNoNegativo(sc, "Ingrese el nuevo precio");

                art.setNombre(nombreNuevo);
                art.setPrecio(pcioNuevo);

                System.out.println("Articulo modificado existosamente");
            }
        }

        //ELIMINAR ARTICULO
        public static void elimminarArticulo(Scanner sc, ArrayList<Articulo> lista){
            System.out.println("\nELIMINAR ARTICULO");
             if(lista.isEmpty()){
                System.out.println("No hay articulos cargados");
                return;
            }

            int cod = leerEntero(sc, "Ingrese el codigo del articulo que desea eliminar");
            Articulo art = buscarArticuloPorCodigo(lista, cod);
             if(art==null){
                System.out.println("El articulo no existe");
                return;
            }else{
                lista.remove(art);
                System.out.println("Articulo eliminado correctamente");
            }
        }

        //LEER ENTERO
        public static int leerEntero(Scanner sc, String msg){
            while (true) {
                try{
                    System.out.println(msg);
                    return Integer.parseInt(sc.nextLine());
                }catch(NumberFormatException e){
                    System.out.println("ERROR! debe ingresar un numero entero valido");
                }
            }
        }

        public static Articulo buscarArticuloPorCodigo(ArrayList<Articulo> lista, int codigo){
            for(Articulo art : lista){
                if(art.getCodigo()==codigo){
                    return art;
                }
            }
            return null;
        }

        public static String leerTextoNoVacio(Scanner sc, String msg){
            while (true) {
                System.out.println(msg);
                String texto = sc.nextLine();
                if(!texto.trim().isEmpty()){
                    return texto.trim();
                }
                System.out.println("ERROR! el texto no puede estar vacio");
            }
        }

        public static double leerDoubleNoNegativo(Scanner sc, String msg){
            while (true) {
                try{
                    System.out.println(msg);
                    double valor = Double.parseDouble(sc.nextLine());

                    if(valor<0){
                        System.out.println("ERROR! el precio no puede ser negativo");
                        continue;
                    }
                    return valor;
            }catch(NumberFormatException e){
                System.out.println("ERROR! debe ingresar un numero decimal valido");
            }
        }
    }


}
