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
public class Factura {
    public static void main(String[] args){
       Scanner lea=new Scanner(System.in);
       lea.useDelimiter("\n");
       /*
       Tipos de datos co funciones de Scanner
       int-nextInt()
       String-nextLine() o next()
       double-nextDouble()
       boolean-nextBoolean()
       char-String or Function.charAt(int index)
       */
       
        System.out.print("Ingresar Producto: ");
        String producto=lea.next();
        System.out.print("Ingresar Cantidad: ");
        double cantidad=lea.nextDouble();
        System.out.print("Ingresar Precio: L.");
        double precio=lea.nextDouble();
        System.out.print("Ingresar Edad: ");
        int edad=lea.nextInt();
        System.out.print("¿Tiene Seguro Medico? (SI/NO): ");
        String respuesta=lea.next();
        System.out.print("¿Es Empleado/a? (SI/NO): ");
        String empleado=lea.next();
        
        
        double subtotal=0, isv=0, total=0, descuento=0;
        String porcentaje="0%";
        String tipoDescuento="nada";
        subtotal=cantidad*precio;
        isv=subtotal*0.15;
        
        /*
        Tipos de descuento
        1- Tercera Edad-60%
        2- Si tiene un plan medico o seguro-80%
        3- Si es empleado-40%
        */
        
        /*
        Conectivos Logicos en Java
        1- Y - &&
        2- O - ||
        */
        
        if (edad>=60){
        tipoDescuento="Tercera Edad";
        descuento= subtotal*0.6;
        porcentaje="60%";
        } else if ("SI".equalsIgnoreCase(respuesta)){
          tipoDescuento="Plan Medico";
          descuento= subtotal*0.8;
          porcentaje="80%";  
        } else if ("SI".equalsIgnoreCase(empleado)){
          tipoDescuento="ser Empleado";
          descuento= subtotal*0.4;
          porcentaje="40%";
        }
        total=(subtotal+isv)-descuento;
        System.out.println("");
        System.out.print("***** FACTURA *****\n"+ 
                         "Producto: "+producto+
                         "\nCantidad: "+cantidad+
                         "\nPrecio: L."+precio+
                         "\nSubtotal: L."+subtotal+
                         "\nISV - 15%: L."+isv+
                         "\nDescuento "+porcentaje+" por "+tipoDescuento+" L. "+descuento+
                         "\nTotal: L."+total);
        System.out.println("");
    }
}
