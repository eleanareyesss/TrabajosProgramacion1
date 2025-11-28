/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExamenLabProgra;

/**
 *
 * @author jenniferbueso
 */
public class Email {
    private String emailQEnvia, asuntoEmail, contenidoEmail;
    private boolean leidoEmail;
    
    public Email (String emailEnvia, String asunto, String contenido) {
        this.emailQEnvia = emailEnvia;
        asuntoEmail = asunto;
        contenidoEmail = contenido;
        leidoEmail = false;
    }

    public String getEmailQEnvia() {
        return emailQEnvia;
    }

    public String getAsuntoEmail() {
        return asuntoEmail;
    }

    public String getContenidoEmail() {
        return contenidoEmail;
    }

    public boolean isLeidoEmail() {
        return leidoEmail;
    }
    
    public void leido() {
        leidoEmail = true;
    }
    
    public void print() {
        System.out.println("DE: " + getEmailQEnvia());
        System.out.println("ASUNTO: " + getContenidoEmail());
    }
    
    
}
