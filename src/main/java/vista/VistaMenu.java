/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.event.ActionListener;

/**
 *
 * @author Lab2-450176
 */
public class VistaMenu extends javax.swing.JFrame {
    

    /**
     * Creates new form vistaMenu
     */
    public VistaMenu() {
        initComponents();
    }

    public void addMenuListener(ActionListener listener){
        btnCapitulos.setActionCommand("CAPITULOS");
        btnCreditos.setActionCommand("CREDITOS");
        btnResumen.setActionCommand("RESUMEN");
        btnSalir.setActionCommand("SALIR");
        btnEjercicios.setActionCommand("EJERCICIOS");
        
        btnCapitulos.addActionListener(listener);
        btnCreditos.addActionListener(listener);
        btnResumen.addActionListener(listener);
        btnSalir.addActionListener(listener);
        btnEjercicios.addActionListener(listener);
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblTitulo1 = new javax.swing.JLabel();
        lblTextoProposito = new javax.swing.JLabel();
        btnCapitulos = new javax.swing.JButton();
        btnResumen = new javax.swing.JButton();
        btnEjercicios = new javax.swing.JButton();
        btnCreditos = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        lblProposito = new javax.swing.JLabel();
        lblFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo2.png"))); // NOI18N
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, -1, -1));

        lblTitulo1.setBackground(new java.awt.Color(102, 153, 0));
        lblTitulo1.setFont(new java.awt.Font("Leelawadee UI", 1, 20)); // NOI18N
        lblTitulo1.setForeground(new java.awt.Color(102, 51, 0));
        lblTitulo1.setText("Propósito:");
        jPanel1.add(lblTitulo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 190, -1, -1));

        lblTextoProposito.setFont(new java.awt.Font("Leelawadee UI", 1, 18)); // NOI18N
        lblTextoProposito.setForeground(new java.awt.Color(204, 102, 0));
        lblTextoProposito.setText("<html>Este libro interactivo te ayuda a aprender los fundamentos de la programación en Java: algoritmos, clases y objetos, arreglos, ArrayList y herencia, con teoría, ejemplos y ejercicios con retroalimentación.</html>");
        lblTextoProposito.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel1.add(lblTextoProposito, new org.netbeans.lib.awtextra.AbsoluteConstraints(315, 225, 260, 240));

        btnCapitulos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/02_capitulos.png"))); // NOI18N
        btnCapitulos.setBorderPainted(false);
        btnCapitulos.setContentAreaFilled(false);
        btnCapitulos.setFocusPainted(false);
        btnCapitulos.addActionListener(this::btnCapitulosActionPerformed);
        jPanel1.add(btnCapitulos, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 240, 180, 60));

        btnResumen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/01_resumen.png"))); // NOI18N
        btnResumen.setBorderPainted(false);
        btnResumen.setContentAreaFilled(false);
        btnResumen.setFocusPainted(false);
        btnResumen.addActionListener(this::btnResumenActionPerformed);
        jPanel1.add(btnResumen, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 320, 180, 60));

        btnEjercicios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Boton_ejercicios.png"))); // NOI18N
        btnEjercicios.setBorderPainted(false);
        btnEjercicios.setContentAreaFilled(false);
        btnEjercicios.setFocusPainted(false);
        btnEjercicios.addActionListener(this::btnEjerciciosActionPerformed);
        jPanel1.add(btnEjercicios, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 240, -1, 60));

        btnCreditos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/03_creditos.png"))); // NOI18N
        btnCreditos.setBorderPainted(false);
        btnCreditos.setContentAreaFilled(false);
        btnCreditos.setFocusPainted(false);
        btnCreditos.addActionListener(this::btnCreditosActionPerformed);
        jPanel1.add(btnCreditos, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 320, 210, 60));

        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/04_salir.png"))); // NOI18N
        btnSalir.setBorderPainted(false);
        btnSalir.setContentAreaFilled(false);
        btnSalir.setFocusPainted(false);
        btnSalir.addActionListener(this::btnSalirActionPerformed);
        jPanel1.add(btnSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 490, 200, 60));

        lblProposito.setIcon(new javax.swing.ImageIcon(getClass().getResource("/proposito.png"))); // NOI18N
        jPanel1.add(lblProposito, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, -1, -1));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Fondo 1.png"))); // NOI18N
        jPanel1.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCapitulosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCapitulosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCapitulosActionPerformed

    private void btnResumenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResumenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnResumenActionPerformed

    private void btnCreditosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreditosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCreditosActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnEjerciciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEjerciciosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnEjerciciosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapitulos;
    private javax.swing.JButton btnCreditos;
    private javax.swing.JButton btnEjercicios;
    private javax.swing.JButton btnResumen;
    private javax.swing.JButton btnSalir;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblTextoProposito;
    private javax.swing.JLabel lblProposito;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTitulo1;
    // End of variables declaration//GEN-END:variables
}
