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
public class Reyes_Eleana_IDClase2 {
   public static void main(String[] args){
       Scanner leer=new Scanner(System.in);
    //Ejercicio 1 - Descartado   
        int suma=0, cantidadValores=0, cantidadPares=0;
        System.out.println("Ingresa números (ingresa un valor negativo para terminar): ");
        int numero=leer.nextInt();
        
        while (numero>=0) {
            suma+=numero;
            cantidadValores++;
            if (numero%2==0) {
                cantidadPares++;
            }
        System.out.println("Ingresa números (ingresa un valor negativo para terminar): ");
        numero=leer.nextInt();
        }
        
        
        if (cantidadValores>0) {
            double promedio= (double) suma/cantidadValores;
            System.out.println("\nSuma de los valores: "+suma);
            System.out.println("Cantidad de valores ingresados: "+cantidadValores);
            System.out.println("Promedio de los valores ingresados: "+promedio);
            System.out.println("Cantidad de valores pares: "+cantidadPares);
        } else {
            System.out.println("No se ingresaron valores.");
        }
        
        
    //Ejercicio 2 - Descartado

        System.out.print("Ingresar frase: ");
        String frase=leer.next().toLowerCase();
        
        int aCount = 0;
        int eCount = 0;
        int iCount = 0;
        int oCount = 0;
        int uCount = 0;

        for (int index = 0; index < frase.length(); index++) {
                char letra = frase.charAt(index);
                 switch (letra) {
                case 'a':
                case 'á':
                    aCount++;
                    break;
                case 'e':
                case 'é':
                    eCount++;
                    break;
                case 'i':
                case 'í':
                    iCount++;
                    break;
                case 'o':
                case 'ó':
                    oCount++;
                    break;
                case 'u':
                case 'ú':
                    uCount++;
                    break;
             }
            }

        System.out.println("\n**Vocales**");
        System.out.println(frase);
        System.out.println("A = " + aCount);
        System.out.println("E = " + eCount);
        System.out.println("I = " + iCount);
        System.out.println("O = " + oCount);
        System.out.println("U = " + uCount);

       
            System.out.println("VALOR INGRESADO NO VÁLIDO");
               
   } 
}
