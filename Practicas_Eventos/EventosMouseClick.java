import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class EventosMouseClick extends JFrame{
    public EventosMouseClick(){
        JLabel lblSaludo = new JLabel();
        lblSaludo.setBounds(25, 10, 350, 30);

        JLabel lblInstruccion = new JLabel("Ingrese su nombre:");
        lblInstruccion.setBounds(25, 165, 200, 30);

        JTextField campoSaludo = new JTextField(200);
        campoSaludo.setBounds(25, 200, 200, 30);

        JButton boton = new JButton("Saludar");
        boton.setBounds(25, 235, 150, 30);

        MouseListener listener = new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(e.isAltDown()){
                    lblSaludo.setText("Clic + alt");
                    System.out.println("Clic + alt");
                }
                else if(e.isControlDown()){
                    lblSaludo.setText("Clic + control");
                    System.out.println("Clic + control");
                }
                else if(e.isShiftDown()){
                    lblSaludo.setText("Clic + shift");
                    System.out.println("Clic + shift");
                }
                else{
                    lblSaludo.setText("Clic izquierdo");
                    System.out.println("Clic izquierdo");
                }
                if(e.getClickCount() == 2){
                    lblSaludo.setText("Doble clic");
                    System.out.println("Doble clic");
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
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
        EventosMouseClick objEventoMouse = new EventosMouseClick();
    }
}
