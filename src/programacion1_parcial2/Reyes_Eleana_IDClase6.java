/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_parcial2;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author elean
 */
public class Reyes_Eleana_IDClase6 {
    private static final String[] PALABRAS={"HONDURAS", "MEXICO", "ARGENTINA", "BRASIL", "COLOMBIA", "ITALIA", "FRANCIA", "NICARAGUA", "CANADA", "CHILE"};
    public static void main(String[] args) {
           Scanner leer=new Scanner(System.in);
           Random random = new Random();
           leer.useDelimiter("\n");
       
       int opcion=0;
       while(opcion!=3){
            System.out.println("====================================");
            System.out.println("            MENÚ DE JUEGO           ");
            System.out.println("====================================");
            System.out.println("1- ADIVINA LA PALABRA               ");
            System.out.println("2- CAMBIAR PALABRAS                 ");
            System.out.println("3- SALIR                            ");
            System.out.println("====================================");
            System.out.print("Ingrese una opción (1/2/3): ");
            opcion=leer.nextInt(); 
            
            switch(opcion){
                case 1:
                    System.out.println("");
                    System.out.println("¡Bienvenido a...!");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                System.out.println("          ADIVINA LA PALABRA        ");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                
                    String palabraAdivinar=PALABRAS[random.nextInt(PALABRAS.length)];
                    int oportunidades=5;
                    char palabraGuiones[]=new char[palabraAdivinar.length()];
                    for(int indice=0; indice<palabraGuiones.length; indice++) {
                        palabraGuiones[indice]='_';
                    }

                    while(oportunidades>0) {
                        System.out.print("Oportunidades = "+oportunidades+ 
                                       "\nPalabra: ");
                        for(char cambiarGuion : palabraGuiones) {
                            System.out.print(cambiarGuion + " ");
                        }
                        System.out.print("\nIngrese un carácter: ");
                        char letra=leer.next().toUpperCase().charAt(0);
                        
                        if (!Character.isLetter(letra)) {
                            System.out.println("Ingrese solo caracteres del alfabeto.");
                            continue;
                        }

                        boolean acierto=false;
                        for(int indice=0; indice<palabraAdivinar.length(); indice++) {
                            if (palabraAdivinar.charAt(indice)==letra) {
                                palabraGuiones[indice]=letra;
                                acierto=true;
                            }
                        }

                        if(acierto){
                            System.out.println("__________________________");
                            System.out.println("¡LE PEGASTE A UN CARÁCTER!");
                            System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
                        } else{
                            System.out.println("____________________________________");
                            System.out.println("LA PALABRA NO CONTIENE ESE CARÁCTER.");
                            oportunidades--;
                            System.out.println("Oportunidades = "+oportunidades);
                            System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");                            
                        }

                        if(String.valueOf(palabraGuiones).equals(palabraAdivinar)){
                            System.out.println("--------------------------------------");
                            System.out.println("¡FELICIDADES! \nHas adivinado la palabra: "+palabraAdivinar);
                            System.out.println("--------------------------------------");
                            break;
                        }
                    }

                    if(oportunidades==0){
                        System.out.println("***Lo siento, te has quedado sin oportunidades*** \nLa palabra era: "+palabraAdivinar);
                    }
                    
                    break;
                case 2: 
                    System.out.println("");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                System.out.println("         CAMBIAR LAS PALABRAS        ");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••"); 
                    System.out.println("Ingrese 10 nuevas palabras:");
                    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
                    for (int indice=0; indice<PALABRAS.length; indice++) {
                        boolean palabraEsLetra=false;
                        while(!palabraEsLetra){
                        System.out.print("Palabra "+(indice + 1)+": ");
                        String palabraIngresada=leer.next().toUpperCase();
                        
                        if (palabraIngresada.matches("^[A-Za-z]+$")) {
                            PALABRAS[indice]=palabraIngresada;
                        palabraEsLetra=true;
                        } else {
                            System.out.println("Ingrese una palabra que solo contenga letras.");
                        }
                        }
                    }
                    System.out.println("***PALABRAS ACTUALIZADAS CON ÉXITO***");
                    System.out.println("");
                    break;    
            }
        if(opcion>3 || opcion<1){
            System.out.println("Opción no válida. Intentelo de nuevo.");
        }
       }
        System.out.println("");
       System.out.println("» SALIENDO DEL PROGRAMA «");        
    }
}
