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

public class Reyes_Eleana_IDEjercicio3 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);

        
        System.out.print("Ingrese la fecha actual (ejemplo: lunes, 19/10): ");
        String entrada=leer.nextLine().toLowerCase();

       
        if (entrada.matches("^[a-zA-Z]+, \\d{1,2}/\\d{1,2}$")) {
            String[] partes=entrada.split(", ");
            String diaSemana=partes[0];
            String fecha=partes[1];
            
            int dia=Integer.parseInt(fecha.split("/")[0]);
            int mes=Integer.parseInt(fecha.split("/")[1]);

            
            switch (diaSemana) {
                case "lunes":
                    if (mes>12 || dia>31) {
                        System.out.println("Error: Fecha inválida.");
                    } else {
                        procesarNivelInicial(leer);
                    }
                    break;
                case "martes":
                    if (mes>12 || dia>31) {
                        System.out.println("Error: Fecha inválida.");
                    } else {
                        procesarNivelIntermedio(leer);
                    }
                    break;
                case "miércoles":
                    if (mes>12 || dia>31) {
                        System.out.println("Error: Fecha inválida.");
                    } else {
                        procesarNivelAvanzado(leer);
                    }
                    break;
                case "jueves":
                    if (mes>12 || dia>31) {
                        System.out.println("Error: Fecha inválida.");
                    } else {
                        procesarPracticaHablada(leer);
                    }
                    break;
                case "viernes":
                    if ((mes==1 || mes==7) && dia==1){
                        procesarInglesParaViajeros(leer);
                    } else {
                    System.out.println("No se inicia el comienzo de ciclo");    
                    }
                    break;
                default:
                    System.out.println("Error: Día de la semana no válido.");
                    break;
            }
        } else {
            System.out.println("Error: Formato de fecha incorrecto.");
        }

        leer.close();
    }
//lunes
    public static void procesarNivelInicial(Scanner leer) {
        System.out.print("¿Se tomaron exámenes? (SI/NO): ");
        char respuesta= leer.next().charAt(0);
        
        if (respuesta == 'S' || respuesta == 's') {
            System.out.print("Número de alumnos aprobados: ");
            int aprobados = leer.nextInt();
            System.out.print("Número de alumnos reprobados: ");
            int reprobados = leer.nextInt();
            
            double porcentajeAprobados= (double) aprobados/(aprobados+reprobados)*100;
            System.out.println("Porcentaje de aprobados: "+porcentajeAprobados+"%");
        } else {
            System.out.println("Tuvieron un maravilloso día de clases");
        }
    }
//martes
    public static void procesarNivelIntermedio(Scanner leer) {
        System.out.print("¿Se tomaron exámenes? (SI/NO): ");
        char respuesta=leer.next().charAt(0);
        
        if (respuesta == 'S' || respuesta == 's') {
            System.out.print("Número de alumnos aprobados: ");
            int aprobados=leer.nextInt();
            System.out.print("Número de alumnos reprobados: ");
            int reprobados=leer.nextInt();
            
            double porcentajeAprobados=(double) aprobados/(aprobados+reprobados)*100;
            System.out.println("Porcentaje de aprobados: "+porcentajeAprobados+"%");
        } else {
            System.out.println("Tuvieron un maravilloso día de clases");
        }
    }
//miercoles
    public static void procesarNivelAvanzado(Scanner leer) {
        System.out.print("¿Se tomaron exámenes? (SI/NO): ");
        char respuesta=leer.next().charAt(0);
        
        if (respuesta == 'S' || respuesta == 's') {
            System.out.print("Número de alumnos aprobados: ");
            int aprobados=leer.nextInt();
            System.out.print("Número de alumnos reprobados: ");
            int reprobados=leer.nextInt();
            
            double porcentajeAprobados=(double) aprobados/(aprobados+reprobados)*100;
            System.out.println("Porcentaje de aprobados: "+porcentajeAprobados+"%");
        } else {
            System.out.println("Tuvieron un maravilloso día de clases");
        }
    }
    //jueves
    public static void procesarPracticaHablada(Scanner leer) {
        System.out.print("Porcentaje de asistencia a clase: ");
        double asistencia=leer.nextDouble();
        
        if (asistencia>50) {
            System.out.println("Asistió la mayoría. \nUn porcentaje de "+asistencia+"%");
        } else {
            System.out.println("No asistió la mayoría. \nUn porcentaje de "+asistencia+"%");
        }  
    
    }
    //viernes
    public static void procesarInglesParaViajeros(Scanner leer) {
        System.out.print("Comienzo de un Nuevo Ciclo\n");
        System.out.print("Ingrese cantidad de Alumnos del Nuevo Ciclo: ");
        int cantidadAlumnos=leer.nextInt();
        System.out.print("Ingrese el Precio por cada Alumno: $. ");
        double precioAlumnos=leer.nextDouble(); 
        
        double totalIngreso=0;
        totalIngreso=cantidadAlumnos*precioAlumnos;
        
        System.out.println("El Ingreso Total fue de: $."+totalIngreso);
      
    }
}
