/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion1_clase;

/**
 *
 * @author elean
 */
import java.util.Scanner;

public class OperadorTernarioDemo {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);

        while (true) {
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
        System.out.print("Ingrese una opción: (1/2/3/4) ");
        int opcion=leer.nextInt();

            switch (opcion) {
                case 1:
                    escenarioValorConstante();
                    break;
                case 2:
                    escenarioConVariables();
                    break;
                case 3:
                    escenarioConFormulas();
                    break;
                case 4:
                    System.out.println("» SALIENDO DE OPERADOR TERNARIO «");
                    System.exit(0);
                default:
                    System.out.println("Opción no válida. Por favor, elija una opción válida.");
            }
        }
    }


    private static void escenarioValorConstante() {
        Scanner leer=new Scanner(System.in);
        System.out.println("________________________");
        System.out.println("       PAR O IMPAR      ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.print("Ingrese un número: ");
        int numero=leer.nextInt();


        String resultado=(numero%2 == 0) ? "par" : "impar";
        System.out.println("El número ingresado es " + resultado);
        System.out.println("");
    }

    // Escenario 2: Uso con variables
    private static void escenarioConVariables() {
        Scanner leer=new Scanner(System.in);
        System.out.println("________________________");
        System.out.println("      MAYOR O MENOR     ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.print("Ingrese el primer número: ");
        int numero1=leer.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int numero2=leer.nextInt();

        // Usar el operador ternario para determinar si num1 es mayor que num2
        String resultado=(numero1>=numero2) ? +numero1+" es mayor" : +numero2+"es mayor o igual";
        System.out.println(resultado);
        System.out.println("");
    }

    // Escenario 3: Uso con fórmulas
    private static void escenarioConFormulas() {
        Scanner leer=new Scanner(System.in);
        System.out.println("________________________");
        System.out.println("       TIPO DE EDAD     ");
        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
        System.out.print("Ingrese su edad: ");
        int edad=leer.nextInt();

        // Usar el operador ternario para determinar si la persona es menor de edad
        if (edad<18 || edad>18){
        String resultado = (edad < 18) ? "Es menor de edad" : "Es mayor de edad";
        System.out.println(resultado);
        } else if (edad>=60){
        var resultado = (edad>=60) ? "Es tercera edad" : "Es tercera edad";
        System.out.println(resultado);        
    }
    }
    }


