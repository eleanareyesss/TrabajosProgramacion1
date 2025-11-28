/*
***Investigación sobre ArrayList***
En el contexto de programación, un ArrayList es una estructura de datos dinámica que pertenece a las colecciones en Java. 
Es parte del paquete java.util y proporciona una implementación de la interfaz List. A diferencia de arrays convencionales, 
los ArrayList pueden cambiar de tamaño dinámicamente durante la ejecución del programa. 
Algunas características clave de los ArrayList incluyen:

•Tamaño Dinámico: Un ArrayList crece o decrece automáticamente según la necesidad de almacenar elementos.
•Acceso Rápido: Proporciona un acceso rápido y eficiente a elementos mediante su índice.
•Permite Elementos Duplicados: Puede contener elementos duplicados.
•Funciones Útiles: Ofrece funciones incorporadas para realizar operaciones comunes, como agregar, eliminar, buscar y modificar elementos.
•Uso de Tipos Genéricos: Puede ser parametrizado con un tipo específico, lo que brinda seguridad de tipo durante la compilación.
*/
package programacion1_parcial2;
import java.util.ArrayList;
import java.util.Scanner;

public class EjemploArrayList {
    public static void main(String[] args) {
     
        ArrayList<String> listaNombres=new ArrayList<>();
        Scanner leer=new Scanner(System.in);
        leer.useDelimiter("\n");
        
        int opcion=0;
        while(opcion!=6){
            System.out.println("====================================");
            System.out.println("          LISTADO DE NOMBRES        ");
            System.out.println("====================================");
            System.out.println("1- AGREGAR NOMBRE                   ");
            System.out.println("2- BUSCAR NOMBRE                    ");
            System.out.println("3- MODIFICAR NOMBRE                 ");
            System.out.println("4- ELIMINAR NOMBRE                  ");
            System.out.println("5- MOSTRAR NOMBRES                  ");
            System.out.println("6- SALIR                            ");
            System.out.println("====================================");
            System.out.print("Ingrese una opción (1/2/3): ");
            opcion=leer.nextInt();  
            
            switch(opcion){
                //AGREGAR
                case 1: 
                    System.out.println("");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                System.out.println("            AGREGAR NOMBRE          ");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                    boolean palabra=false;
                    while(!palabra){
                    System.out.print("Ingrese un nombre: ");
                    String nombre=leer.next().toUpperCase();
                    if(nombre.matches("^[a-zA-Z\\s]+$")) {
                        listaNombres.add(nombre);    
                        palabra=true;
                        } else{
                            System.out.println("Ingrese un nombre que solo contenga letras.");
                        }
                    }
                    palabra=false;
                    System.out.println("Nombre agregado correctamente.");
                    System.out.println("");
                    break;
                //BUSCAR    
                case 2: 
                    System.out.println("");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                System.out.println("             BUSCAR NOMBRE          ");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                    if (listaNombres.isEmpty()) {
                        System.out.println("La lista está vacía. No hay nombres para buscar.");
                    } else {
                        System.out.print("Ingrese el nombre a buscar: ");
                        String nombreBuscar=leer.next().toUpperCase();
                        if(listaNombres.contains(nombreBuscar)){
                            System.out.println("Nombre encontrado en la lista.");
                        } else{
                            System.out.println("Nombre no encontrado en la lista.");
                        }
                    }
                    System.out.println("");
                    break;
                //MODIFICAR    
                case 3:
                    System.out.println("");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                System.out.println("           MODIFICAR NOMBRE         ");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••"); 
                    if (listaNombres.isEmpty()) {
                        System.out.println("La lista está vacía. No hay nombres para modificar.");
                    } else {
                        System.out.print("Ingrese el nombre a modificar: ");
                        String nombreModificar=leer.next().toUpperCase();
                        if (listaNombres.contains(nombreModificar)) {
                            boolean nombreNuevo=false;
                            while(!nombreNuevo){
                            System.out.print("Ingrese el nuevo nombre: ");
                            String nuevoNombre=leer.next().toUpperCase();
                            if(nuevoNombre.matches("^[a-zA-Z\\s]+$")) {
                            int index=listaNombres.indexOf(nombreModificar);
                            listaNombres.set(index, nuevoNombre);
                            System.out.println("Nombre modificado correctamente.");   
                            nombreNuevo=true;
                            } else{
                                System.out.println("Ingrese un nombre que solo contenga letras.");
                            }   
                            }
                        } else {
                            System.out.println("Nombre no encontrado en la lista.");
                        }
                    }
                    System.out.println("");
                    break;
                //ELIMINAR    
                case 4: 
                    System.out.println("");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                System.out.println("           ELIMINAR NOMBRE          ");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                    if (listaNombres.isEmpty()) {
                        System.out.println("La lista está vacía. No hay nombres para eliminar.");
                    } else {
                        System.out.print("Ingrese el nombre a eliminar: ");
                        String nombreEliminar=leer.next().toUpperCase();
                        if (listaNombres.remove(nombreEliminar)) {
                            System.out.println("Nombre eliminado correctamente.");
                        } else {
                            System.out.println("Nombre no encontrado en la lista.");
                        }
                    }
                    System.out.println("");
                    break;
                //MOSTRAR    
                case 5: 
                    System.out.println("");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••");
                System.out.println("           MOSTRAR NOMBRES          ");
                System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••"); 
                    if (listaNombres.isEmpty()) {
                        System.out.println("La lista está vacía.");
                    } else {
                        System.out.println("Lista de nombres:");
                        System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
                        for (String nombres : listaNombres) {
                            System.out.println(nombres);
                        }
                    }
                    System.out.println("");
                    break;
                
            }
        }
    System.out.println("");
    System.out.println("» SALIENDO DEL PROGRAMA «");    
    }
}
