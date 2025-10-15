/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pablo.juegopelotas;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Insets;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;

/**
 *
 * @author Diurno
 */
public class PelotaRebota extends Thread {

    private JLabel etiqueta;
    private int x, y;
    private int dx, dy;
    private final int DIAMETRO = 30;
    private final Random rand = new Random();
    public boolean parar = false;
    public boolean terminar = false;

    //Tamaño del Frame
    private final int ANCHO_FRAME;
    private final int ALTO_FRAME;

    //El constructor  de la pelota recibe un JFrame para poder representarse en él
    public PelotaRebota(PelotasFrame frame) {
        ANCHO_FRAME = frame.getWidth();
        ALTO_FRAME = frame.getHeight();
        // Posición inicial aleatoria
        x = rand.nextInt(ANCHO_FRAME - DIAMETRO);
        y = rand.nextInt(ALTO_FRAME - DIAMETRO);

        // Velocidades aleatorias (entre 2 y 5)
        dx = rand.nextInt(3) + 2;
        dy = rand.nextInt(3) + 2;

        // Crear la etiqueta (la "pelota")
        etiqueta = new JLabel("●", SwingConstants.CENTER);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, DIAMETRO));
        etiqueta.setForeground(new Color(rand.nextFloat(), rand.nextFloat(), rand.nextFloat()));
        etiqueta.setBounds(x, y, DIAMETRO, DIAMETRO);

        // Agregarla al frame (en el hilo de Swing)
        SwingUtilities.invokeLater(() -> frame.add(etiqueta));
    }

    @Override
    public void run() {
        while (!terminar) {
            if (parar) {
                try {
                    synchronized (this) {
                        parar = false;
                        wait();
                    }
                } catch (InterruptedException ex) {
                    Logger.getLogger(PelotaRebota.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            //incrementa posición
            x += dx;
            y += dy;

            // Rebote en bordes
            if (x <= 0 || x + DIAMETRO >= ANCHO_FRAME) {
                dx = -dx;
            }
            if (y <= 0 || y + DIAMETRO >= ALTO_FRAME - 40) {
                dy = -dy;
            }

            // Actualizar posición
            SwingUtilities.invokeLater(() -> etiqueta.setLocation(x, y));

            // maneja la velocidad con un retraso.
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
