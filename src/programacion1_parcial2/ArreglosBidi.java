/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_parcial2;

import java.util.Scanner;

/**
 *
 * @author elean
 */
public class ArreglosBidi {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        String lista[][]={{"Hola","Adios"},{"SPS","TGU"}};
        
        String listados[][]=new String[2][2];  
        listados[0][0]="Hola";
        listados[0][1]="Adios";
        listados[1][0]="SPS";
        listados[1][1]="TGU";
/*
        for (int indice = 0; indice < listados.length; indice++) {
            for (int indice2 = 0; indice2 < listados[indice].length; indice2++) {
                System.out.print("Ingrese un valor para la posición [" + indice + ", " + indice2 + "]: ");
                listados[indice][indice2] =leer.next();
            }
        }

        System.out.println("Contenido del arreglo:");
        System.out.println("  0 1");
        for (int indice = 0; indice < listados.length; indice++) {
            System.out.print(indice + " ");
            for (int indice2 = 0; indice2 < listados.length; indice2++) {
                System.out.print(listados[indice][indice2] + " ");
            }
            System.out.println(); 
        }
       */

        int listaNum[][]=new int[3][4];

        for (int fila=0; fila<listaNum.length; fila++) {
            for (int col=0; col<listaNum[fila].length; col++) {
                System.out.print("Ingrese un número para la posición [" +fila+ ", " +col+ "]: ");
                listaNum[fila][col]=leer.nextInt();
            }
        }

        System.out.println("Contenido del arreglo:");
        int sumaFila;

        for (int fila=0; fila<listaNum.length; fila++) {
            sumaFila=0;

            for (int col=0; col<listaNum[fila].length; col++) {
                System.out.print(listaNum[fila][col] + " ");
                sumaFila+=listaNum[fila][col];
            }
            System.out.println(" = "+sumaFila);
        }
        
        
        
    }
}
