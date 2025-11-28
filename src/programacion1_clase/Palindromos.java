/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_clase;
import java.util.Scanner;
/**
 *
 * @author elean
 */
public class Palindromos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Cantidad de palabras a ingresar: ");
        int count = scanner.nextInt();
        scanner.nextLine(); // Consumir la nueva línea.

        String palindromos = "";
        String noPalindromos = "";

        for (int i = 1; i <= count; i++) {
            System.out.print("Palabra " + i + ": ");
            String word = scanner.nextLine();
            word = word.toLowerCase().replaceAll(" ", "");

            boolean isPalindrome = true;
            int length = word.length();
            for (int j = 0; j < length / 2; j++) {
                if (word.charAt(j) != word.charAt(length - j - 1)) {
                    isPalindrome = false;
                    break;
                }
            }

            if (isPalindrome) {
                palindromos += word + "\n";
            } else {
                noPalindromos += word + "\n";
            }
        }

        System.out.println("");
        System.out.println("Palíndromos: \n" + palindromos.trim().toUpperCase() + "\n");
        System.out.println("No palíndromos: \n" + noPalindromos.trim().toUpperCase() + "\n");
    }
}
