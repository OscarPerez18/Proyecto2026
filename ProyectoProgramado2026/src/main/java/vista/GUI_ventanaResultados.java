/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

/**
 *
 * @author Hp
 */
public class GUI_ventanaResultados extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GUI_ventanaResultados.class.getName());

    /**
     * Creates new form GUI_ventanaRssultados
     */
    private int puntos;
    private int fallos;
    private int respondidas;
    private int total;

    public GUI_ventanaResultados() {
        initComponents();

        pnl_principal.setVisible(true);
    }

    public GUI_ventanaResultados(int puntos, int fallos, int respondidas) {
        initComponents();
        pnl_principal.setVisible(true);

        this.puntos = puntos;
        this.fallos = fallos;
        this.respondidas = respondidas;
    }

    private void abrirSubventanaR() {
        GUI_SubVentana ventana = new GUI_SubVentana();

        ventana.mostrarResultados(puntos, fallos, respondidas);

        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl_principal = new javax.swing.JPanel();
        btn_volverMenu = new javax.swing.JButton();
        btn_mostrarR = new javax.swing.JButton();
        lbl_panel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_principal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn_volverMenu.setText("Menu Principal");
        btn_volverMenu.addActionListener(this::btn_volverMenuActionPerformed);
        pnl_principal.add(btn_volverMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 210, -1, -1));

        btn_mostrarR.setText("MOSTRAR RESULTADOS");
        btn_mostrarR.addActionListener(this::btn_mostrarRActionPerformed);
        pnl_principal.add(btn_mostrarR, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 180, -1, -1));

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

    private void btn_mostrarRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_mostrarRActionPerformed
        abrirSubventanaR();    }//GEN-LAST:event_btn_mostrarRActionPerformed

    private void btn_volverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_volverMenuActionPerformed
        GUI_Menuprincipal menu = new GUI_Menuprincipal();
        menu.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_btn_volverMenuActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_mostrarR;
    private javax.swing.JButton btn_volverMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lbl_panel;
    private javax.swing.JPanel pnl_principal;
    // End of variables declaration//GEN-END:variables
}
