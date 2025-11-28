/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExamenLabProgra;

/**
 *
 * @author jenniferbueso
 */
public class EmailAccount {
    private String direccionEmail, password, usuarioNombre;
    private Email[] inbox;
    
    public EmailAccount (String direccionEmail, String password, String usuarioNombre) {
        this.direccionEmail = direccionEmail;
        this.password = password;
        this.usuarioNombre = usuarioNombre;
        this.inbox = new Email[100];
    }

    public String getDireccionEmail() {
        return direccionEmail;
    }

    public String getPassword() {
        return password;
    }

    public String getUsuarioNombre() {
        return usuarioNombre;
    }

    public Email[] getInbox() {
        return inbox;
    }
    
    public boolean recibirEmail(Email em) {
        for (int indice = 0; indice < inbox.length; indice++) {
            if (inbox[indice] == null) {
                inbox[indice] = em;
                return true;
            }
        }
        return false;
    }
    
    public String printInbox() {
        StringBuilder inboxContent = new StringBuilder();

        for (int indice = 0; indice < inbox.length; indice++) {
            if (inbox[indice] != null) {
                inboxContent.append(indice + 1)
                    .append(" - ").append(inbox[indice].getEmailQEnvia())
                    .append(" - ").append(inbox[indice].getAsuntoEmail());

                if (inbox[indice].isLeidoEmail()) {
                    inboxContent.append(" - LEÍDO\n");
                } else {
                    inboxContent.append(" - SIN LEER\n");
                }
            }
        }

        int correosSinLeer = 0;
        int totalCorreos = 0;
        for (Email email : inbox) {
            if (email != null) {
                totalCorreos++;
                if (!email.isLeidoEmail()) {
                    correosSinLeer++;
                }
            }
        }

        inboxContent.append("Correos sin leer: ").append(correosSinLeer).append("\n");
        inboxContent.append("Total de correos recibidos: ").append(totalCorreos).append("\n");

        // Devolver la cadena construida
        return inboxContent.toString();
    }
    
    public String leerEmail(int pos) {
        StringBuilder correoContent = new StringBuilder();

        if (pos >= 1 && pos <= inbox.length) {
            int index = pos - 1;
            if (inbox[index] != null) {
                correoContent.append("De: ").append(inbox[index].getEmailQEnvia()).append("\n");
                correoContent.append("Asunto: ").append(inbox[index].getAsuntoEmail()).append("\n");
                correoContent.append("\n");
                correoContent.append(inbox[index].getContenidoEmail()).append("\n");

                inbox[index].leido();
            } else {
                correoContent.append("Correo No Existe.");
            }
        } else {
            correoContent.append("Posición inválida.");
        }

        // Devolver la cadena construida
        return correoContent.toString();
    }
    
    public void borrarLeidos() {
        for (int i = 0; i < inbox.length; i++) {
            if (inbox[i] != null && inbox[i].isLeidoEmail()) {
                inbox[i] = null;
            }
        }
        System.out.println("Correos leídos borrados.");
    }
    
    
}
