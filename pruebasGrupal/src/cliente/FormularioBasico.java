package cliente;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class FormularioBasico extends JFrame {

    public FormularioBasico() {
        setTitle("Formulario Básico");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));

        // Componentes del formulario
        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField();

        JLabel lblEmail = new JLabel("Email:");
        JTextField txtEmail = new JTextField();

        JButton btnEnviar = new JButton("Enviar");

        // Añadir componentes al panel
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(lblEmail);
        panel.add(txtEmail);
        panel.add(new JLabel()); // hueco vacío
        panel.add(btnEnviar);

        add(panel);

        // Acción del botón
        btnEnviar.addActionListener(e -> {
            String nombre = txtNombre.getText();
            String email = txtEmail.getText();

            String datos = "Nombre: " + nombre + ", Email: " + email;

            //enviarAlServidor(datos);
            
            PeticionesServidor.peticionServidor(datos);


            JOptionPane.showMessageDialog(
                    null,
                    "Datos enviados al servidor",
                    "OK",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    }

    
//    
//    public static void enviarAlServidor(String texto) {
//    	
//        try {
//            Socket socket = new Socket("DAM2-24", 5000);
//            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
//            salida.println(texto);
//            
//        	BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//        	String respuesta = entrada.readLine();
//        	System.out.println("Respuesta del servidor: " + respuesta);
//            socket.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//    
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            new FormularioBasico().setVisible(true);
//        });
//    }
//    
    
}
