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
public class Reyes_Eleana_Prueba1 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        leer.useDelimiter("\n");

        int opcion=0;
        //CONTADORES DE EJERCCIOS
        int ejercicio1=0, ejercicio2=0, ejercicio3=0, ejercicio4=0;
        while(opcion!=5){
    System.out.println("");
    System.out.println("···········Menú de Ejercicios···········");
    System.out.println("========================================");
    System.out.println("|     1- Ejercicio Palabra Alreves     |");
    System.out.println("|     2- Ejercicio Palíndromo & Vocal  |");
    System.out.println("|     3- Ejercicio Mayor y Menor       |");
    System.out.println("|     4- Ejercicio Votaciones          |");
    System.out.println("|     5- Salir del Menú                |");
    System.out.println("========================================");
    System.out.print("Ingrese una opción: (1/2/3/4/5):");
    opcion=leer.nextInt();

    switch(opcion){
        case 1: 
            System.out.println("\n");
            System.out.println("====================================");
            System.out.println("           PALABRA ALREVES          ");
            System.out.println("====================================");

        System.out.print("Ingresa una cadena: ");
        String palabra = leer.next();

        for (int contar=palabra.length()-1 ; contar>=0; contar--) {
                    char letra = palabra.charAt(contar);
                    System.out.print(letra);
                } 
            System.out.println();
            ejercicio1++;
            break;
        case 2:
            System.out.println("\n");
            System.out.println("====================================");
            System.out.println("         PALÍNDROMO Y VOCAL         ");
            System.out.println("====================================");
            verificarPalindromo();//No indica si hay que ingresar más palabras.
            ejercicio2++;

            break;
        case 3: 
            System.out.println("\n");
            System.out.println("====================================");
            System.out.println("            MAYOR Y MENOR          ");
            System.out.println("====================================");

            System.out.print("Ingresa la cantidad de números que desea ingresar: ");
            int cantidad=leer.nextInt();

            if (cantidad<=0) {
            System.out.println("La cantidad debe ser un número positivo.");
            return;
            }

            int numero;
            int mayor=Integer.MIN_VALUE;  
            int menor=Integer.MAX_VALUE; 

            for (int indice= 0; indice<cantidad; indice++) {
            System.out.print("Ingresa el número " + (indice + 1) + ": ");
            numero=leer.nextInt();

            if (numero>mayor) {
                mayor=numero;
            }

            if (numero<menor) {
                menor=numero;
            }
            }
            System.out.println("");
        System.out.println("El número mayor ingresado es: " + mayor);
        System.out.println("El número menor ingresado es: " + menor);            
             ejercicio3++;           
            break;
        case 4: 
            System.out.println("\n");
            System.out.println("====================================");
            System.out.println("              VOTACIONES          ");
            System.out.println("====================================");            

        System.out.print("Ingrese la cantidad de votantes en el país: ");
        int totalVotantes = leer.nextInt();

        if (totalVotantes<=0) {
            System.out.println("La cantidad de votantes debe ser un número positivo.");
            return;
        }

        int votosAzul=0;
        int votosRojo=0;
        int votosNegro= 0;
        int votosAmarillo=0;
        int votosNulos=0;

        for (int contar=1; contar<=totalVotantes; contar++) {
            System.out.print("Votante #" + contar + ", ingrese su voto"+
                             "\n(AZUL, ROJO, NEGRO o AMARILLO): ");
            String voto=leer.next().toUpperCase();

            if (voto.equals("AZUL")) {
                votosAzul++;
            } else if (voto.equals("ROJO")) {
                votosRojo++;
            } else if (voto.equals("NEGRO")) {
                votosNegro++;
            } else if (voto.equals("AMARILLO")) {
                votosAmarillo++;
            } else {
                votosNulos++;
            }
        }

        int votosValidos = votosAzul + votosRojo + votosNegro + votosAmarillo;
        double porcentajeValidos = (double) votosValidos / totalVotantes * 100;
            System.out.println("");
        System.out.println("»RESULTADOS DE LA VOTACIÓN«");
        System.out.println("---------------------------");
        System.out.println("Votos AZUL: " + votosAzul);
        System.out.println("Votos ROJO: " + votosRojo);
        System.out.println("Votos NEGRO: " + votosNegro);
        System.out.println("Votos AMARILLO: " + votosAmarillo);
        System.out.println("Votos Nulos: " + votosNulos);
            System.out.println("");
        
        if (porcentajeValidos>=60) {
            if (votosAzul>votosRojo && votosAzul>votosNegro && votosAzul>votosAmarillo) {
                System.out.println("La planilla ganadora es AZUL.");
            } else if (votosRojo>votosNegro && votosRojo>votosAmarillo) {
                System.out.println("La planilla ganadora es ROJO.");
            } else if (votosNegro>votosAmarillo) {
                System.out.println("La planilla ganadora es NEGRO.");
            } else {
                System.out.println("La planilla ganadora es AMARILLO.");
            }
        } else {
            System.out.println("VOTACIÓN FALLIDA, no se alcanzó el 60% de votos válidos.");
        }

            ejercicio4++;            
            break;
    }


        }
    System.out.println("\n");
    System.out.println(":::::::SALIDA DEL MENÚ REALIZADA CON ÉXITO:::::::");
        System.out.println("Se Ingreso a 'Palabra Alreves': "+ejercicio1+" vez/veces");
        System.out.println("Se Ingreso a 'Palíndromo & Vocal': "+ejercicio2+" vez/veces");
        System.out.println("Se Ingreso a 'Mayor y Menor': "+ejercicio3+" vez/veces");
        System.out.println("Se Ingreso a 'Votaciones': "+ejercicio4+" vez/veces");

    }
   private static void verificarPalindromo() {
        Scanner lea=new Scanner(System.in);

            System.out.print("Palabra a ingresar: ");
            String palabra=lea.nextLine();
            if (Palindromo(palabra)) {
            System.out.println("Si es Palíndromo: "+palabra+"\n");
            contarVocales(palabra);
            } else {
                System.out.println("No es Palíndromo: "+palabra+"\n");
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

public static void contarVocales(String palabra) {
        palabra = palabra.toLowerCase();
        int vocal_a = 0, vocal_e = 0, vocal_i = 0, vocal_o = 0, vocal_u = 0;
        int contador=0;
        char letra=' ';
        do {
            letra=palabra.charAt(contador);
            switch (letra){
                case 'a':
                    vocal_a=vocal_a+1;
                    break;
                case 'e':
                    vocal_e=vocal_e+1;
                    break;
                case 'i':
                    vocal_i=vocal_i+1;
                    break;
                case 'o':
                    vocal_o=vocal_o+1;
                    break;
                case 'u':
                    vocal_u=vocal_u+1;
                    break;
            }
            contador=contador+1;

        }while(contador<palabra.length());

        System.out.println("Cantidad de 'A': " + vocal_a);
        System.out.println("Cantidad de 'E': " + vocal_e);
        System.out.println("Cantidad de 'I': " + vocal_i);
        System.out.println("Cantidad de 'O': " + vocal_o);
        System.out.println("Cantidad de 'U': " + vocal_u);
    }



/*
import java.util.Random;
import java.util.Scanner;

public class JuegoAdivinanza {
    public static void main(String[] args) {
        int numAleatorio, indice, intentos = 0, number, limite = 10;

        limite = 10;
        intentos = 0;

        System.out.println("Bienvenido al juego de adivinar el número entre 1 y 100.");
        System.out.println();

        Random rand = new Random();

        for (indice = 1; indice <= 100; indice++) {
            numAleatorio = rand.nextInt(100);
        }

        do {
            intentos++;
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Intento número " + intentos);
            System.out.print("Ingrese un número: ");
            Scanner leer = new Scanner(System.in);
            number = leer.nextInt();

            if (number == numAleatorio) {
                System.out.println();
                System.out.println("=====================================================");
                System.out.println("¡Felicidades! Adivinaste el número en " + intentos + " intentos :D");
                System.out.println("=====================================================");
            } else {
                if (number < numAleatorio) {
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
                System.out.println("El número a adivinar era: " + numAleatorio + " :P ");
                System.out.println("¡Suerte a la próxima!");
            }
        } while (number != numAleatorio && intentos != limite);
    }
}

*/
/*
import java.util.Random;
import java.util.Scanner;

public class JuegoPiedraPapelTijera {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("¡Bienvenido al juego de Piedra, Papel o Tijera!");

        do {
            // Entrada de usuario
            System.out.print("Ingrese su elección (piedra, papel o tijera): ");
            String eleccionUsuario = scanner.nextLine().toLowerCase();

            // Validar la entrada del usuario
            while (!eleccionUsuario.equals("piedra") && !eleccionUsuario.equals("papel") && !eleccionUsuario.equals("tijera")) {
                System.out.print("Entrada no válida. Por favor, ingrese piedra, papel o tijera: ");
                eleccionUsuario = scanner.nextLine().toLowerCase();
            }

            // Elección de la computadora
            String[] opciones = {"piedra", "papel", "tijera"};
            int indiceEleccionComputadora = random.nextInt(opciones.length);
            String eleccionComputadora = opciones[indiceEleccionComputadora];

            // Comparación y anuncio del ganador
            System.out.println("La computadora elige: " + eleccionComputadora);

            if (eleccionUsuario.equals(eleccionComputadora)) {
                System.out.println("¡Es un empate!");
            } else if ((eleccionUsuario.equals("piedra") && eleccionComputadora.equals("tijera")) ||
                    (eleccionUsuario.equals("papel") && eleccionComputadora.equals("piedra")) ||
                    (eleccionUsuario.equals("tijera") && eleccionComputadora.equals("papel"))) {
                System.out.println("¡Felicidades! ¡Ganaste la ronda!");
            } else {
                System.out.println("¡Oh no! La computadora gana la ronda.");
            }

            // Pregunta de juego nuevamente
            System.out.print("¿Quieres jugar nuevamente? (sí/no): ");
            String respuesta = scanner.nextLine().toLowerCase();

            // Validar la respuesta
            while (!respuesta.equals("sí") && !respuesta.equals("no")) {
                System.out.print("Entrada no válida. Por favor, ingrese sí o no: ");
                respuesta = scanner.nextLine().toLowerCase();
            }

            // Salir del bucle si la respuesta es "no"
            if (respuesta.equals("no")) {
                break;
            }

        } while (true);

        System.out.println("Gracias por jugar. ¡Hasta luego!");
        scanner.close();
    }
}

*/
}