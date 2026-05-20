package com.techlab.articulo;

import java.util.Scanner;
import java.util.ArrayList;
import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.ArticuloAlimenticio;
import com.techlab.articulo.model.ArticuloElectronico;
import com.techlab.articulo.model.Categoria;

public class App {
    //clase 7 CRUD con herencia y toString
    public static void main(String[] args) throws Exception {
        
        Scanner sc = new Scanner(System.in); 
        ArrayList<Articulo> listaArticulos = new ArrayList<>();
        ArrayList<Categoria> listaCategorias = new ArrayList<>();

        precargarCategorias(listaCategorias);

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
            System.out.println("6-Listar Categorias");
            System.out.println("0-Salir");
            System.out.println("======================================");

            opcion = leerEntero(sc, "Ingrese una opcion");
            
            switch(opcion) {
                case 1:
                    ingresarArticulo(sc, listaArticulos, listaCategorias);
                    break;
                case 2:
                    listarArticulos(listaArticulos);
                    break;
                case 3:
                    consultarArticulo(sc, listaArticulos);
                    break;
                case 4:
                    modificarArticulo(sc, listaArticulos, listaCategorias);
                    break;
                case 5:
                    elimminarArticulo(sc, listaArticulos);
                    break;
                case 6:
                    listarCategorias(listaCategorias);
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

        //PRECARGAR CATEGORIAS
        public static void precargarCategorias(ArrayList<Categoria>lista){
            lista.add(new Categoria(1, "Electronica", "Productos Tecnologicos y Electronicos"));
            lista.add(new Categoria(2, "Perifericos", "Accesorios para Computadoras"));
            lista.add(new Categoria(3, "Alimentos", "Productos Alimenticios"));
            lista.add(new Categoria(4, "Limpieza", "Articulos de Linpieza"));
        }
        //INGRESAR UN ARTICULO
        public static void ingresarArticulo(Scanner sc, ArrayList<Articulo> listaArt, ArrayList<Categoria> listaCat ){

            System.out.println("\nINGRESAR ARTICULO");
            System.out.println("1-Articulo Electronico");
            System.out.println("2-Articulo Alimenticio");
            int tipo;

            do{
                tipo = leerEntero(sc, "Seleccione el tipo de articulo");

                if(tipo!=1 && tipo!=2){
                    System.out.println("ERROR: debe elegir 1 o 2");
                }
            }while(tipo!=1 && tipo!=2);

            int cod = leerEntero(sc, "Ingrese el codigo del articulo");

            if(buscarArticuloPorCodigo(listaArt, cod)!=null){
                System.out.println("Ya existe un articulo con ese codigo");
                return;
            }

            String nombre = leerTextoNoVacio(sc, "Ingrese el nombre del articulo");

            double precio = leerDoubleNoNegativo(sc, "Ingrese el precio del articulo");

            listarCategorias(listaCat);
            Categoria categoria = pedirCategoriaExistente(sc, listaCat);

            Articulo art;
            if(tipo==1){
                int gtiaMeses = leerEnteroNoNegativo(sc, "Ingrese la garantia en meses");
                art = new ArticuloElectronico(cod, nombre, precio, categoria, gtiaMeses);
            }else{
                int dsVto = leerEnteroNoNegativo(sc, "Ingrese los dias para el vencimiento");
                art = new ArticuloAlimenticio(cod, nombre, precio, categoria, dsVto);
            }

            listaArt.add(art);

            System.out.println("Articulo ingresado correctamente");
        }

        //LISTAR ARTICULOS
        public static void listarArticulos(ArrayList<Articulo> listaArt){

            System.out.println("\nLISTAR ARTICULOS");
            if(listaArt.isEmpty()){
                System.out.println("No hay articulos cargados");
                return;
            }
            
            for(Articulo art: listaArt){
                System.out.println(art);

                if(art instanceof ArticuloElectronico){
                    System.out.println("detalle especifico: " + art.getDetalleEspecifico());
                    System.out.println("precio final calculado: " + art.calcularPrecioFinal());
                }
            }
               
        }

        //CONSULTAR ARTICULO
        public static void consultarArticulo(Scanner sc, ArrayList<Articulo> listaArt){
            System.out.println("\nCONSULTAR ARTICULO");
            if(listaArt.isEmpty()){
                System.out.println("No hay articulos cargados");
                return;
            }

            int cod = leerEntero(sc, "Ingrese el codigo del articulo que desea consultar");

            Articulo art = buscarArticuloPorCodigo(listaArt, cod);

           if(art==null){
            System.out.println("El articulo no existe");
           }else{
            System.out.println("Articulo encontrado:");
            System.out.println(art);
           }
        }

        //MODIFICAR ARTICULO
        public static void modificarArticulo(Scanner sc, ArrayList<Articulo> listaArt, ArrayList<Categoria> listaCat){
            System.out.println("\nMODIFICAR ARTICULO");
             if(listaArt.isEmpty()){
                System.out.println("No hay articulos cargados");
                return;
            }

            int cod = leerEntero(sc, "Ingrese el codigo del articulo que desea modificar");

            Articulo art = buscarArticuloPorCodigo(listaArt, cod);
            if(art==null){
                System.out.println("El articulo no existe");
                return;
            }else{
                String nombreNuevo = leerTextoNoVacio(sc, "Ingrese el nuevo nombre");
                double pcioNuevo = leerDoubleNoNegativo(sc, "Ingrese el nuevo precio");

                listarCategorias(listaCat);
                Categoria categoriaNueva = pedirCategoriaExistente(sc, listaCat);

                art.setNombre(nombreNuevo);
                art.setPrecio(pcioNuevo);
                art.setCategoria(categoriaNueva);

                if(art instanceof ArticuloElectronico){
                    ArticuloElectronico electronico = (ArticuloElectronico) art;

                    int nvaGtia = leerEnteroNoNegativo(sc, "Ingrese la nueva garantia en meses");
                    electronico.setGarantiaMeses(nvaGtia);
                    }
                }

                if(art instanceof ArticuloAlimenticio){
                    ArticuloAlimenticio alimenticio = (ArticuloAlimenticio) art;

                    int nvVto = leerEnteroNoNegativo(sc, "Ingrese los nuevos dias para el vencimiento");
                    alimenticio.setDiasParaElVencimiento(nvVto);
                }   

                System.out.println("Articulo modificado existosamente");
                System.out.println("Nuevo precio final: " + art.calcularPrecioFinal());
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

        //BUSCAR POR CODIGO
        public static Articulo buscarArticuloPorCodigo(ArrayList<Articulo> lista, int codigo){
            for(Articulo art : lista){
                if(art.getCodigo()==codigo){
                    return art;
                }
            }
            return null;
        }

        //LISTAR CATEGORIAS
        public static void listarCategorias(ArrayList<Categoria> listaCat){
            System.out.println("\n---CATEGORIAS DISPONIBLES---");

            for(Categoria cat: listaCat){
                System.out.println(cat);
            }
        }


        //lEER TEXTO NO VACIO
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

        //LEER DOUBLE NO NEGATIVO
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

    //PEDIR CATEGORIA EXISTENTE
    public static Categoria pedirCategoriaExistente(Scanner sc, ArrayList<Categoria> listaCat){
        while(true){
            int codCat = leerEntero(sc, "ingrese el codigo de la categoria: ");

            Categoria cat = buscarCategoriaPorCodigo(listaCat, codCat);

            if(cat !=null){
                return cat;
            }

            System.out.println("ERROR: La categoria no existe");
        }
    }

    //LEER ENTERO NO NEGATIVO
    public static int leerEnteroNoNegativo(Scanner sc, String msg){
        while(true){
            int valor = leerEntero(sc, msg);
            if(valor<0){
                System.out.println("ERROR: el valor no puede ser negativo");
                continue;
            }
            return valor;
        }
    }

    //BUSCAR CATEGORIA POR CODIGO
    public static Categoria buscarCategoriaPorCodigo(ArrayList<Categoria> listaCategorias, int cod){
        for(Categoria cat:listaCategorias){
            if(cat.getCodigo()==cod){
                return cat;
            }
        }
        return null;
    }


}
