
package programacion1_parcial2;
import java.util.ArrayList;
import java.util.Scanner;

public class GestionContactos {

    public static void main(String[] args) {
        ArrayList<Contacto> listaContactos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMenú:");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Modificar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Mostrar todos los contactos");
            System.out.println("6. Salir");
            System.out.print("Ingrese la opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea después de nextInt()

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del contacto: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese el número de teléfono: ");
                    String telefono = scanner.nextLine();
                    listaContactos.add(new Contacto(nombre, telefono));
                    System.out.println("Contacto agregado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese el nombre del contacto a buscar: ");
                    String nombreBuscar = scanner.nextLine();
                    boolean encontradoBuscar = false;
                    for (Contacto contacto : listaContactos) {
                        if (contacto.getNombre().equalsIgnoreCase(nombreBuscar)) {
                            System.out.println("Contacto encontrado:");
                            System.out.println(contacto);
                            encontradoBuscar = true;
                            break;
                        }
                    }
                    if (!encontradoBuscar) {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre del contacto a modificar: ");
                    String nombreModificar = scanner.nextLine();
                    boolean encontradoModificar = false;
                    for (Contacto contacto : listaContactos) {
                        if (contacto.getNombre().equalsIgnoreCase(nombreModificar)) {
                            System.out.print("Ingrese el nuevo número de teléfono: ");
                            String nuevoTelefono = scanner.nextLine();
                            contacto.setTelefono(nuevoTelefono);
                            System.out.println("Contacto modificado correctamente.");
                            encontradoModificar = true;
                            break;
                        }
                    }
                    if (!encontradoModificar) {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el nombre del contacto a eliminar: ");
                    String nombreEliminar = scanner.nextLine();
                    boolean encontradoEliminar = false;
                    for (Contacto contacto : listaContactos) {
                        if (contacto.getNombre().equalsIgnoreCase(nombreEliminar)) {
                            listaContactos.remove(contacto);
                            System.out.println("Contacto eliminado correctamente.");
                            encontradoEliminar = true;
                            break;
                        }
                    }
                    if (!encontradoEliminar) {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 5:
                    System.out.println("\nLista de contactos:");
                    for (Contacto contacto : listaContactos) {
                        System.out.println(contacto);
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, ingrese una opción válida.");
            }
        } while (opcion != 6);
    }
}

class Contacto {
    private String nombre;
    private String telefono;

    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\nTeléfono: " + telefono;
    }
}

