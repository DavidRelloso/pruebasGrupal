package cliente;

public class ClienteTCP {
    public static void main(String[] args) {
    	
		javax.swing.SwingUtilities.invokeLater(() -> {
			System.out.println("Arrancando cliente TCP...");
			new FormularioBasico().setVisible(true);
		});

    }
 
}

