/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_clase;

/**
 *
 * @author elean
 */
import java.util.Scanner;

public class Lavanderia {
   /* public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables para contar la cantidad de prendas por tipo
        int prendasFormales = 0;
        int prendasCasuales = 0;
        int prendasColchas = 0;

        // Variables para calcular el subtotal, impuesto y total a pagar
        double subtotal = 0;
        double impuesto;
        double total;

        // Proceso repetitivo para ingresar prendas
        do {
            System.out.print("Ingrese el nombre del cliente: ");
            String nombreCliente = scanner.nextLine();

            System.out.println("Tipos de prenda: FORMAL, CASUAL, COLCHA");
            String tipoPrenda;
            do {
                System.out.print("Ingrese el tipo de prenda: ");
                tipoPrenda = scanner.nextLine().toUpperCase();
            } while (!tipoPrenda.equals("FORMAL") && !tipoPrenda.equals("CASUAL") && !tipoPrenda.equals("COLCHA"));

            System.out.println("Tipos de lavado: NORMAL, DRYCLEAN");
            String tipoLavado;
            do {
                System.out.print("Ingrese el tipo de lavado: ");
                tipoLavado = scanner.nextLine().toUpperCase();
            } while (!tipoLavado.equals("NORMAL") && !tipoLavado.equals("DRYCLEAN"));
            
            String respuesta="";
            System.out.print("¿Quieres ingresar otra prenda? (SI/NO): ");
            respuesta = scanner.nextLine().toUpperCase();

            // Contar la cantidad de prendas por tipo
            switch (tipoPrenda) {
                case "FORMAL":
                    prendasFormales++;
                    break;
                case "CASUAL":
                    prendasCasuales++;
                    break;
                case "COLCHA":
                    prendasColchas++;
                    break;
            }

            // Calcular el subtotal
            switch (tipoPrenda) {
                case "FORMAL":
                    subtotal += (tipoLavado.equals("NORMAL")) ? 50 : 100;
                    break;
                case "CASUAL":
                    subtotal += (tipoLavado.equals("NORMAL")) ? 20 : 70;
                    break;
                case "COLCHA":
                    subtotal += (tipoLavado.equals("NORMAL")) ? 100 : 150;
                    break;
            }

            // Preguntar si se usará suavizante
            if (respuesta.equals("SI")) {
                subtotal += 200;
            }

        } while (respuesta.equals("NO"));

        // Calcular impuesto y total
        impuesto = subtotal * 0.15;
        total = subtotal + impuesto;

        // Imprimir la información
        System.out.println("\nResumen del Pedido:");
        System.out.println("Prendas Formales: " + prendasFormales);
        System.out.println("Prendas Casuales: " + prendasCasuales);
        System.out.println("Prendas Colchas: " + prendasColchas);
        System.out.println("Subtotal a Pagar: L." + subtotal);
        System.out.println("Impuesto: L." + impuesto);
        System.out.println("Total a Pagar: L." + total);

        // Cerrar el Scanner
        scanner.close();
    }*/
}

