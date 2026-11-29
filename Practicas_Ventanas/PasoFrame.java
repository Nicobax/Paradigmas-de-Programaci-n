package Practicas_Ventanas;
import java.awt.*;
import java.awt.event.*;

public class PasoFrame extends Frame{
    Frame vent1, vent2;
    Button bUno, bDos, bSalir;

    public PasoFrame(){
        bSalir = new Button("Salir");
        bSalir.setBounds(150, 105, 100, 25);
        bSalir.setBackground(Color.red);
        bSalir.setForeground(Color.white);

        bSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                System.exit(0);
            }
        });

        vent1 = new Frame("Esta es la ventana 1");
        vent1.setBounds((1366/2),(768/2), 400, 200);
        vent1.setBackground(Color.blue);
        vent1.setLayout(null);
        vent1.setVisible(true);

        bUno = new Button("Ventana 2");
        bUno.setBounds(150, 75, 100, 25);
        bUno.setBackground(Color.yellow);
        bUno.setForeground(Color.black);

        vent1.add(bUno);
        vent1.add(bSalir);

        bUno.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                vent2.setVisible(true);
                vent1.setVisible(false);
            }
        });

        bSalir = new Button("Salir");
        bSalir.setBounds(150, 105, 100, 25);
        bSalir.setBackground(Color.red);
        bSalir.setForeground(Color.white);

        bSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                System.exit(0);
            }
        });

        vent2 = new Frame("Esta es la ventana 2");
        vent2.setBounds((1366/2), (768/2), 400, 200);
        vent2.setBackground(Color.yellow);
        vent2.setLayout(null);
        vent2.setVisible(false);

        bDos = new Button("Ventana 1");
        bDos.setBounds(150, 75, 100, 25);
        bDos.setBackground(Color.blue);
        bDos.setForeground(Color.white);

        vent2.add(bDos);
        vent2.add(bSalir);

        bDos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                vent1.setVisible(true);
                vent2.setVisible(false);
            }
        });
    }

    public static void main (String [] args){
        PasoFrame ventana = new PasoFrame();
        ventana.validate();
    }
}
