/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package iTunes;

import javax.swing.JOptionPane;

/**
 *
 * @author jenniferbueso
 */
public class Main {
    
    public static void main(String[] args) {
        PantallaPrincipal pantallaPrincipal = new PantallaPrincipal(null, null);
        pantallaPrincipal.setVisible(true);
        
        JOptionPane.showInternalMessageDialog(null, "¡Bienvenido a JTunes!");
    }
}
