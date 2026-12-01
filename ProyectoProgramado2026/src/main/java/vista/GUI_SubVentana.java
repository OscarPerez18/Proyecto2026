/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;



/**
 *
 * @author Hp
 */
public class GUI_SubVentana extends javax.swing.JFrame {

    /**
     * Creates new form GUI_SubVentana
     */
    public GUI_SubVentana() {
        initComponents();
    }
   
   public void mostrarResultados(int puntos, int fallos, int respondidas)  {
     double porcentaje = respondidas > 0
            ? (puntos * 100.0 / respondidas) : 0;

    txt_resultados.setText(
        "RESULTADOS DEL JUEGO\n\n"
        + "Aciertos: " + puntos + "\n"
        + "Fallos: " + fallos + "\n"
        + "Preguntas respondidas: " + respondidas + "\n"
        + "Preguntas sin responder: " + (15 - respondidas)
    );
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_resultados = new javax.swing.JTextArea();
        btn_volver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_resultados.setEditable(false);
        txt_resultados.setBackground(new java.awt.Color(204, 255, 255));
        txt_resultados.setColumns(20);
        txt_resultados.setRows(5);
        jScrollPane1.setViewportView(txt_resultados);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 240));

        btn_volver.setBackground(new java.awt.Color(255, 0, 51));
        btn_volver.setForeground(new java.awt.Color(255, 255, 255));
        btn_volver.setText("X");
        btn_volver.addActionListener(this::btn_volverActionPerformed);
        jPanel1.add(btn_volver, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 240, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_volverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btn_volverActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_volver;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_resultados;
    // End of variables declaration//GEN-END:variables
}
