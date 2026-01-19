package cliente;

import javax.swing.*;
import java.awt.*;

public class PantallaInicio extends JFrame {

    public PantallaInicio() {
        setTitle("Pantalla de Inicio");
        setSize(300, 200);
        setLocationRelativeTo(null); // Centra la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campo 1
        JLabel label1 = new JLabel("Campo 1:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(label1, gbc);

        JTextField textField1 = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(textField1, gbc);

        // Campo 2
        JLabel label2 = new JLabel("Campo 2:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(label2, gbc);

        JTextField textField2 = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(textField2, gbc);

        // Botón
        JButton boton = new JButton("Aceptar");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(boton, gbc);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PantallaInicio().setVisible(true);
        });
    }
}
