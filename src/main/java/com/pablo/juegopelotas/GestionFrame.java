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
        for (int i = 0 ; i<10; i++){
            PelotaRebota pAux = new PelotaRebota(frame);
            pAux.start();
            pelotas.add(pAux);
        }
        PelotaPrincipal p = new PelotaPrincipal(frame, this);
        p.start();
                PelotaPrincipal2 p2 = new PelotaPrincipal2(frame, this);
        p2.start();
        JButton btnWait = new JButton("Parar");
        JButton btnReanudar = new JButton("Reanudar");
        JButton btnFin = new JButton("Finalizar");
        JButton aniadirPelota = new JButton("Añadir pelota");
        add(btnWait, BorderLayout.WEST);
        add(btnReanudar, BorderLayout.CENTER);
        add(btnFin, BorderLayout.EAST);
        add(aniadirPelota, BorderLayout.SOUTH);
        setTitle("Gestor Pelotas");
        setSize(300, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setFocusableWindowState(false);
        setVisible(true);
        btnFin.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                terminarPelotas();
            }
        });
                aniadirPelota.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
            PelotaRebota pAux = new PelotaRebota(frame);
            pAux.start();
            pelotas.add(pAux);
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
        public void terminarPelota(PelotaRebota p) {
            p.terminar = true;    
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
