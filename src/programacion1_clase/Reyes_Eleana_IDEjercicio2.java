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
public class Reyes_Eleana_IDEjercicio2 {
 //EL EJERCICIO HORAS
    public static void main(String[] args){
        
        Scanner leer=new Scanner(System.in);

        System.out.print("Ingrese un número de segundos: ");
        int segundos=leer.nextInt();

        if (segundos <= 0) {
            System.out.println("No se permite ese valor.");
        } else {
            //Calculos
            int horas=segundos/3600;
            segundos%=3600;
            int minutos=segundos/60;
            segundos%=60;

            //Salida en pantalla
            System.out.println(">> "+horas+" Hora(s) >> "+
                               minutos+" minutos >> "+
                              segundos+" segundos");
      
        }

       
    }
}
