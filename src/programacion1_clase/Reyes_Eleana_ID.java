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
public class Reyes_Eleana_ID {
public static void main(String[] args){

    Scanner leer=new Scanner(System.in); 
    int opcion;
    do {
    System.out.println("···········Menú de Ejercicios···········");
    System.out.println("========================================");
    System.out.println("|        1- Ejercicio de Pagos         |");
    System.out.println("|        2- Ejercicio de Horas         |");
    System.out.println("|        3- Ejercicio de Clases        |");
    System.out.println("|        4- Salir del Menú             |");
    System.out.println("========================================");
    System.out.print("Ingrese una opción: (1/2/3/4):");
    opcion=leer.nextInt();



        switch (opcion){
            case 1:
                //Ejercicio Pagos
                System.out.println("---Información del Empleado---");
                System.out.print("Código: ");
                int codigo=leer.nextInt();
                leer.nextLine();
                System.out.print("Nombre Completo: ");
                String nombre=leer.nextLine();
                System.out.print("Salario Base por hora: $35.99\n");
                System.out.print("Horas Trabajadas: ");
                int horasTrabajadas=leer.nextInt();
                System.out.print("""
                                 =========== Categor\u00edas ===========
                                 Categor\u00eda 1 - $40 por hora extra
                                 Categor\u00eda 2 - $50 por hora extra
                                 Categor\u00eda 3 - $85 por hora extra
                                 Categor\u00eda 4 - $0 por hora extra
                                 Ingrese la Categor\u00eda (1, 2, 3 o 4): """);

                int categoria=leer.nextInt();

                if (categoria<1 || categoria>4) {
                    System.out.println("Categoría no válida.");
                } else {
                    double salarioBase=35.99*horasTrabajadas;
                    double salarioHorasExtras = 0;
                    String categoriaEmpleado="";


                    if (horasTrabajadas>40 && categoria<=4) {
                        int horasExtras = Math.min(horasTrabajadas- 40, 15);
                        switch (categoria) {
                            case 1 -> salarioHorasExtras=horasExtras*40.0;
                            case 2 -> salarioHorasExtras=horasExtras*50.0;
                            case 3 -> salarioHorasExtras=horasExtras*85.0;
                            case 4 -> salarioHorasExtras=horasExtras*00.0;
                        }
                    }

                    if (categoria<=4) {
                        switch (categoria) {
                            case 1:
                                categoriaEmpleado="1 $40 por hora extra";
                                break;
                            case 2:
                                categoriaEmpleado="2 $40 por hora extra";
                                break;
                            case 3:
                                categoriaEmpleado="3 $40 por hora extra";
                            case 4:
                                categoriaEmpleado="4 $0 por hora extra";
                                break;
                        }
                    }

                    double salarioNeto=salarioBase+salarioHorasExtras;

                    System.out.println("\n\n----- Boleta de Pago-----");
                    System.out.println("Código: "+codigo);
                    System.out.println("Nombre Completo: "+nombre);
                    System.out.println("Salario Base: "+salarioBase+" $");
                    System.out.println("Horas Trabajadas: "+horasTrabajadas);
                    System.out.println("Categoría: "+categoriaEmpleado);
                    System.out.println("Horas extras: "+(horasTrabajadas>40 ? Math.min(horasTrabajadas-40,15) : 0));
                    System.out.println("Salario Neto: $"+salarioNeto);
                }  
                        System.out.println("\n\n");
                break;
            case 2:
                //Ejercicio Horas
                System.out.print("Ingrese un número de segundos: ");
                int segundos=leer.nextInt();


                    if (segundos <= 0) {
                        System.out.println("No se permite ese valor.");
                    } else {
                        int horas=segundos/3600;
                        segundos%=3600;
                        int minutos=segundos/60;
                        segundos%=60;

                        System.out.println(">> "+horas+" Hora(s) >> "+
                                minutos+" minutos >> "+
                                segundos+" segundos");

                }
                            System.out.println("\n");      
                break;
            case 3:      
                //Ejercicio Clases
                 System.out.print("Ingrese la fecha actual (ejemplo: lunes, 19/10): ");
                 String entrada=leer.next().toLowerCase();

    if (entrada.matches("^[a-zA-Z]+, \\d{1,2}/\\d{1,2}$")) {
        int coma = entrada.indexOf(',');
        int barra = entrada.indexOf('/');
        String diaSemana = entrada.substring(0, coma);

        int dia=Integer.parseInt(entrada.substring(coma + 2, barra));
        int mes=Integer.parseInt(entrada.substring(barra + 1));

        switch (diaSemana) {
            case "lunes":
                if (mes>12 || dia>31) {
                    System.out.println("Error: Fecha inválida.");
                } else {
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
                break;
            case "martes":
                if (mes>12 || dia>31) {
                    System.out.println("Error: Fecha inválida.");
                } else {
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
                break;
            case "miércoles":
                if (mes>12 || dia>31) {
                    System.out.println("Error: Fecha inválida.");
                } else {
//miercoles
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
                break;
            case "jueves":
                if (mes>12 || dia>31) {
                    System.out.println("Error: Fecha inválida.");
                } else {
//jueves
    System.out.print("Porcentaje de asistencia a clase: ");
    double asistencia=leer.nextDouble();

    if (asistencia>50) {
        System.out.println("Asistió la mayoría. \nUn porcentaje de "+asistencia+"%");
    } else {
        System.out.println("No asistió la mayoría. \nUn porcentaje de "+asistencia+"%");
    }  
                }
                break;
            case "viernes":
                if ((mes==1 || mes==7) && dia==1){
                        System.out.print("Comienzo de un Nuevo Ciclo\n");
    System.out.print("Ingrese cantidad de Alumnos del Nuevo Ciclo: ");
    int cantidadAlumnos=leer.nextInt();
    System.out.print("Ingrese el Precio por cada Alumno: $. ");
    double precioAlumnos=leer.nextDouble(); 

    double totalIngreso=0;
    totalIngreso=cantidadAlumnos*precioAlumnos;

    System.out.println("El Ingreso Total fue de: $."+totalIngreso);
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
                 System.out.println("\n");
                break;

        }
    }while (opcion!=4);{

}
    System.out.println("\n");
     System.out.println(":::::::Salida del Menú Realizada con Éxito:::::::");
   }
}
