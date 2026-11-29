package Interfaz_Grafica;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class OperacionesAritmeticas {
    private JFrame fr_Ventana;
    private JLabel lblInstruccion, lblNum1, lblNum2, lblResultado;
    private JTextField jtfNum1, jtfNum2, jtfResultado;
    private JButton bCalcular, bCerrar;
    private JPanel pnlSuperior, pnlCentral, pnlInferior;
    private JRadioButton rbSuma, rbResta, rbMultiplicacion, rbDivision;

    public OperacionesAritmeticas(){
        fr_Ventana = new JFrame("Operaciones Artirmeticas");
        pnlSuperior = new JPanel();
        pnlCentral = new JPanel();
        pnlInferior = new JPanel();

        lblInstruccion = new JLabel("<html> Ingresa dos numeros y da clic en el boton Suma opara realizar la suma </html>");
        lblNum1 = new JLabel("Numero A: ");
        lblNum2 = new JLabel("Numero B: ");
        lblResultado = new JLabel("Resultado: ");

        jtfNum1 = new JTextField(5);
        jtfNum2 = new JTextField(5);
        jtfResultado = new JTextField(10);
        jtfResultado.setEditable(false); /* No se puede editar el resultado */

        ButtonGroup operaciones = new ButtonGroup(); /* Agrupa los radio buttons */
        rbSuma = new JRadioButton("Sumar");
        rbResta = new JRadioButton("Restar");
        rbMultiplicacion = new JRadioButton("Multiplicar");
        rbDivision = new JRadioButton("Dividir");
        operaciones.add(rbSuma);
        operaciones.add(rbResta);
        operaciones.add(rbMultiplicacion);
        operaciones.add(rbDivision);

        bCalcular = new JButton("Calcular");
        bCerrar = new JButton("Cerrar");
    }

    public void acomodarEnVentana(){

        /* bCalcular va a recibir las acciones y new hace las acciones */
        bCalcular.addActionListener(new ManejadorBotonCalcular());
        bCerrar.addActionListener(new ManejadorBotonCerrar());
        fr_Ventana.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we){
                System.exit(0);
            }
        }); /* Creamos el metodo para cerrar la pestañana con el boton de la X */

        pnlSuperior.add(lblInstruccion);
        fr_Ventana.add(pnlSuperior, BorderLayout.NORTH);

        pnlCentral.setLayout(new GridLayout(6, 2)); /* 6 filas, 2 columnas */
        pnlCentral.add(lblNum1);
        pnlCentral.add(jtfNum1);
        pnlCentral.add(lblNum2);
        pnlCentral.add(jtfNum2);
        pnlCentral.add(lblResultado);
        pnlCentral.add(jtfResultado);
        pnlCentral.add(rbSuma);
        pnlCentral.add(rbResta);
        pnlCentral.add(rbMultiplicacion);
        pnlCentral.add(rbDivision);

        fr_Ventana.add(pnlCentral, BorderLayout.CENTER);

        pnlInferior.add(bCalcular);
        pnlInferior.add(bCerrar);
        fr_Ventana.add(pnlInferior, BorderLayout.SOUTH);

        fr_Ventana.setSize(500, 300); /* Ancho, Alto */
        fr_Ventana.setVisible(true);
    }

    class ManejadorBotonCalcular implements ActionListener{

        @Override
        public void actionPerformed(java.awt.event.ActionEvent actionEvent){
            double num1, num2, resultado;

            if(jtfNum1.getText().isEmpty() || jtfNum2.getText().isEmpty()){
                JOptionPane.showMessageDialog(fr_Ventana, "Debes ingresar ambos numeros", "Faltan datos", JOptionPane.ERROR_MESSAGE);
                if(jtfNum1.getText().isEmpty()){
                    jtfNum1.requestFocus();
                }
                else{
                    jtfNum2.requestFocus();
                }
                return;
            }

            if(rbSuma.isSelected()){
                num1 = Double.parseDouble(jtfNum1.getText());
                num2 = Double.parseDouble(jtfNum2.getText());
                resultado = num1 + num2;
                jtfResultado.setText(String.valueOf(resultado));
            }
            else if(rbResta.isSelected()){
                num1 = Double.parseDouble(jtfNum1.getText());
                num2 = Double.parseDouble(jtfNum2.getText());
                resultado = num1 - num2;
                jtfResultado.setText(String.valueOf(resultado));
            }
            else if(rbMultiplicacion.isSelected()){
                num1 = Double.parseDouble(jtfNum1.getText());
                num2 = Double.parseDouble(jtfNum2.getText());
                resultado = num1 * num2;
                jtfResultado.setText(String.valueOf(resultado));
            }
            else if(rbDivision.isSelected()){
                num1 = Double.parseDouble(jtfNum1.getText());
                num2 = Double.parseDouble(jtfNum2.getText());
                resultado = num1 / num2;
                jtfResultado.setText(String.valueOf(resultado));
            }
        }
    }

    class ManejadorBotonCerrar implements ActionListener{
        @Override 
        public void actionPerformed(java.awt.event.ActionEvent actionEvent){
            System.exit(0);
        }
    }

    public static void main(String [] args){
        OperacionesAritmeticas iguOperacionesAritmeticas = new OperacionesAritmeticas();
        iguOperacionesAritmeticas.acomodarEnVentana();
    }
}
