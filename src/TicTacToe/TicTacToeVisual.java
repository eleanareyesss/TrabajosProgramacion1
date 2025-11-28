/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package TicTacToe;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.PLAIN_MESSAGE;

/**
 *
 * @author jenniferbueso
 */
public class TicTacToeVisual extends javax.swing.JFrame {
    private String iniciarJuego = "X", jugador1M, jugador2M;
    private int contadorX = 0, contadorO = 0;
    
    JugadoresTicTacToe jugadores = new JugadoresTicTacToe("","");
    
    public TicTacToeVisual() {
        initComponents();
        setTitle("Tic Tac Toe");
        
        JOptionPane.showMessageDialog(null, "¡Bienvenido a Tic Tac Toe!", "Bienvenido", JOptionPane.INFORMATION_MESSAGE);
        nombrarJugadores();
    }

    private void nombrarJugadores() {
        String jugador1 = JOptionPane.showInputDialog(null, "Nombre de Jugador X:", "Jugador X", JOptionPane.QUESTION_MESSAGE);
        String jugador2 = JOptionPane.showInputDialog(null, "Nombre de Jugador O:", "Jugador O", JOptionPane.QUESTION_MESSAGE);
        
        JugadoresTicTacToe jugadores = new JugadoresTicTacToe(jugador1, jugador2);
        jugador1M = jugador1;
        jugador2M = jugador2;
        Jugador1.setText(jugadores.getJugador1());
        Jugador2.setText(jugadores.getJugador2());
    }
    
    private void juegoPuntos() {
        ContadorX.setText(String.valueOf(contadorX));
        ContadorO.setText(String.valueOf(contadorO));
    }
    
    private void elegirJugador() {
        if (iniciarJuego.equalsIgnoreCase("X")) {
            iniciarJuego = "O";
        } else {
            iniciarJuego = "X";
        }
    }
    
    private void Ganador() {
        String casilla1 = jButton1.getText();
        String casilla2 = jButton2.getText();
        String casilla3 = jButton3.getText();
        String casilla4 = jButton4.getText();
        String casilla5 = jButton5.getText();
        String casilla6 = jButton6.getText();
        String casilla7 = jButton7.getText();
        String casilla8 = jButton8.getText();
        String casilla9 = jButton9.getText();
        
        //Ganador X
        if (casilla1==("X") && casilla2==("X") && casilla3==("X")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador1M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        } else if (casilla4==("X") && casilla5==("X") && casilla6==("X")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador1M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        } else if (casilla7==("X") && casilla8==("X") && casilla9==("X")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador1M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        } else if (casilla1==("X") && casilla5==("X") && casilla9==("X")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador1M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        } else if (casilla3==("X") && casilla5==("X") && casilla7==("X")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador1M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        }
        
        //Ganador O
        if (casilla1==("O") && casilla2==("0") && casilla3==("0")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador2M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        } else if (casilla4==("0") && casilla5==("0") && casilla6==("0")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador2M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        } else if (casilla7==("0") && casilla8==("0") && casilla9==("0")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador2M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        } else if (casilla1==("0") && casilla5==("0") && casilla9==("0")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador2M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        } else if (casilla3==("0") && casilla5==("0") && casilla7==("0")) {
            JOptionPane.showMessageDialog(this, "¡" + jugador2M + " gana!", "Ganador", JOptionPane.INFORMATION_MESSAGE);
            contadorX++;
            juegoPuntos();
        }
    }
    
    private void turnoMostrar() {
        MostrarTurno.setText("Turno actual: " + iniciarJuego);
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        FondoRosado = new javax.swing.JPanel();
        Titulo = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        Salir = new javax.swing.JButton();
        Reiniciar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        JugadorX = new javax.swing.JLabel();
        MostrarTurno = new javax.swing.JLabel();
        JugadorO = new javax.swing.JLabel();
        Jugador2 = new javax.swing.JLabel();
        Jugador1 = new javax.swing.JLabel();
        ContadorO = new javax.swing.JLabel();
        ContadorX = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        FondoRosado.setBackground(new java.awt.Color(255, 204, 255));
        FondoRosado.setForeground(new java.awt.Color(255, 204, 255));

        Titulo.setBackground(new java.awt.Color(0, 0, 0));
        Titulo.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        Titulo.setText("TIC TAC TOE");

        javax.swing.GroupLayout FondoRosadoLayout = new javax.swing.GroupLayout(FondoRosado);
        FondoRosado.setLayout(FondoRosadoLayout);
        FondoRosadoLayout.setHorizontalGroup(
            FondoRosadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoRosadoLayout.createSequentialGroup()
                .addGap(337, 337, 337)
                .addComponent(Titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(343, Short.MAX_VALUE))
        );
        FondoRosadoLayout.setVerticalGroup(
            FondoRosadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoRosadoLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(Titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        getContentPane().add(FondoRosado, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 940, -1));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(204, 204, 204));
        jButton1.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, 140, 110));

        jButton2.setBackground(new java.awt.Color(204, 204, 204));
        jButton2.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 60, 140, 110));

        jButton3.setBackground(new java.awt.Color(204, 204, 204));
        jButton3.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 60, 140, 110));

        jButton4.setBackground(new java.awt.Color(204, 204, 204));
        jButton4.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 140, 110));

        jButton5.setBackground(new java.awt.Color(204, 204, 204));
        jButton5.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 190, 140, 110));

        jButton6.setBackground(new java.awt.Color(204, 204, 204));
        jButton6.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 190, 140, 110));

        jButton7.setBackground(new java.awt.Color(204, 204, 204));
        jButton7.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 320, 140, 110));

        jButton8.setBackground(new java.awt.Color(204, 204, 204));
        jButton8.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 320, 140, 110));

        jButton9.setBackground(new java.awt.Color(204, 204, 204));
        jButton9.setFont(new java.awt.Font("Impact", 0, 55)); // NOI18N
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 320, 140, 110));

        Salir.setBackground(new java.awt.Color(255, 51, 51));
        Salir.setFont(new java.awt.Font("Impact", 0, 24)); // NOI18N
        Salir.setText("Salir");
        Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirActionPerformed(evt);
            }
        });
        jPanel1.add(Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 390, 180, 40));

        Reiniciar.setBackground(new java.awt.Color(255, 204, 255));
        Reiniciar.setFont(new java.awt.Font("Impact", 0, 24)); // NOI18N
        Reiniciar.setText("Reiniciar");
        Reiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ReiniciarActionPerformed(evt);
            }
        });
        jPanel1.add(Reiniciar, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 390, 180, 40));

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.setForeground(new java.awt.Color(204, 204, 204));

        JugadorX.setBackground(new java.awt.Color(0, 0, 0));
        JugadorX.setFont(new java.awt.Font("Impact", 0, 13)); // NOI18N
        JugadorX.setText("Jugador X");

        MostrarTurno.setFont(new java.awt.Font("Impact", 0, 24)); // NOI18N
        MostrarTurno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        MostrarTurno.setText("Turno Actual");

        JugadorO.setBackground(new java.awt.Color(0, 0, 0));
        JugadorO.setFont(new java.awt.Font("Impact", 0, 13)); // NOI18N
        JugadorO.setText("Jugador O");

        Jugador2.setFont(new java.awt.Font("Impact", 0, 24)); // NOI18N
        Jugador2.setText("Jugador 2:");

        Jugador1.setFont(new java.awt.Font("Impact", 0, 24)); // NOI18N
        Jugador1.setText("Jugador 1:");

        ContadorO.setFont(new java.awt.Font("Impact", 0, 24)); // NOI18N
        ContadorO.setText("Sin Puntos");

        ContadorX.setFont(new java.awt.Font("Impact", 0, 24)); // NOI18N
        ContadorX.setText("Sin Puntos");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(MostrarTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(80, 80, 80))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(JugadorO, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JugadorX, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Jugador2, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE)
                    .addComponent(Jugador1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(ContadorO, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE)
                        .addGap(63, 63, 63))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(ContadorX, javax.swing.GroupLayout.DEFAULT_SIZE, 191, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(MostrarTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JugadorX, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Jugador1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ContadorX, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                .addComponent(JugadorO, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Jugador2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ContadorO, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 60, 380, 310));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 131, 940, 484));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        jButton1.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton1.setForeground(Color.red);
        } else {
            jButton1.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        jButton2.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton2.setForeground(Color.red);
        } else {
            jButton2.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        jButton3.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton3.setForeground(Color.red);
        } else {
            jButton3.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        jButton4.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton4.setForeground(Color.red);
        } else {
            jButton4.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        jButton5.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton5.setForeground(Color.red);
        } else {
            jButton5.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        jButton6.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton6.setForeground(Color.red);
        } else {
            jButton6.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
        JFrame salirJFrame = new JFrame("Salir");
        
        if(JOptionPane.showConfirmDialog(salirJFrame, "¿Seguro que desea salir?", "Salir", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_NO_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_SalirActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        jButton7.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton7.setForeground(Color.red);
        } else {
            jButton7.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        jButton8.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton8.setForeground(Color.red);
        } else {
            jButton8.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        jButton9.setText(iniciarJuego);
        
        if (iniciarJuego.equalsIgnoreCase("X")) {
            jButton9.setForeground(Color.red);
        } else {
            jButton9.setForeground(Color.blue);
        }
        elegirJugador();
        Ganador();
        turnoMostrar();
    }//GEN-LAST:event_jButton9ActionPerformed

    private void ReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ReiniciarActionPerformed
        jButton1.setText("");
        jButton2.setText("");
        jButton3.setText("");
        jButton4.setText("");
        jButton5.setText("");
        jButton6.setText("");
        jButton7.setText("");
        jButton8.setText("");
        jButton9.setText("");
    }//GEN-LAST:event_ReiniciarActionPerformed

    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TicTacToeVisual.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TicTacToeVisual.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TicTacToeVisual.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TicTacToeVisual.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TicTacToeVisual().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ContadorO;
    private javax.swing.JLabel ContadorX;
    private javax.swing.JPanel FondoRosado;
    private javax.swing.JLabel Jugador1;
    private javax.swing.JLabel Jugador2;
    private javax.swing.JLabel JugadorO;
    private javax.swing.JLabel JugadorX;
    private javax.swing.JLabel MostrarTurno;
    private javax.swing.JButton Reiniciar;
    private javax.swing.JButton Salir;
    private javax.swing.JLabel Titulo;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
