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
                    char resp = 's';
                    while (resp == 's' || resp == 'S') {
                        String textoFinal = "";
                        sc.nextLine();
                        System.out.println("Ingrese el nombre del producto: ");
                        String nombre = sc.nextLine();
                        textoFinal += nombre+", ";
                        System.out.println("Ingrese la categoria de el producto (software,intrumento,accesorio): ");
                        String cat = sc.nextLine();
                        textoFinal += cat+", ";
                        while (!cat.equalsIgnoreCase("accesorio") && !cat.equalsIgnoreCase("software") && !cat.equalsIgnoreCase("instrumento")) {
                            System.out.println("Ingrese una categoria valida(software, accesorio, instrumento): ");
                            System.out.println("Ingrese la categoria de el producto: ");
                            cat = sc.nextLine();
                        }//while validacion
                        System.out.println("Ingrese el precio del producto: ");
                        int precio = sc.nextInt();
                        textoFinal+=precio+", ";
                        while (precio < 0 ) {
                            System.out.println("Ingrese una categoria valida(software, accesorio, instrumento): ");
                            System.out.println("Ingrese la categoria de el producto: ");
                            cat = sc.nextLine();
                        }//while validacion
                        sc.nextLine();
                        System.out.println("Ingrese cuantos de estos productos hay en stock: ");
                        String stock = sc.nextLine();
                        textoFinal+=stock+"\n";
                        inventario.add(textoFinal);
                        System.out.println("Desea seguir ordenando?(s/n): ");
                        resp = sc.next().charAt(0);
                    }//while
                    break;
                case 2:
                    System.out.println("MOSTRAR CATALOGO");
                    for (int i = 0; i < inventario.size(); i++) {
                        System.out.println(inventario.get(i));
                    }
                    break;
                case 3:
                    System.out.println("BUSCAR");
                    boolean siono=false;
                    sc.nextLine();
                    System.out.println("Ingrese el nombre de producto a buscar: ");
                    String nombreBuscar=sc.nextLine();
                    for (int i = 0; i < inventario.size(); i++) {
                        if (inventario.get(i).contains(nombreBuscar)) {
                            System.out.println(inventario.get(i));
                            siono=true;
                        }//if
                    }//for
                    if (!siono) {
                        System.out.println("No se encontro el producto");
                    }//if validacion
                    break;
                case 4:
                    System.out.println("ACTUALIZAR");
                    
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Ingrese una opcion valida");
            }//switch
        }//while
    }


///main
    
}//public class
