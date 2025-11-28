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
public class LoopFor {
    public static void main(String[] args){
        Scanner leer=new Scanner(System.in); 
//Ejemplo 1        
        System.out.print("Ingrese un número: ");
        int numero=leer.nextInt();
        
        for(int contar=1; contar<=numero; contar++){
            for(int contador=1; contador<=contar; contador++){
            System.out.print("*");
            }
        System.out.println("");
        }
//Ejemplo 2        
        System.out.print("Ingrese un número: ");
        int numero2=leer.nextInt();
        String asterisco="*";
        
        for(int contar=1; contar<=numero2; contar++){
            System.out.println(asterisco);
            asterisco=asterisco+"*";
        }
        
//Ejemplo 3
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
 
//Ejemplo 4
        System.out.print("Ingrese el número de filas para la pirámide invertida: ");
        int numFilas=leer.nextInt();

        for (int inicio=numFilas; inicio>=1; inicio--) {
            for (int inicio2=1; inicio2<=numFilas-inicio; inicio2++) {
                System.out.print(" ");
            }

            for (int number=1; number<=inicio; number++) {
                System.out.print(number);
            }

            for (int number2=inicio-1; number2>=1; number2--) {
                System.out.print(number2);
            }

            System.out.println(); 
        }
//Ejercicio 5
       /* System.out.print("Ingrese el número de filas para la pirámide invertida: ");
        int numFilas = leer.nextInt();

        for (int inicio = 1; inicio <= numFilas; inicio++) {
            for (int inicio2 = 1; inicio2 < inicio; inicio2++) {
                System.out.print(" "); // Imprimir espacios dobles
            }

            for (int number = inicio; number <= numFilas; number++) {
                System.out.print(number);
            }

            for (int number2 = numFilas - 1; number2 >= inicio; number2--) {
                System.out.print(number2);
            }

            System.out.println();
        }*/


        
    }
}
