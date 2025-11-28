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
public class SumaNumeroEntero {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);

        System.out.print("Ingresa un número entero no negativo: ");
        String numeroEnTexto=leer.next();

        if (esNumeroValido(numeroEnTexto)) {
            int sumar=0;
            String digitos="";

            for (int contar=0; contar<numeroEnTexto.length(); contar++) {
                int digito=Integer.parseInt(numeroEnTexto.substring(contar, contar+1));
                sumar+=digito;
                digitos+=digito;

                if (contar<numeroEnTexto.length()-1) {
                    digitos+=" + ";
                }
            }

            System.out.println("Sumandos: " +digitos+" = "+sumar);
        } else {
            System.out.println("Entrada no válida. Por favor, ingresa un número entero no negativo.");
        }


    }

    public static boolean esNumeroValido(String str) {
        if (str == null || str.isEmpty()) {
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
 
