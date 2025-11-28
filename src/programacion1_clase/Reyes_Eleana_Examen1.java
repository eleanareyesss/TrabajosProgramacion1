/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_clase;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author elean
 */
public class Reyes_Eleana_Examen1 {
      public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        leer.useDelimiter("\n");
        Random rand = new Random();

        int opcion=0;
        int numeroAleatorio, indice, intentos = 0, number, limite = 10;

        while(opcion!=3){
    System.out.println("");
    System.out.println("···········Menú de Ejercicios···········");
    System.out.println("========================================");
    System.out.println("|     1- Piedra, Papel o Tijera        |");
    System.out.println("|     2- Adivina el Número             |");
    System.out.println("|     3- Salir del Menú                |");
    System.out.println("========================================");
    System.out.print("Ingrese una opción: (1/2/3):");
    opcion=leer.nextInt(); 
    
    switch(opcion){
        case 1:
            System.out.println("\n");
            System.out.println("¡BIENVENIDO A...!");
            System.out.println("====================================");
            System.out.println("        PIEDRA, PAPEL O TIJERA      ");
            System.out.println("====================================");
        do {
            //ENTRADA DE USUSARIO
            System.out.print("Ingrese su elección (piedra, papel o tijera): ");
            String eleccionUsuario=leer.next().toLowerCase();

            //VALIDAR LA ENTRADA
            while (!eleccionUsuario.equals("piedra") && !eleccionUsuario.equals("papel") && !eleccionUsuario.equals("tijera")) {
                System.out.println("");
                System.out.print("Entrada no válida. Por favor, ingrese piedra, papel o tijera: ");
                eleccionUsuario=leer.next().toLowerCase();
            }

            //ELECCION DE LA COMPUTADORA
            String[] opciones={"piedra", "papel", "tijera"};
            int indiceEleccionComputadora=rand.nextInt(opciones.length);
            String eleccionComputadora=opciones[indiceEleccionComputadora];

            //COMPARACION Y DEMUESTRA EL GANADOR
            System.out.println("La computadora elige: " + eleccionComputadora);
            System.out.println("");
            if (eleccionUsuario.equals(eleccionComputadora)) {
                System.out.println("-----------------");
                System.out.println("¡ES UN EMPATE! :P");
                System.out.println("-----------------");
                System.out.println("");
            } else if ((eleccionUsuario.equals("piedra") && eleccionComputadora.equals("tijera")) ||
                    (eleccionUsuario.equals("papel") && eleccionComputadora.equals("piedra")) ||
                    (eleccionUsuario.equals("tijera") && eleccionComputadora.equals("papel"))) {
                System.out.println("-----------------------------------");
                System.out.println("¡FELICIDADES! ¡GANASTE LA RONDA! :D");
                System.out.println("-----------------------------------");
                System.out.println("");
            } else {
                System.out.println("---------------------------------------");
                System.out.println("¡OH NO! LA COMPUTADORA GANA LA RONDA :(");
                System.out.println("---------------------------------------");
                System.out.println("");
            }

            System.out.print("¿Quieres jugar nuevamente? (si/no): ");
            String respuesta=leer.next().toLowerCase();

            while (!respuesta.equals("si") && !respuesta.equals("no")) {
                System.out.print("Entrada no válida. Por favor, ingrese si o no: ");
                respuesta=leer.next().toLowerCase();
            }

            if (respuesta.equals("no")) {
                break;
            }

        } while (true);

        System.out.println("GRACIAS POR JUGAR. ¡HASTA LUEGO! ^^");            

            break;
        case 2:
            System.out.println("\n");
            System.out.println("¡BIENVENIDO A...!");
            System.out.println("====================================");
            System.out.println("          ADIVINA EL NÚMERO         ");
            System.out.println("====================================");
        limite=10;
        intentos=0;
            numeroAleatorio=rand.nextInt(100);

        do {
            intentos++;
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Intento número "+intentos);
            System.out.print("Ingrese un número: ");
            number=leer.nextInt();

            if (number == numeroAleatorio) {
                System.out.println();
                System.out.println("=====================================================");
                System.out.println("¡Felicidades! Adivinaste el número en "+intentos+" intentos :D");
                System.out.println("=====================================================");
                System.out.println("");
            } else {
                if (number < numeroAleatorio) {
                    System.out.println("El número a adivinar es mayor.");
                    System.out.println();
                } else {
                    System.out.println("El número a adivinar es menor.");
                    System.out.println();
                }
            }

            if (intentos == limite) {
                System.out.println("--------------------------------------------------");
                System.out.println("Lo siento, has alcanzado el límite de intentos :(");
                System.out.println("--------------------------------------------------");
                System.out.println("El número a adivinar era: "+numeroAleatorio+" :P ");
                System.out.println("¡Suerte a la próxima!");
                System.out.println("");
            }
        } while (number!=numeroAleatorio && intentos!=limite);            
        System.out.println("¡NOS VEMOS A LA SIGUIENTE! ^^"); 
        
            break;
    }
        }
          System.out.println("•¡SALIDA DEL PROGRAMA REALIZADA CON ÉXITO!•");
        
        }
      }
