/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package IISEMESTRE;

import java.util.Scanner;

/**
 *
 * @author jenniferbueso
 */

//Clase Jugador - Jennifer
class Jugador {
    private String nombre;
    private String simbolo;

    public Jugador(String nombre, String simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSimbolo() {
        return simbolo;
    }
}

//Clase Tablero - Eleana
class Tablero {
    private String[][] tablero;

    public Tablero() {
        tablero = new String[][] { {"[0,0]", "[0,1]", "[0,2]"}, {"[1,0]", "[1,1]", "[1,2]"}, {"[2,0]", "[2,1]", "[2,2]"} };
    }

    //Jennifer
    public void mostrarTablero() {
        int contador=0;
            System.out.println();
            // Mostrar el tablero
            for (int indice = 0; indice < 3; indice++) {
                int contador2=0;
                for (int j = 0; j < 3; j++) {
                    System.out.print(" " + tablero[indice][j]);
                    
                    //Para no imprimir último símbolo
                    if (contador2 < 2) {
                        System.out.print(" | ");
                        contador2+=1;
                    }
                }
                System.out.println();
                
                //Para no imprimir última fila
                if (contador < 2) {
                    System.out.println(" - - - + - - - + - - -");
                    contador+=1;
                }
            }
    }

    //Jennifer
    public boolean marcarCasilla(int fila, int columna, String simbolo) {
        if (fila >= 0 && fila < 3 && columna >= 0 && columna < 3 && (tablero[fila][columna] == "[0,0]") || (tablero[fila][columna] == "[0,1]") || (tablero[fila][columna] == "[0,2]") || 
                                                                    (tablero[fila][columna] == "[1,0]") || (tablero[fila][columna] == "[1,1]") || (tablero[fila][columna] == "[1,2]") ||    
                                                                    (tablero[fila][columna] == "[2,0]") || (tablero[fila][columna] == "[2,1]") || (tablero[fila][columna] == "[2,2]")) {
            tablero[fila][columna] = simbolo;
            return true;
        }
        return false;
    }

    //Eleana
    public boolean verificarGanador(String simbolo) {
        // Verificar filas y columnas
        for (int i = 0; i < 3; i++) {
            if ((tablero[i][0].equals(simbolo) && tablero[i][1].equals(simbolo) && tablero[i][2].equals(simbolo)) ||
                (tablero[0][i].equals(simbolo) && tablero[1][i].equals(simbolo) && tablero[2][i].equals(simbolo))) {
                return true;
            }
        }

        // Verificar diagonales
        return (tablero[0][0].equals(simbolo) && tablero[1][1].equals(simbolo) && tablero[2][2].equals(simbolo)) ||
                (tablero[0][2].equals(simbolo) && tablero[1][1].equals(simbolo) && tablero[2][0].equals(simbolo));
    }
    
    //Eleana
    public boolean tableroLleno() {
        for (String[] fila : tablero) {
            for (String columnas : fila) {
                if (columnas.equals("[0,0]") || columnas.equals("[0,1]") || columnas.equals("[0,2]") ||
                    columnas.equals("[1,0]") || columnas.equals("[1,1]") || columnas.equals("[1,2]") ||
                    columnas.equals("[2,0]") || columnas.equals("[2,1]") || columnas.equals("[2,2]")) {
                    return false;
                }
            }
        }
        return true;
    }
}

public class TicTacToe {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        //Eleana
        System.out.println("================================");
        System.out.println("           TIC TAC TOE          ");
        System.out.println("================================");
        System.out.println("   ¡Bienvenido a Tic Tac Toe!");
        System.out.print("Nombre del Jugador 1 (X): ");
        String nombreJugador1 = lector.next();

        System.out.print("Nombre del Jugador 2 (O): ");
        String nombreJugador2 = lector.next();

        Jugador jugador1 = new Jugador(nombreJugador1, "  X  ");
        Jugador jugador2 = new Jugador(nombreJugador2, "  O  ");

        Tablero tablero = new Tablero();
        Jugador jugadorActual = jugador1;

        //Jennifer
        while (true) {
            tablero.mostrarTablero();

            System.out.println("Turno de " + jugadorActual.getNombre() + "(" + jugadorActual.getSimbolo() + ")" + ":");
            System.out.print("Ingrese la fila (0-2): ");
            int fila = lector.nextInt();
            System.out.print("Ingrese la columna (0-2): ");
            int columna = lector.nextInt();

            if (tablero.marcarCasilla(fila, columna, jugadorActual.getSimbolo())) {
                if (tablero.verificarGanador(jugadorActual.getSimbolo())) {
                    tablero.mostrarTablero();
                    System.out.println(" *** " + jugadorActual.getNombre() + " ha ganado! ***");
                    break;
                } else if (tablero.tableroLleno()) {
                    tablero.mostrarTablero();
                    System.out.println("  *** ¡EMPATE! ***");
                    break;
                }

                jugadorActual = (jugadorActual == jugador1) ? jugador2 : jugador1;
            } else {
                System.out.println("Coordenada incorrecta o celda ocupada. Inténtelo de nuevo.");
            }
        }
    }
}