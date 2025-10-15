/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pablo.juegopelotas;

import java.util.ArrayList;
import javax.swing.*;

public class PelotasFrame extends JFrame {

 

    //Construye el JFrame
    public PelotasFrame() {
        
        setTitle("Pelotas Rebotando");
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        new GestionFrame(this);
    }

    public static void main(String[] args) {
        //Arranca el JFrame
        SwingUtilities.invokeLater(PelotasFrame::new);
        
    }

}
