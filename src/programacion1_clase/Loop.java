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
public class Loop {
    /*
    Tema: Estructuras Repetir
    1- while()
    2- do {} while()
    3- for (Idvariable de inicio; condicion; incremento(++)/decremento(--))
    4- foreach 
       for (Object Idvariable: Idvariable del mismo Object)
    */
    public static void main(String[] args){
        Scanner leer=new Scanner(System.in);
        System.out.print("Ingrese tabla que desea ver: ");
        int tabla=leer.nextInt();
        System.out.print("Ingrese limite de la tabla: ");
        int limite=leer.nextInt();
        
        int valor=0;
        
        while (valor<limite){
            valor=valor+1;
            System.out.println(tabla+ "x"+valor+ "="+(tabla*valor));
        }
        
        System.out.print("\nPalabra: ");
        String palabra=leer.next().toLowerCase();
        
        int contar=0;
        char letras=' ';
             int vocal_a=0;
             int vocal_e=0;
             int vocal_i=0;
             int vocal_o=0;
             int vocal_u=0;

        
        do {
            letras=palabra.charAt(contar);
            switch (letras){
                case 'a':
                    vocal_a=vocal_a+1;
                    break;
                case 'e':
                    vocal_e=vocal_e+1;
                    break;
                case 'i':
                    vocal_i=vocal_i+1;
                    break;
                case 'o':
                    vocal_o=vocal_o+1;
                    break;
                case 'u':
                    vocal_u=vocal_u+1;
                    break;
            }
            contar=contar+1;

        }while(contar<palabra.length());
        
            System.out.println("A= "+vocal_a);
            System.out.println("E= "+vocal_e);
            System.out.println("I= "+vocal_i);
            System.out.println("O= "+vocal_o);
            System.out.println("U= "+vocal_u);
/*            
        System.out.println("");   
        for(contar=0; contar<=5;contar++){
            System.out.println(contar);
        }  
        
        System.out.println("");   
        for(contar=5; contar>=0;contar--){
            System.out.println(contar);
        }*/
    }
}
