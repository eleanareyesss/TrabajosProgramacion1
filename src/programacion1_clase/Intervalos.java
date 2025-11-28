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
/*public class Intervalos {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
       
        boolean continuar=false;
        
        while(continuar==false){
        System.out.println("Ingrese limite inferior: ");
        double inferior=leer.nextDouble();
        System.out.println("Ingrese limite superior: ");
        double superior=leer.nextDouble();
        
        if(inferior>superior){
            continuar=false;
        }else{
            continuar=true;
        }
        }
        
        double suma=0;
        int numeros_fuera=0;
        String informar="NO";
        
        do{
        System.out.println("Ingrese un numero: ");
        double numero=leer.nextDouble();
        
        if (numero>inferior && numero<superior){
            suma=numero+suma;
        }else if(numero<inferior || numero>superior){
            numeros_fuera++;
        }else if(numero==inferior || numero==superior){
            informar="SI";
        }
        
        }while(numero==0){
        
        
            System.out.println("Suma dentro intervalos: "+suma);
            System.out.println("Cuantos fuera de los intervalos: "+numeros_fuera);
            System.out.println("Introdujo numeros iguales a los intervalos: "+informar);
    }
        
        
    }
}*/

public class Intervalos {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        boolean continuar = true;

        double inferior = 0;
        double superior = 0;

        while (continuar) {
            System.out.println("Ingrese limite inferior: ");
            inferior = leer.nextDouble();
            System.out.println("Ingrese limite superior: ");
            superior = leer.nextDouble();

            if (inferior >= superior) {
                System.out.println("El límite inferior debe ser menor que el límite superior.");
            } else {
                continuar = false;
            }
        }

        double suma = 0, numero=0;
        int numerosFuera = 0;
        boolean numerosEnLimites = false;

        do {
            System.out.println("Ingrese un numero (0 para terminar): ");
            numero = leer.nextDouble();

            if (numero > inferior && numero < superior) {
                suma += numero;
            } else if (numero < inferior || numero > superior) {
                numerosFuera++;
            } else if (numero == inferior || numero == superior) {
                numerosEnLimites = true;
            }

        } while (numero!= 0);

        System.out.println("Suma dentro de los intervalos: " + suma);
        System.out.println("Cantidad de números fuera de los intervalos: " + numerosFuera);
        System.out.println("¿Ingresó números iguales a los intervalos? " + (numerosEnLimites ? "Sí" : "No"));

        leer.close();
    }
}

