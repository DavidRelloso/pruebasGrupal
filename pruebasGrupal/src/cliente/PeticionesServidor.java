package cliente;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class PeticionesServidor {

	public static void peticionServidor(String texto) {

		try {
			Socket socket = new Socket("DAM2-24", 5000);

			PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
			BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

			// Enviar mensaje al servidor
			salida.println("Hola servidor");

			// Recibir respuesta
			//String respuesta = entrada.readLine();
			//System.out.println("Respuesta del servidor: " + respuesta);

			DataInputStream in = new DataInputStream(socket.getInputStream());
			boolean ok = in.readBoolean();

			if(ok) {
				javax.swing.SwingUtilities.invokeLater(() -> {
					new PantallaInicio().setVisible(true);
				});

			} else {
				System.out.println("El servidor no está listo para recibir datos.");
			}
			
			socket.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
