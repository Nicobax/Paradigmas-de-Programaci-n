import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class EventosMouseRueda extends JFrame{
    public EventosMouseRueda(){

        JLabel lblMovedX = new JLabel("Moved x:");
        lblMovedX.setBounds(25, 10, 1000, 30);

        JLabel lblMovedY = new JLabel("Moved y:");
        lblMovedY.setBounds(230, 10, 100, 30);

        JLabel lblDraggedX = new JLabel("Dragged x:");
        lblDraggedX.setBounds(25, 40, 110, 30);

        JLabel lblDraggedY = new JLabel("Dragged y:");
        lblDraggedY.setBounds(230, 40, 100, 30);

        JLabel lblSaludo = new JLabel();
        lblSaludo.setBounds(25, 10, 350, 30);

        JLabel lblInstruccion = new JLabel("Ingresa tu nombre: ");
        lblInstruccion.setBounds(25, 165, 200, 30);

        JTextField campoSaludo = new JTextField(200);
        campoSaludo.setBounds(25, 200, 200, 30);

        JButton boton = new JButton("Saludar");
        boton.setBounds(25, 235, 150, 30);

        MouseListener listener = new MouseListener(){
            @Override
            public void mouseClicked(MouseEvent e){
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
                else if(e.isMetaDown()){
                    lblSaludo.setText("Clic + derecho");
                    System.out.println("Clic + derecho");
                }
                else{
                    lblSaludo.setText("Clic izquioerdo");
                    System.out.println("Clic izquierdo");
                }
                if(e.getClickCount() == 2){
                    lblSaludo.setText("Doble clic");
                    System.out.println("Doble clic");
                }
            }

            @Override
            public void mousePressed(MouseEvent e){
            }

            @Override 
            public void mouseReleased(MouseEvent e){
            }

            @Override 
            public void mouseEntered(MouseEvent e){
            }

            @Override 
            public void mouseExited(MouseEvent e){
            }
        };

        MouseWheelListener whell = new MouseWheelListener() {
            @Override 
            public void mouseWheelMoved(MouseWheelEvent e){
                System.out.print("mouse wheel");
                if(e.getPreciseWheelRotation() == -1){
                    System.out.println("rueda hacia arriba");
                }
                if(e.getPreciseWheelRotation() == 1){
                    System.out.println("rueda hacia abajo");
                }
            }
        };

        MouseMotionListener motionListener = new java.awt.event.MouseMotionListener() {
            @Override 
            public void mouseDragged(MouseEvent e){
                System.out.println("dragged");
                lblDraggedX.setText("Dragged x: " + e.getX());
                lblDraggedY.setText("Dragged y: " + e.getY());
            }
            @Override 
            public void mouseMoved(MouseEvent e){
                System.out.println("moved");
                lblMovedX.setText("Moved x: " + e.getX());
                lblMovedY.setText("Moved y: " + e.getY());
            }
        };

        boton.addMouseListener(listener);
        campoSaludo.addMouseListener(listener);

        campoSaludo.addMouseWheelListener(whell);

        this.addMouseMotionListener(motionListener);

        add(lblSaludo);
        add(lblInstruccion);
        add(campoSaludo);
        add(boton);

        add(lblMovedX);
        add(lblMovedY);
        add(lblDraggedX);
        add(lblDraggedY);

        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args){
        EventosMouseRueda objEventoMouse = new EventosMouseRueda();
    }
}
