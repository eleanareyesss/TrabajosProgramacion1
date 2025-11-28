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
public class ArreglosUni {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        leer.useDelimiter("\n");
        String listaNombre[]={"Honduras","Guatemala","El Salvador"};
        listaNombre[1]="Costa Rica";
        
        System.out.print("Cuantas palabras desea imprimir: ");
        int cantidad=leer.nextInt();
        
        String listaPais[]=new String[cantidad];
        for(int indice2=0; indice2<listaPais.length; indice2++){
        System.out.print("Palabra ["+indice2+"]: ");
        listaPais[indice2]=leer.next();
        }
        for(int contar2=0; contar2<listaPais.length; contar2++){
        System.out.println("["+contar2+"]: "+listaPais[contar2]);
    }  
        
        /*
        for(int indice=0; indice<listaNombre.length; indice++){
        System.out.print("Palabra ["+indice+"]: ");
        listaNombre[indice]=leer.next();
        }
        
        System.out.println("Tamaño: "+listaNombre.length);
    
    for(int contar=0; contar<listaNombre.length; contar++){
        System.out.println("["+contar+"]: "+listaNombre[contar]);
    }*/
    
    }
}
