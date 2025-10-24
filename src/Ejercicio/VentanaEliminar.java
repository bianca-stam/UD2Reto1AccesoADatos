package Ejercicio;

import javax.swing.*;
import java.awt.*;

public class VentanaEliminar extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtMatricula;
    private OperacionesCRUD crud = new OperacionesCRUD();

    public VentanaEliminar() {
        setTitle("Eliminar Automóvil");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 2, 10, 10));

        add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField();
        add(txtMatricula);

        JButton btnEliminar = new JButton("Eliminar");
        JButton btnCerrar = new JButton("Cerrar");
        add(btnEliminar);
        add(btnCerrar);

        btnEliminar.addActionListener(e -> eliminar());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void eliminar() {
        String mat = txtMatricula.getText();
        if (crud.eliminar(mat)) {
            JOptionPane.showMessageDialog(this, "Automóvil eliminado correctamente.");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró esa matrícula o error al eliminar.");
        }
    }
}
