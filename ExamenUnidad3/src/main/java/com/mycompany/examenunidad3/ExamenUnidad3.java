/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examenunidad3;

/**
 *
 * @author PC JIHC
 */
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class ExamenUnidad3 {

    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null,"-----BIENVENIDO-----","INICIO",JOptionPane.INFORMATION_MESSAGE);
        JOptionPane.showMessageDialog(null,"Este programa le será de ayuda organizar los puntos que visitará en su día y el tiempo que le tomará en cada uno");
        JOptionPane.showMessageDialog(null,"1.- Haga click sobre cualquier punto del lienzo."
                + "\n 2.- Ingrese el nombre del lugar y pulse *OK* (Considerando el primero como su punto de partida)"
                + "\n 3.- Haga click sobre otro punto del lienzo y repita el paso 2"
                + "\n 4.- Oprima click derecho sobre 2 lugares a donde requiera ir"
                + "\n 5.- Posteriormente, ingrese el tiempo que considera que le tomará trasladarse a dicho lugar "
                + "\n 6.- Agregue tantos lugares como requiera. Disfrute :D","INSTRUCCIONES",JOptionPane.INFORMATION_MESSAGE);

        JFrame ventana = new JFrame ("GRAFO");
        ventana.add(new dibujo());
        ventana.setSize(600,600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);
    }
}