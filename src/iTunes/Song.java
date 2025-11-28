/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package iTunes;

/**
 *
 */
public class Song {
    private String nombre;
    private int codigo;
    private double rating, precio;
    private int sumaEstrellas, cantidadReviews;
    
    public Song (int codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        sumaEstrellas = 0;
        cantidadReviews = 0;   
        rating = 0.0; // Inicializa el rating en 0
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getCodigo() {
        return codigo;
    }

    public void addStars(int stars) {
        if (stars >= 0 && stars <= 5) {
            cantidadReviews++;
            sumaEstrellas += stars;
            rating = (double) sumaEstrellas / cantidadReviews; // Actualiza el rating
        }
    }

    public double getRating() {
        return rating;
    }

    public void imprimir() {
        System.out.println(codigo + " - " + nombre + " - " + precio + " - " + rating);
    }
    
    @Override
    public String toString() {
        return codigo + " - " + nombre + " - " + precio + " - " + rating;
    }
}

