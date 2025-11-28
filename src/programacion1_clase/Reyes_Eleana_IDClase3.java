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
public class Reyes_Eleana_IDClase3 {
    public static void main(String[] args){
       Scanner leer=new Scanner(System.in);
       leer.useDelimiter("\n");
       int opcion=0;
       while(opcion!=4){
            System.out.println("====================================");
            System.out.println("         MENÚ DE EJERCICIOS         ");
            System.out.println("====================================");
            System.out.println("1- EL EJERCICIO TERNARIO            ");
            System.out.println("2- EL EJERCICIO SUMA                ");
            System.out.println("3- EL EJERCICIO PIRAMIDE INVERTIDA  ");
            System.out.println("4- SALIR                            ");
            System.out.println("====================================");
            System.out.print("Ingrese una opción (1/2/3/4): ");
            opcion=leer.nextInt();
        
//Ejercicio 1        
        if(opcion==1){
        int opcion2=0;
 while (opcion2!=4) {
     System.out.println("\n");
        System.out.println("·····································");
        System.out.println("··········OPERADOR TERNARIO··········");
        System.out.println("·····································");            
        System.out.println("»»»»»    ESCOJA UN ESCENARIO    «««««");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.println("1- USO DE VALOR CONSTANTE            ");
        System.out.println("2- USO CON VARIABLES                 ");
        System.out.println("3- USO CON FÓRMULAS                  ");
        System.out.println("4- SALIR                             ");
        System.out.println("_____________________________________");    
        System.out.print("Ingrese una opción (1/2/3/4): ");
        opcion2=leer.nextInt();

            switch (opcion2) {
                case 1:
        System.out.println("________________________");
        System.out.println("       PAR O IMPAR      ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.print("Ingrese un número: ");
        int numero=leer.nextInt();


        String resultado=(numero%2 == 0) ? "par" : "impar";
        System.out.println("El número ingresado es " + resultado);
        System.out.println("");
                    break;
                case 2:
        System.out.println("________________________");
        System.out.println("      MAYOR O MENOR     ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.print("Ingrese el primer número: ");
        int numero1=leer.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int numero2=leer.nextInt();

        String resultado2=(numero1>=numero2) ? +numero1+" es mayor o igual" : +numero2+" es mayor o igual";
        System.out.println(resultado2);
        System.out.println("");                    
        break;
                case 3:
        System.out.println("________________________");
        System.out.println("       TIPO DE EDAD     ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.print("Ingrese su edad: ");
        int edad=leer.nextInt();


        if (edad<18 || edad>18){
        String resultado3 = (edad < 18) ? "Es menor de edad" : "Es mayor de edad";
        System.out.println(resultado3);
        } else if (edad>=60){
        var resultado3 = (edad>=60) ? "Es tercera edad" : "Es tercera edad";
        System.out.println(resultado3); 
            System.out.println("");
        break;                          
            }
        }              
 }
                    System.out.println("» SALIENDO DE OPERADOR TERNARIO «");
                    System.out.println("\n"); 
        }

//Ejercicio 2
        else if(opcion==2){
        System.out.println("····································");
        System.out.println("···········EJERCICIO SUMA···········");
        System.out.println("····································");
        System.out.print("Ingresa un número entero (no negativo): ");
        String numeroTexto=leer.next();

        if (esNumeroValido(numeroTexto)) {
            int sumar=0;
            String digitos="";

            for (int contar=0; contar<numeroTexto.length(); contar++) {
                int digito=Integer.parseInt(numeroTexto.substring(contar, contar+1));
                sumar+=digito;
                digitos+=digito;

                if (contar<numeroTexto.length()-1) {
                    digitos+=" + ";
                }
            }

            System.out.println("Sumandos: " +digitos+" = "+sumar);
        } else {
            System.out.println("Entrada no válida. Por favor, ingresa un número entero no negativo.");
        }
            System.out.println("\n");
        }
    
//Ejercicio 3    
        else if(opcion==3){
        System.out.println("·····································");
        System.out.println("····EJERCICIO PIRAMIDE INVERTIDA·····");
        System.out.println("·····································");            
        System.out.print("Ingrese el número de filas para la pirámide invertida: ");
        int numFilas=leer.nextInt();

        for (int inicio=1; inicio<=numFilas; inicio++) {
            for (int contar=1; contar<inicio; contar++) {
                System.out.print(" "); // Imprimir espacios dobles
            }

            for (int numero=inicio; numero<=numFilas; numero++) {
                System.out.print(numero);
            }

            for (int numero2=numFilas-1; numero2>=inicio; numero2--) {
                System.out.print(numero2);
            }

            System.out.println();
        }
       }
            System.out.println("\n");
    }
       System.out.println("» SALIENDO DEL PROGRAMA «");   
    }
    
    
    public static boolean esNumeroValido(String str) {
        if (str==null || str.isEmpty()) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }     
}

