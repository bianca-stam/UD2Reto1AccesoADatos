package Ejercicio;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaListar extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextArea area;
    private OperacionesCRUD crud = new OperacionesCRUD();

    public VentanaListar() {
        setTitle("Listado de Automóviles");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton btnRefrescar = new JButton("Refrescar");
        JButton btnCerrar = new JButton("Cerrar");
        JPanel panelBotones = new JPanel();
        panelBotones.add(btnRefrescar);
        panelBotones.add(btnCerrar);
        add(panelBotones, BorderLayout.SOUTH);

        btnRefrescar.addActionListener(e -> listar());
        btnCerrar.addActionListener(e -> dispose());

        listar();
    }

    private void listar() {
        List<Automovil> lista = crud.obtenerTodos();
        area.setText("");
        if (lista.isEmpty()) {
            area.append("No hay automóviles registrados.\n");
        } else {
            lista.forEach(a -> area.append(a.toString() + "\n"));
        }
    }
}
