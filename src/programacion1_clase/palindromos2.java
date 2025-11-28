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
public class palindromos2{
    public static void main(String[] args){
        Palindromos();
    }
public static void Palindromos() {
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de palabras que va a ingresar: ");
        int cantidadPalabras = leer.nextInt();
        leer.nextLine();

        int contadorPalindromos = 0;

        System.out.println("Ingrese las palabras:");

        for (int contar = 0; contar < cantidadPalabras; contar++) {
            System.out.print((contar+1) + ": ");
            String palabra = leer.nextLine();
            
            if (esPalindromo(palabra)) {
                System.out.println(palabra + " es un palíndromo.");
            } else {
                System.out.println(palabra + " no es un palíndromo.");
            }

            if (esPalindromo(palabra)) {
                contadorPalindromos++;
            }
        }
    }
    public static boolean esPalindromo(String palabra) {
        String palabraInvertida = new StringBuilder(palabra).reverse().toString();
        return palabra.equalsIgnoreCase(palabraInvertida);
      
      }
}
