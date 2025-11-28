/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package iTunes;
import java.util.Arrays;
import javax.swing.JOptionPane;

public class JTunes {
    private String nombreCancion;
    private Song canciones[];
    private int contar = 0;

    public JTunes(int cantidad) {
        canciones = new Song[cantidad];
    }

    public Song searchSong(int codigo) {
        for (Song cancion : canciones) {
            if (cancion != null && cancion.getCodigo() == codigo) {
                return cancion;
            }

        }
        return null;
    }
    
    public boolean addSong(int codigo, String nombre, double precio) {
        if (searchSong(codigo) == null && contar < canciones.length) {
            canciones[contar] = new Song(codigo, nombre, precio);
            contar++;
            return true;
        }
        return false;
    }

    public String printSongs() {
        StringBuilder result = new StringBuilder();

        for (Song cancion : canciones) {
            if (cancion != null) {
                result.append(cancion.toString()).append("\n");
            }
        }
        
        return result.toString();
    }

    public double rateSong(int stars, int codigo) {
        for (Song cancion : canciones) {
            if (cancion != null && cancion.getCodigo() == codigo) {
                cancion.addStars(stars);
                return cancion.getRating(); // Llama a getRating para obtener el rating actualizado
            }
        }
        return 0;
    }

}