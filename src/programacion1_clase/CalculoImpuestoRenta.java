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

public class CalculoImpuestoRenta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String respuesta="";

        do {
            System.out.println("Ingrese el tipo de empleado (MAESTRO, INGENIERO u OBRERO):");
            String tipoEmpleado = scanner.nextLine().toUpperCase();
            
            if (!tipoEmpleado.equals("MAESTRO") && !tipoEmpleado.equals("INGENIERO") && !tipoEmpleado.equals("OBRERO")) {
                System.out.println("Tipo de empleado no válido. Por favor, ingrese uno de los tipos válidos.");
                continue;
            }

            System.out.println("Ingrese el salario anual del empleado:");
            double salarioAnual = scanner.nextDouble();
            scanner.nextLine(); // Consumir el salto de línea.

            double impuesto = 0;
            double tasaSeguridad = 0;

            if (tipoEmpleado.equals("MAESTRO")) {
                impuesto = 0;
                tasaSeguridad = salarioAnual * 0.03;
            } else if (tipoEmpleado.equals("INGENIERO")) {
                impuesto = salarioAnual * 0.01;
                tasaSeguridad = salarioAnual * 0.03;
            } else if (tipoEmpleado.equals("OBRERO")) {
                if (salarioAnual <= 12000) {
                    impuesto = 0.005 * salarioAnual;
                } else if (salarioAnual > 12000 && salarioAnual <= 500000) {
                    impuesto = 0;
                } else {
                    impuesto = 2000 + 0.02 * (salarioAnual - 500000);
                }
                tasaSeguridad = salarioAnual * 0.03;
            }

            double subtotalImpuesto = impuesto;
            double totalPagar = subtotalImpuesto + tasaSeguridad;

            System.out.println("Subtotal de impuesto: L. " + subtotalImpuesto);
            System.out.println("% de impuesto SOBRE su salario anual: " + (impuesto / salarioAnual * 100) + "%");
            System.out.println("Tasa de Seguridad: L. " + tasaSeguridad);
            System.out.println("Total a Pagar: L. " + totalPagar);

            System.out.println("¿Desea calcular para otro empleado? (SI/NO):");
            respuesta = scanner.nextLine().toUpperCase();
        } while (respuesta.equals("SI"));

        scanner.close();
    }
}
