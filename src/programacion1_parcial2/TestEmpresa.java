
package programacion1_parcial2;
import java.util.Scanner;

public class TestEmpresa{
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        leer.useDelimiter("\n");

        System.out.print("Ingrese el nombre de la empresa: ");
        String nombreEmpresa=leer.next();
        System.out.print("Ingrese la cantidad máxima de empleados: ");
        int maxEmpleados=leer.nextInt();

        Empresa empresa = new Empresa(nombreEmpresa, maxEmpleados);
        int opcion;

        do {
            System.out.println("");
            System.out.println("••••••••••••••••MENÚ EMPRESA••••••••••••••");
            System.out.println("1. Agregar Empleado              ");
            System.out.println("2. Listar Empleados              ");
            System.out.println("3. Pagar Empleado                ");
            System.out.println("4. Actualizar Horas de Trabajo   ");
            System.out.println("5. Buscar Empleado               ");
            System.out.println("6. Salir                         ");
            System.out.println("•••••••••••••••••••••••••••••••••••••••••••••••");
            System.out.print("Ingrese la opción deseada: ");
            opcion=leer.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("");
                    System.out.println("--- Agregar Empleado ---");
                    System.out.println("------------------------");
                    System.out.print("Ingrese el código del empleado: ");
                    int codigoAgregar=leer.nextInt();
                    System.out.print("Ingrese el nombre del empleado: ");
                    String nombreAgregar=leer.next();

                    if (empresa.agregarEmpleado(codigoAgregar, nombreAgregar)) {
                        System.out.println("Empleado agregado correctamente.");
                    } else {
                        System.out.println("No se pudo agregar al empleado. ¡Código duplicado o capacidad máxima alcanzada!");
                    }
                    break;
   
                case 2:
                    System.out.println("");
                    System.out.println("--- Lista de Empleados ---");
                    System.out.println("--------------------------");
                    empresa.lista();
                    break;

                case 3:
                    System.out.println("");
                    System.out.println("--- Pagar Empleado ---");
                    System.out.println("----------------------");
                    System.out.print("Ingrese el código del empleado: ");
                    int codigoPagar=leer.nextInt();
                    double pago=empresa.pagarEmpleado(codigoPagar);
                    System.out.println("El pago del empleado es: L." + pago);
                    break;

                case 4:
                    System.out.println("");
                    System.out.println("--- Actualizar Horas de Trabajo ---");
                    System.out.println("-----------------------------------");
                    System.out.print("Ingrese el código del empleado: ");
                    int codigoActualizar=leer.nextInt();
                    System.out.print("Ingrese las nuevas horas de trabajo: ");
                    double horasActualizar=leer.nextDouble();
                    empresa.setHorasTrabajo(codigoActualizar, horasActualizar);
                    break;
                    
                case 5:
                    System.out.println("");
                    System.out.println("--- Buscar Empleado ---");
                    System.out.println("-----------------------");
                    System.out.print("Ingrese el código del empleado a buscar: ");
                    int codigoBuscar=leer.nextInt();
                    EmpleadoPorHora empleadoEncontrado=empresa.buscar(codigoBuscar);
                    if (empleadoEncontrado!=null) {
                        System.out.println("Empleado encontrado: ");
                        empleadoEncontrado.perfil();
                    } else {
                        System.out.println("Empleado no encontrado. ");
                    }
                    break;    

            }
        } while (opcion!=6);
        System.out.println("SALIDA DEL PROGRAMA REALIZADA CON ÉXITO");
    }
    }


