/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

import controlador.Controlador;
import javax.swing.SwingUtilities;

/**
 *
 * @author blood
 */
public class Principal {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Controlador controlador = new Controlador();
            controlador.iniciarMenuPrincipal();});
    }
}//FIN CLASE 

    

