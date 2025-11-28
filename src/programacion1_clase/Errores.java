/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_clase;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author elean
 */
public class Errores {
    public static void main(String[] args){
        Scanner lea=new Scanner(System.in);
        try{
        System.out.println("Ingresar un número: "); 
        int numero=lea.nextInt();
        
        for(int pos=0;pos<numero;pos++){
            System.out.println(pos);
        }
            System.out.println("---------TEST STRING---------");
            String palabra="Prueba";
        for(int pos=0;pos<=palabra.length();pos++){
            System.out.println(palabra.charAt(pos));
        }
        }catch(InputMismatchException e){
            System.out.println("Ingresar numeros!");
            lea.nextLine();
        }catch(Exception e){
         // e.printStackTrace();
            System.out.println("Tenes un error en el indice!");
        }


        
    } 
}
