/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab2p1_michaelwahlung;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author micha
 */
public class Lab2P1_MichaelWahlung {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> inventario = new ArrayList<String>();

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opcionmenu = 1;
        while (opcionmenu != 7) {
            System.out.println("1.Agregar producto");
            System.out.println("2.Mostrar catalogo");
            System.out.println("3.Buscar producto");
            System.out.println("4.Actualizar producto");
            System.out.println("5.Eliminar producto");
            System.out.println("6.Reporte general");
            System.out.println("7.Salir");
            System.out.print("Ingrese la opcion deseada: ");
            opcionmenu = sc.nextInt();
            switch (opcionmenu) {
                case 1:
                    System.out.println("AGREGAR");
                    agregar(inventario);
                    break;
                case 2:
                    System.out.println("MOSTRAR CATALOGO");
                    mostrar(inventario);
                    break;
                case 3:
                    System.out.println("BUSCAR");
                    buscar(inventario);
                    break;
                case 4:
                    System.out.println("ACTUALIZAR");
                    actualizar(inventario);
                    break;
                case 5:
                    System.out.println("ELIMINAR");
                    eliminar(inventario);
                    break;
                case 6:
                    System.out.println("REPORTE GENERAL");
                    reporte(inventario);
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Ingrese una opcion valida");
            }//switch
        }//while
    }

    ///main
    public static void reporte(ArrayList<String> inventario) {
        String[] arreglo = new String[4];
        int acum = 0;
        int accesorios = 0;
        int acumAccesorio = 0;
        int software = 0;
        int acumSoftware = 0;
        int instrumentos = 0;
        int acumInstrumentos = 0;
        int promI = 0;
        int promA = 0;
        int promS = 0;
        int menor=99999;
        int mayor=0;
        String nomMenor="";
        String nomMayor="";
        for (int i = 0; i < inventario.size(); i++) {
            arreglo = inventario.get(i).split(",");
            acum += Integer.parseInt(arreglo[2]) * Integer.parseInt(arreglo[3]);
            if (inventario.get(i).contains("accesorio")) {
                acumAccesorio += Integer.parseInt(arreglo[2]);
                accesorios += 1;
            } else if (inventario.get(i).contains("instrumento")) {
                acumInstrumentos += Integer.parseInt(arreglo[2]);
                instrumentos += 1;
            } else if (inventario.get(i).contains("accesorios")) {
                acumAccesorio += Integer.parseInt(arreglo[2]);
                accesorios += 1;
            }//else if
            if (Integer.parseInt(arreglo[2])>mayor) {
                mayor=Integer.parseInt(arreglo[2]);
                nomMayor=arreglo[0];
            }else if (Integer.parseInt(arreglo[2])<menor) {
                menor=Integer.parseInt(arreglo[2]);
                nomMenor=arreglo[0];
                
            }
        }//for
        promI = acumInstrumentos / instrumentos;
        promA = acumAccesorio / accesorios;
        promS = acumSoftware / software;
        System.out.println("El valor total de inventario es de: " + acum);
            System.out.println("El producto mas caro del inventario es"+nomMayor+" con el precio de "+mayor);
            System.out.println("El producto mas barato del inventario es"+nomMenor+" con el precio de "+menor);
        System.out.println("Hay " + instrumentos + " y el precio promedio es de: " + promI);
        System.out.println("Hay " + accesorios + " y el precio promedio es de: " + promA);
        System.out.println("Hay " + software + " y el precio promedio es de: " + promS);

    }//reporte

    public static void agregar(ArrayList<String> inventario) {
        char resp = 's';
        while (resp == 's' || resp == 'S') {
            String textoFinal = "";
            sc.nextLine();
            System.out.println("Ingrese el nombre del producto: ");
            String nombre = sc.nextLine();
            textoFinal += nombre + ", ";
            System.out.println("Ingrese la categoria de el producto (software,intrumento,accesorio): ");
            String cat = sc.nextLine();
            textoFinal += cat + ", ";
            while (!cat.equalsIgnoreCase("accesorio") && !cat.equalsIgnoreCase("software") && !cat.equalsIgnoreCase("instrumento")) {
                System.out.println("Ingrese una categoria valida(software, accesorio, instrumento): ");
                System.out.println("Ingrese la categoria de el producto: ");
                cat = sc.nextLine();
            }//while validacion
            System.out.println("Ingrese el precio del producto: ");
            int precio = sc.nextInt();
            textoFinal += precio + ", ";
            while (precio < 0) {
                System.out.println("Ingrese una categoria valida: ");
                System.out.println("Ingrese precio de el producto: ");
                precio = sc.nextInt();
            }//while validacion
            sc.nextLine();
            System.out.println("Ingrese cuantos de estos productos hay en stock: ");
            int stock = sc.nextInt();
            textoFinal += stock + "\n";
            while (stock < 0) {
                System.out.println("Ingrese una categoria valida: ");
                System.out.println("Ingrese el stock de el producto: ");
                stock = sc.nextInt();
            }
            inventario.add(textoFinal);
            System.out.println("Desea seguir ordenando?(s/n): ");
            resp = sc.next().charAt(0);
        }//while
    }//agregar

    public static void mostrar(ArrayList<String> inventario) {
        for (int i = 0; i < inventario.size(); i++) {
            System.out.println(inventario.get(i));
        }
    }//mostrar

    public static void buscar(ArrayList<String> inventario) {
        boolean siono = false;
        sc.nextLine();
        System.out.println("Ingrese el nombre de producto a buscar: ");
        String nombreBuscar = sc.nextLine();
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).contains(nombreBuscar)) {
                System.out.println(inventario.get(i));
                siono = true;
            }//if
        }//for
        if (!siono) {
            System.out.println("No se encontro el producto");
        }//if validacion
    }//buscar

    public static void actualizar(ArrayList<String> inventario) {
        boolean siono = false;
        sc.nextLine();
        System.out.println("Ingrese el nombre de producto a buscar: ");
        String nombreBuscar = sc.nextLine();
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).contains(nombreBuscar)) {
                inventario.remove(i);
                String textoFinal = "";
                sc.nextLine();
                System.out.println("Ingrese el nombre del producto: ");
                String nombre = sc.nextLine();
                textoFinal += nombre + ", ";
                System.out.println("Ingrese la categoria de el producto (software,intrumento,accesorio): ");
                String cat = sc.nextLine();
                textoFinal += cat + ", ";
                while (!cat.equalsIgnoreCase("accesorio") && !cat.equalsIgnoreCase("software") && !cat.equalsIgnoreCase("instrumento")) {
                    System.out.println("Ingrese una categoria valida(software, accesorio, instrumento): ");
                    System.out.println("Ingrese la categoria de el producto: ");
                    cat = sc.nextLine();
                }//while validacion
                System.out.println("Ingrese el precio del producto: ");
                int precio = sc.nextInt();
                textoFinal += precio + ", ";
                while (precio < 0) {
                    System.out.println("Ingrese una categoria valida: ");
                    System.out.println("Ingrese el precio de el producto: ");
                    cat = sc.nextLine();
                }//while validacion
                sc.nextLine();
                System.out.println("Ingrese cuantos de estos productos hay en stock: ");
                int stock = sc.nextInt();
                while (stock < 0) {
                    System.out.println("Ingrese una categoria valida: ");
                    System.out.println("Ingrese el stock de el producto: ");
                    cat = sc.nextLine();
                    textoFinal += stock + "\n";
                    inventario.add(i, textoFinal);
                    siono = true;
                }//if
            }//for
            if (!siono) {
                System.out.println("No se encontro el producto");
            }//if validacion
        }//for
    }//actualizar

    public static void eliminar(ArrayList<String> inventario) {
        boolean siono = false;
        sc.nextLine();
        System.out.println("Ingrese el nombre de producto a buscar: ");
        String nombreBuscar = sc.nextLine();
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).contains(nombreBuscar)) {
                inventario.remove(i);
                siono = true;
            }//if
        }//for
        if (!siono) {
            System.out.println("No se encontro el producto");
        }//if validacion
    }//eliminar

}//public class
