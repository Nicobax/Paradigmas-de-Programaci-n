package Practicas_Ventanas;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Main extends JFrame implements ActionListener{
    private JButton btnVentana1, btnVentana2, btnVentana3, btnVentana4, btnVentana5;

    public Main(){
        setLayout(new GridLayout(2, 3));

        btnVentana1 = new JButton("Abrir una ventana");
        btnVentana1.addActionListener(this);
        getContentPane().add(btnVentana1);

        btnVentana2 = new JButton("Abrir un dialogo");
        btnVentana2.addActionListener(this);
        getContentPane().add(btnVentana2);

        btnVentana3 = new JButton("Abrir un MessageDialog");
        btnVentana3.addActionListener(this);
        getContentPane().add(btnVentana3);

        btnVentana4 = new JButton("Abrir un InputDialog");
        btnVentana4.addActionListener(this);
        getContentPane().add(btnVentana4);

        btnVentana5 = new JButton("Abrir un InputDialog con opciones");
        btnVentana5.addActionListener(this);
        getContentPane().add(btnVentana5);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Ventanas!");
        setSize(700, 150);
        setVisible(true);
    }

    public Color getButtonForegroundColor(){
        return btnVentana1.getForeground();
    }

    public Color getButtonForeground(){
        return btnVentana1.getForeground();
    }

    public Color getButtonBackground(){
        return btnVentana1.getBackground();
    }

    public void setButtonBackground(Color c){
        btnVentana1.setBackground(c);
        btnVentana2.setBackground(c);
        btnVentana3.setBackground(c);
        btnVentana4.setBackground(c);
        btnVentana5.setBackground(c);
    }

    public void setButtonForeground(Color c){
        btnVentana1.setForeground(c);
        btnVentana2.setForeground(c);
        btnVentana3.setForeground(c);
        btnVentana4.setForeground(c);
        btnVentana5.setForeground(c);
    }

    public static void main(String[] args){
        Main app = new Main();
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnVentana1){
            Ventana v = new Ventana(this);
            v.setLocationRelativeTo(this);
            v.setVisible(true);
        } else if(e.getSource() == btnVentana2){
            Dialogo d = new Dialogo(this);
            d.setLocationRelativeTo(this);
            d.setVisible(true);

            setButtonForeground(d.getColor());

            d.dispose();
        } else if(e.getSource() == btnVentana3){
            JOptionPane.showMessageDialog(this, "Hola, soy un MessageDialog", "MessageDialog", JOptionPane.INFORMATION_MESSAGE);
        } else if(e.getSource() == btnVentana4){
            String nombre = JOptionPane.showInputDialog(this, "¿Cuál es tu nombre?", "InputDialog", JOptionPane.QUESTION_MESSAGE);
            if(nombre != null){
                JOptionPane.showMessageDialog(this, "Hola " + nombre + ", mucho gusto!", "Saludo", JOptionPane.INFORMATION_MESSAGE);
            }
        } else if(e.getSource() == btnVentana5){
            String[] edad = {"0-14", "15-20", "21-30", "31-60", "61+"};
            int seleccion = JOptionPane.showOptionDialog(this, "¿Cuál es tu edad?", "InputDialog con opciones", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, edad, edad[0]);
            if(edad.equals(edad[0])){
                JOptionPane.showMessageDialog(this, "Eres joven");
            } else if(edad.equals(edad[1])){
                JOptionPane.showMessageDialog(this, "Eres adolecente");
            } else if(edad.equals(edad[2])){
                JOptionPane.showMessageDialog(this, "Eres adulto joven");
            } else if(edad.equals(edad[3])){
                JOptionPane.showMessageDialog(this, "Eres adulto");
            } else if(edad.equals(edad[4])){
                JOptionPane.showMessageDialog(this, "Eres adulto mayor");
            }
        }
    }
}
