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
public class PelotaPrincipal2 extends Thread{
    private JLabel etiqueta;
    private int x, y;
    private int DIAMETRO = 30;
    private final Random rand = new Random();
    private boolean pulsaUp = false;
    private boolean pulsaRight = false;
    private boolean pulsaLeft = false;
    private boolean pulsaDown = false;

    //Tamaño del Frame
    private final int ANCHO_FRAME;
    private final int ALTO_FRAME;
    private GestionFrame gestion;
    private PelotasFrame frame;
    //El constructor  de la pelota recibe un JFrame para poder representarse en él
    public PelotaPrincipal2(PelotasFrame frame, GestionFrame gestion) {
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
                if (e.getKeyCode()==38){
                    pulsaUp= true;  
                }
                if (e.getKeyCode()==39){
                    pulsaRight= true;  
                }
                if (e.getKeyCode()==37){
                    pulsaLeft= true;  
                }
                if (e.getKeyCode()==40){
                    pulsaDown= true;  
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode()==38){ 
                    pulsaUp= false;  
                }
                if (e.getKeyCode()==39){
                    pulsaRight= false;  
                }
                if (e.getKeyCode()==37){
                    pulsaLeft= false;  
                }
                if (e.getKeyCode()==40){
                    pulsaDown= false;  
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
           
            if (pulsaUp){
                y= y-3;
                SwingUtilities.invokeLater(() -> etiqueta.setLocation(x, y));
            }
            if (pulsaDown){
                y= y+3;
                SwingUtilities.invokeLater(() -> etiqueta.setLocation(x, y));
            }
            if (pulsaLeft){
                x=x-3;
                SwingUtilities.invokeLater(() -> etiqueta.setLocation(x, y));
            }
            if (pulsaRight){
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

