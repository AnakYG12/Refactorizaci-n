package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {

    private JTextField txtNota1;
    private JTextField txtNota2;
    private JTextField txtNota3;
    private JButton btnCalcular;
    private JLabel lblResultado;

    public MainFrame() {
        setTitle("Calculadora de Promedios");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));

        panel.add(new JLabel("Nota 1:"));
        txtNota1 = new JTextField();
        panel.add(txtNota1);

        panel.add(new JLabel("Nota 2:"));
        txtNota2 = new JTextField();
        panel.add(txtNota2);

        panel.add(new JLabel("Nota 3:"));
        txtNota3 = new JTextField();
        panel.add(txtNota3);

        btnCalcular = new JButton("Calcular");
        panel.add(btnCalcular);

        lblResultado = new JLabel("Resultado:");
        panel.add(lblResultado);

        add(panel);
    }

    // GETTERS
    public double getNota1() {
        return Double.parseDouble(txtNota1.getText());
    }

    public double getNota2() {
        return Double.parseDouble(txtNota2.getText());
    }

    public double getNota3() {
        return Double.parseDouble(txtNota3.getText());
    }

    // SETTER
    public void setResultado(String resultado) {
        lblResultado.setText(resultado);
    }

    // Listener
    public void addCalcularListener(ActionListener listener) {
        btnCalcular.addActionListener(listener);
    }
}
