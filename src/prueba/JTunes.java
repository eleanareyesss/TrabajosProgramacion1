/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba;

public class JTunes {
    private Song[] canciones;

    public JTunes(int longitud) {
        canciones = new Song[longitud];
    }

    public boolean addSong(int codigo, String nombre, double precio) {
        if (searchSong(codigo) != null) {
            System.out.println("Error: El código ya existe.");
            return false;
        }

        for (int i = 0; i < canciones.length; i++) {
            if (canciones[i] == null) {
                canciones[i] = new Song(codigo, nombre, precio);
                return true;
            }
        }

        System.out.println("Error: No hay espacio disponible para agregar la canción.");
        return false;
    }

    public Song searchSong(int codigo) {
        for (Song cancion : canciones) {
            if (cancion != null && cancion.getCodigo() == codigo) {
                return cancion;
            }
        }
        return null;
    }

    public void rateSong(int stars, int codigo) {
        Song cancion = searchSong(codigo);

        if (cancion != null) {
            cancion.addStars(stars);
            cancion.print();
        } else {
            System.out.println("Error: La canción con código " + codigo + " no existe.");
        }
    }

    public void printSongs() {
        for (Song cancion : canciones) {
            if (cancion != null) {
                cancion.print();
            }
        }
    }
}

