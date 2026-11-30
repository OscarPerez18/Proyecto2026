/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import controlador.ControladorResultados;

/**
 *
 * @author Hp
 */
public class GUI_ventanaResultados extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GUI_ventanaResultados.class.getName());

    /**
     * Creates new form GUI_ventanaRssultados
     */
    public GUI_ventanaResultados() {
        initComponents();

        pnl_Datos.setVisible(false);
        pnl_principal.setVisible(true);
    }

    private ControladorResultados controladorR;

    public void setControladorResultados(ControladorResultados controladorResultados) {
        this.controladorR = controladorR;
    }

    private void mostrarResultados() {
        txt_resultados.setText(controladorR.resultadosPartida());
        pnl_principal.setVisible(false);
        pnl_Datos.setVisible(true);
    }

    private void volverPanelPrincipal() {
        pnl_Datos.setVisible(false);
        pnl_principal.setVisible(true);
    }
    
    
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl_principal = new javax.swing.JPanel();
        pnl_Datos = new javax.swing.JPanel();
        txt_resultados = new javax.swing.JTextArea();
        bnt_volver = new javax.swing.JButton();
        btn_mostrarR = new javax.swing.JButton();
        lbl_panel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_principal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_resultados.setEditable(false);
        txt_resultados.setColumns(20);
        txt_resultados.setRows(5);

        bnt_volver.setText("VOLVER");
        bnt_volver.addActionListener(this::bnt_volverActionPerformed);

        javax.swing.GroupLayout pnl_DatosLayout = new javax.swing.GroupLayout(pnl_Datos);
        pnl_Datos.setLayout(pnl_DatosLayout);
        pnl_DatosLayout.setHorizontalGroup(
            pnl_DatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_DatosLayout.createSequentialGroup()
                .addGap(213, 213, 213)
                .addComponent(bnt_volver)
                .addContainerGap(245, Short.MAX_VALUE))
            .addGroup(pnl_DatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_DatosLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(txt_resultados, javax.swing.GroupLayout.DEFAULT_SIZE, 518, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        pnl_DatosLayout.setVerticalGroup(
            pnl_DatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_DatosLayout.createSequentialGroup()
                .addContainerGap(231, Short.MAX_VALUE)
                .addComponent(bnt_volver)
                .addContainerGap())
            .addGroup(pnl_DatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnl_DatosLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(txt_resultados, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(34, Short.MAX_VALUE)))
        );

        pnl_principal.add(pnl_Datos, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 70, 530, 260));

        btn_mostrarR.setText("MOSTRAR RESULTADOS");
        btn_mostrarR.addActionListener(this::btn_mostrarRActionPerformed);
        pnl_principal.add(btn_mostrarR, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 210, -1, -1));

        lbl_panel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Sin título-8.png"))); // NOI18N
        lbl_panel.setText("jLabel2");
        pnl_principal.add(lbl_panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 80, 490, 280));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/ventana resultados .jpg"))); // NOI18N
        pnl_principal.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 660, 455));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_principal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_principal, javax.swing.GroupLayout.PREFERRED_SIZE, 463, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bnt_volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bnt_volverActionPerformed
        volverPanelPrincipal();    }//GEN-LAST:event_bnt_volverActionPerformed

    private void btn_mostrarRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_mostrarRActionPerformed
        mostrarResultados();    }//GEN-LAST:event_btn_mostrarRActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bnt_volver;
    private javax.swing.JButton btn_mostrarR;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lbl_panel;
    private javax.swing.JPanel pnl_Datos;
    private javax.swing.JPanel pnl_principal;
    private javax.swing.JTextArea txt_resultados;
    // End of variables declaration//GEN-END:variables
}
