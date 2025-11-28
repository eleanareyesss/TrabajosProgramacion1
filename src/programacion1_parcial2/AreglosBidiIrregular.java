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
public class AreglosBidiIrregular {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        leer.useDelimiter("\n");
        /*
        Tipo Dato idArreglo[][]=new Tipo Dato[3][],
        idArray[0]=new Tipo Dato[TAMAÑO];

        */
        /*
        int matriz[][]=new int[5][];
        matriz[0]=new int[2];
        matriz[1]=new int[5];
        matriz[2]=new int[1];
        matriz[3]=new int[4];
        matriz[4]=new int[3];

        
        for (int fila=0; fila<matriz.length; fila++) {
            for (int col=0; col<matriz[fila].length; col++) {
                System.out.print(" [" +fila+ ", " +col+ "] ");
            }
            System.out.println("");
        }*/
        
        
        System.out.print("Cuantas filas desea imprimir: ");
        int cantFilas=leer.nextInt();
        int cantColumn=0;
        
        String lista[][]=new String[cantFilas][];
        
        for(int fila=0; fila<lista.length; fila++){
            System.out.println("");
            System.out.print("Cuantas columnas desea para la fila ["+fila+"]: ");
            cantColumn=leer.nextInt();
            
            lista[fila]=new String[cantColumn];
            for(int columna=0; columna<cantColumn; columna++){
                System.out.print("Palabra ["+fila+","+columna+"]: ");
                lista[fila][columna]=leer.next();
            }
        }
        System.out.println("");
        System.out.println("Arreglo: ");
        for(int fila=0; fila<cantFilas; fila++){
            for(int columna=0; columna<lista[fila].length; columna++){
             System.out.print(lista[fila][columna] + " ");   
            }
            System.out.println("");
        }
        
        
    }
}
