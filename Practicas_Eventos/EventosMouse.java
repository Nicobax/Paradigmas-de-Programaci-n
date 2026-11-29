import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class EventosMouse extends JFrame{
    public EventosMouse(){
        JLabel lblSaludo = new JLabel();
        lblSaludo.setBounds(25, 10, 350, 30);

        JLabel lblInstruccion = new JLabel("Ingrese su nombre:");
        lblInstruccion.setBounds(25, 165, 200, 30);

        JTextField campoSaludo = new JTextField(200);
        campoSaludo.setBounds(25, 200, 200, 30);

        JButton boton = new JButton("Saludar");
        boton.setBounds(25, 235, 150, 30);

        MouseListener listener = new MouseListener() {
           /* @Override
            public void mouseClicked(MouseEvent e) {
                lblSaludo.setText("MouseClicked");
            } */

            @Override
            public void mousePressed(MouseEvent e) {
                lblSaludo.setText("MousePressed");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                lblSaludo.setText("MouseReleased");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lblSaludo.setText("MouseEntered");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblSaludo.setText("MouseExited");
            }

            @Override 
            public void mouseClicked(MouseEvent e){
                if(e.getSource() == campoSaludo){
                    lblSaludo.setText("MouseClicked en el campo de texto");
                }
                if(e.getSource() == boton){
                    lblSaludo.setText("MouseClicked en el boton");
                }
            }
        };

        boton.addMouseListener(listener);
        campoSaludo.addMouseListener(listener);

        add(lblSaludo);
        add(lblInstruccion);
        add(campoSaludo);
        add(boton);

        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        EventosMouse objEventosMouse = new EventosMouse();
    }
}
