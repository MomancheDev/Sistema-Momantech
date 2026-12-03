/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerreparacion;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author santi
 */

public class Main {
    public static void main(String[] args) {
        Taller taller = new Taller();
        Scanner sc = new Scanner(System.in);

        taller.cargarArchivo("data/ordenes.csv");

        int op = 0;
        while (op != 4) {
            System.out.println("\n=== TALLER DE REPARACIÓN ===");
            System.out.println("1. Ver órdenes | 2. Agregar | 3. Buscar folio | 4. Salir");
            System.out.print("Opción: ");

            try {
                op = sc.nextInt();
                sc.nextLine(); 

                if (op == 1) {
                    taller.mostrarTodo();

                } else if (op == 2) {
                    System.out.print("Tipo (1=Celular, 2=Laptop): ");
                    int tipo = sc.nextInt();
                    System.out.print("Folio: ");
                    int folio = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Cliente: ");
                    String cliente = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Costo base: ");
                    double base = sc.nextDouble();

                    if (tipo == 1) {
                        System.out.print("¿Cambio de pantalla? (true/false): ");
                        boolean pantalla = sc.nextBoolean();
                        taller.agregar(new Celular(folio, cliente, modelo, base, pantalla));
                        System.out.println("Orden de celular guardada.");
                    } else if (tipo == 2) {
                        System.out.print("Costo de pieza: ");
                        double pieza = sc.nextDouble();
                        taller.agregar(new Laptop(folio, cliente, modelo, base, pieza));
                        System.out.println("Orden de laptop guardada.");
                    } else {
                        System.out.println("Tipo no válido.");
                    }

                } else if (op == 3) {
                    System.out.print("Folio a buscar: ");
                    int f = sc.nextInt();
                    System.out.println(taller.buscar(f).info());

                } else if (op == 4) {
                    System.out.println("Saliendo del sistema...");
                } else {
                    System.out.println("Opción no válida.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Ingresa solo números válidos.");
                sc.nextLine(); 
            } catch (TallerException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}