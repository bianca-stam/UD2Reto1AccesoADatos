package Ejercicio;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class VentanaInsertar extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtMatricula, txtFecha, txtMarca, txtModelo;
    private OperacionesCRUD crud = new OperacionesCRUD();

    public VentanaInsertar() {
        setTitle("Insertar Automóvil");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField();
        add(txtMatricula);

        add(new JLabel("Fecha permiso (YYYY-MM-DD):"));
        txtFecha = new JTextField();
        add(txtFecha);

        add(new JLabel("Marca:"));
        txtMarca = new JTextField();
        add(txtMarca);

        add(new JLabel("Modelo:"));
        txtModelo = new JTextField();
        add(txtModelo);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCerrar = new JButton("Cerrar");
        add(btnGuardar);
        add(btnCerrar);

        btnGuardar.addActionListener(e -> guardar());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void guardar() {
        try {
            Automovil a = new Automovil(
                    txtMatricula.getText(),
                    Date.valueOf(txtFecha.getText()),
                    txtMarca.getText(),
                    txtModelo.getText()
            );
            if (crud.insertar(a)) {
                JOptionPane.showMessageDialog(this, "Automóvil insertado correctamente.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error al insertar el automóvil.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage());
        }
    }
}
