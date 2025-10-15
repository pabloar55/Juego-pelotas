/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pablo.juegopelotas;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 *
 * @author Diurno
 */
public class GestionFrame extends JFrame{
     public ArrayList<PelotaRebota> pelotas;
    public GestionFrame(PelotasFrame frame){
        pelotas = new ArrayList<>();
        PelotaRebota p1 = new PelotaRebota(frame);
        p1.start();
        pelotas.add(p1);
        JButton btnWait = new JButton("Parar");
        JButton btnReanudar = new JButton("Reanudar");
        JButton btnFin = new JButton("Finalizar");
        add(btnWait, BorderLayout.WEST);
        add(btnReanudar, BorderLayout.CENTER);
        add(btnFin, BorderLayout.EAST);
        setTitle("Gestor Pelotas");
        setSize(300, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);
        btnFin.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                terminarPelotas();
            }
        });
                btnReanudar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                reanudarPelotas();
            }
        });
        btnWait.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pararPelotas();
            }
        });
    }
        public void terminarPelotas() {
        for (PelotaRebota aux : pelotas) {
            aux.terminar = true;
        }
    }
    public void pararPelotas() {
        for (PelotaRebota aux : pelotas) {
            aux.parar = true;
        }
    }
        public void reanudarPelotas() {
        for (PelotaRebota aux : pelotas) {
            synchronized (aux) {
                aux.parar = false;
                aux.notify();
            }
        }
    }
}
