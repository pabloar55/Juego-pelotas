/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pablo.juegopelotas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Iterator;
import java.util.Random;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 *
 * @author Diurno
 */
public class PelotaPrincipal extends Thread{
    private JLabel etiqueta;
    private int x, y;
    private int DIAMETRO = 30;
    private final Random rand = new Random();
    private boolean pulsaW = false;
    private boolean pulsaD = false;
    private boolean pulsaA = false;
    private boolean pulsaS = false;

    //Tamaño del Frame
    private final int ANCHO_FRAME;
    private final int ALTO_FRAME;
    private GestionFrame gestion;
    private PelotasFrame frame;
    //El constructor  de la pelota recibe un JFrame para poder representarse en él
    public PelotaPrincipal(PelotasFrame frame, GestionFrame gestion) {
        this.gestion= gestion;
        this.frame= frame;
        ANCHO_FRAME = frame.getWidth();
        ALTO_FRAME = frame.getHeight();
        // Posición inicial aleatoria
        x = rand.nextInt(ANCHO_FRAME - DIAMETRO);
        y = rand.nextInt(ALTO_FRAME - DIAMETRO);

        // Crear la etiqueta (la "pelota")
        etiqueta = new JLabel("●", SwingConstants.CENTER);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, DIAMETRO));
        etiqueta.setForeground(new Color(rand.nextFloat(), rand.nextFloat(), rand.nextFloat()));
        etiqueta.setBounds(x, y, DIAMETRO, DIAMETRO);
        
        // Agregarla al frame (en el hilo de Swing)
        SwingUtilities.invokeLater(() -> frame.add(etiqueta));
            frame.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode()==87){
                    pulsaW= true;  
                }
                if (e.getKeyCode()==68){
                    pulsaD= true;  
                }
                if (e.getKeyCode()==65){
                    pulsaA= true;  
                }
                if (e.getKeyCode()==83){
                    pulsaS= true;  
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode()==87){ 
                    pulsaW= false;  
                }
                if (e.getKeyCode()==68){
                    pulsaD= false;  
                }
                if (e.getKeyCode()==65){
                    pulsaA= false;  
                }
                if (e.getKeyCode()==83){
                    pulsaS= false;  
                }
            }
        });  
    }

    @Override
    public void run() {
        while (true) {
            Iterator<PelotaRebota> it = gestion.pelotas.iterator(); 
            while (it.hasNext()){
                PelotaRebota pelotaAux = it.next();
                if (etiqueta.getBounds().intersects(pelotaAux.etiqueta.getBounds())){
                    DIAMETRO = DIAMETRO+10;
                    etiqueta.setBounds(x, y, DIAMETRO, DIAMETRO);
                    etiqueta.setFont(new Font("SansSerif", Font.BOLD, DIAMETRO));
                    gestion.terminarPelota(pelotaAux);
                    frame.remove(pelotaAux.etiqueta);
                    it.remove();
                    frame.repaint();
                }
            }
           
            if (pulsaW){
                y= y-3;
                SwingUtilities.invokeLater(() -> etiqueta.setLocation(x, y));
            }
            if (pulsaS){
                y= y+3;
                SwingUtilities.invokeLater(() -> etiqueta.setLocation(x, y));
            }
            if (pulsaA){
                x=x-3;
                SwingUtilities.invokeLater(() -> etiqueta.setLocation(x, y));
            }
            if (pulsaD){
                x=x+3;
                SwingUtilities.invokeLater(() -> etiqueta.setLocation(x, y));
            }

            // maneja la velocidad con un retraso.
           try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
