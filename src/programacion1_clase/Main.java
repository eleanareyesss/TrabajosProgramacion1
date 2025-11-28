/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_clase;

/**
 *
 * @author elean
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa una palabra: ");
        String palabra = scanner.nextLine();

        char caracterMasPopular = encontrarCaracterMasPopular(palabra);

        System.out.println("El carácter más popular en la palabra es: " + caracterMasPopular);
    }

    public static char encontrarCaracterMasPopular(String palabra) {
        // Utilizamos un mapa para contar la frecuencia de cada carácter en la palabra.
        Map<Character, Integer> frecuencia = new HashMap<>();

        for (char caracter : palabra.toCharArray()) {
            if (Character.isLetter(caracter)) {
                caracter = Character.toLowerCase(caracter); // Considerar mayúsculas y minúsculas iguales.
                frecuencia.put(caracter, frecuencia.getOrDefault(caracter, 0) + 1);
            }
        }

        char caracterMasPopular = ' ';
        int maxFrecuencia = 0;

        for (Map.Entry<Character, Integer> entry : frecuencia.entrySet()) {
            if (entry.getValue() > maxFrecuencia) {
                caracterMasPopular = entry.getKey();
                maxFrecuencia = entry.getValue();
            }
            else {
                System.out.println("No hay caracter popular ");
            }
        }

        return caracterMasPopular;
    }
}


