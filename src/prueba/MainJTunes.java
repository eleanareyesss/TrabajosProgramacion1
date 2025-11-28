/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba;
import java.util.Scanner;
import javax.swing.*;

public class MainJTunes {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        JTunes jTunes = new JTunes(30);

        jTunes.addSong(1, "Canción 1", 9.99);
        jTunes.addSong(2, "Canción 2", 14.99);
        jTunes.addSong(3, "Canción 3", 19.99);

        System.out.println("Codigo: ");
        int codigoBuscado = leer.nextInt();
        Song cancionBuscada = jTunes.searchSong(codigoBuscado);

        if (cancionBuscada != null) {
            System.out.println("Canción encontrada:");
            cancionBuscada.print();
        } else {
            System.out.println("Canción no encontrada.");
        }
        System.out.println("=================");
        System.out.println("Codigo: ");
        int codigoRate=leer.nextInt();
        System.out.println("Ranting: ");
        int rate=leer.nextInt();
        Song cancion=jTunes.searchSong(codigoRate);
        if (cancionBuscada != null) {
            System.out.println("Canción encontrada:");
            jTunes.rateSong(rate, codigoRate);
        } else {
            System.out.println("Canción no encontrada.");
        }
        System.out.println("CANCIONES");
        jTunes.printSongs();
    }
}

