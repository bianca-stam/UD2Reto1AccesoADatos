package Ejercicio;

/* Clase para la ventana Principal creada usando GUI que al pulsar un 
 * botón te abre la ventana con la accion elegida */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VentanaPrincipal extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public VentanaPrincipal() {
        setTitle("Gestor de Automóviles");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 10, 10));

        JButton btnInsertar = new JButton("Insertar automóvil");
        JButton btnActualizar = new JButton("Actualizar automóvil");
        JButton btnEliminar = new JButton("Eliminar automóvil");
        JButton btnListar = new JButton("Listar automóviles");
        JButton btnBuscar = new JButton("Buscar por matrícula");
        JButton btnSalir = new JButton("Salir");

        add(btnInsertar);
        add(btnActualizar);
        add(btnEliminar);
        add(btnListar);
        add(btnBuscar);
        add(btnSalir);

        // Añadimos los ActionListeners a todoss los botones para que abran la opción elegida:
        btnInsertar.addActionListener((ActionEvent e) -> new VentanaInsertar().setVisible(true));
        btnActualizar.addActionListener((ActionEvent e) -> new VentanaActualizar().setVisible(true));
        btnEliminar.addActionListener((ActionEvent e) -> new VentanaEliminar().setVisible(true));
        btnListar.addActionListener((ActionEvent e) -> new VentanaListar().setVisible(true));
        btnBuscar.addActionListener((ActionEvent e) -> new VentanaBuscar().setVisible(true));
        btnSalir.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
