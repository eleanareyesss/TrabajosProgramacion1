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

public class StringMasLarga {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Cuantas?: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea después de ingresar el número.

        String palabraMasLarga = ""; // Inicializamos con una cadena vacía.

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Palabra " + i + ": ");
            String palabra = scanner.nextLine();

            if (palabra.length() > palabraMasLarga.length()) {
                palabraMasLarga = palabra;
            }
        }

        if (!palabraMasLarga.isEmpty()) {
            System.out.println("La palabra más larga ingresada fue: " + palabraMasLarga);
        } else {
            System.out.println("No se ingresaron palabras.");
        }

        scanner.close();
    }
}

