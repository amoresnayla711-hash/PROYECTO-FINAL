/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionacademica;
import Vista.Ventana;
import Controlador.ControladorVentana;
import javax.swing.UIManager;

/**
 *
 * @author USER
 */
public class GestionAcademica {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Ventana ventana = new Ventana();
                ventana.setVisible(true);
                ventana.setLocationRelativeTo(null); 
                new ControladorVentana(ventana);
            }
        });
    }
}