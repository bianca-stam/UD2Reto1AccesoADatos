package Ejercicio;

import javax.swing.*;
import java.awt.*;

public class VentanaBuscar extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtMatricula;
    private JTextArea areaResultado;
    private OperacionesCRUD crud = new OperacionesCRUD();

    public VentanaBuscar() {
        setTitle("Buscar Automóvil");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelTop = new JPanel(new GridLayout(1, 3, 10, 10));
        panelTop.add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField();
        panelTop.add(txtMatricula);
        JButton btnBuscar = new JButton("Buscar");
        panelTop.add(btnBuscar);

        add(panelTop, BorderLayout.NORTH);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscar());
    }

    private void buscar() {
        String mat = txtMatricula.getText();
        Automovil a = crud.obtenerPorMatricula(mat);
        if (a != null) {
            areaResultado.setText(a.toString());
        } else {
            areaResultado.setText("No se encontró ningún automóvil con esa matrícula.");
        }
    }
}
