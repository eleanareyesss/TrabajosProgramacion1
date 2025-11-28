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
public class MenuAlgoritmos {
    public static void main(String[] args){
        
       Scanner leer=new Scanner(System.in);
        
       int opcion=0;
        
       while (opcion!=4){
        System.out.println("····································");
        System.out.println("|         MENÚ DE EJERCICIOS       |");
        System.out.println("····································");
        System.out.println("¦         1) Palindromo            ¦");
        System.out.println("¦         2) Fibonacci             ¦");
        System.out.println("¦         3) Piramide Númerica     ¦");
        System.out.println("¦         4) Salir                 ¦");
        System.out.println("····································");
        System.out.print("Ingrese una opción (1/2/3/4): ");
        opcion=leer.nextInt();
        
        switch(opcion){
        //PALINDROMO    
            case 1: 
        System.out.println("····································");
        System.out.println("|            PALINDROMO            |");
        System.out.println("····································"); 
        System.out.println("");
        verificarPalindromo();
                break;
        //FIBONACCI        
            case 2: 
        System.out.println("····································");
        System.out.println("|             FIBONACCI            |");
        System.out.println("····································"); 
        System.out.println("");
        System.out.print("Ingrese la cantidad de términos de la serie de Fibonacci: ");
        int numero=leer.nextInt();
        
        int contar, a, b, c;
        a=0;
        b=1;

        System.out.println("Serie de Fibonacci para "+numero+" términos:");
        if (numero>=1) {
            System.out.print(a);
        }
        if (numero>=2) {
            System.out.print(b);
        }
        for (contar=3; contar<=numero; contar++) {
            c = a + b;
            System.out.print(c);
            a = b;
            b = c;
        }
            System.out.println("");
                break;
        //PIRAMIDE        
            case 3: 
        System.out.println("····································");
        System.out.println("|         PIRAMIDE NÚMERICA        |");
        System.out.println("····································"); 
        System.out.println("");
        System.out.print("Ingrese el número de filas para la pirámide: ");
        int nFilas=leer.nextInt();

        for (int inicializador=1; inicializador<=nFilas; inicializador++) {
            for (int inicializador2=1; inicializador2<=nFilas-inicializador; inicializador2++) {
                System.out.print(" ");
            }

            for (int contador2=1; contador2<=inicializador; contador2++) {
                System.out.print(contador2);
            }
            for (int contar2=inicializador-1; contar2>=1; contar2--) {
                System.out.print(contar2);
            }
            System.out.println(); 
        }                 
                break;
        
        }
        }
        System.out.println("\n\nSALIDA REALIZADA CON ÉXITO");
    }
    
    private static void verificarPalindromo() {
        Scanner lea=new Scanner(System.in);

        System.out.print("Cantidad de palabras a ingresar: ");
        int cantidad=lea.nextInt();
        lea.nextLine(); // Consumir la nueva línea.

        for (int indice=1; indice<=cantidad; indice++) {
            System.out.print("Palabra " + indice + ": ");
            String palabra=lea.nextLine();
            if (Palindromo(palabra)) {
            System.out.println("Si es Palíndromo: "+palabra+"\n");
            } else {
                System.out.println("No es Palíndromo: "+palabra+"\n");
            }
        }
    }

    private static boolean Palindromo(String palabra) {
        palabra=palabra.toLowerCase().replaceAll(" ", "");
        int longitud=palabra.length();
        for (int indice=0; indice<longitud / 2; indice++) {
            if (palabra.charAt(indice) != palabra.charAt(longitud - indice - 1)) {
                return false;
            }
        }
        return true;
    }    
}
