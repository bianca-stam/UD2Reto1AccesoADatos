package Ejercicio;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class VentanaActualizar extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtMatricula, txtFecha, txtMarca, txtModelo;
    private OperacionesCRUD crud = new OperacionesCRUD();

    public VentanaActualizar() {
        setTitle("Actualizar Automóvil");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField();
        add(txtMatricula);

        add(new JLabel("Nueva fecha (YYYY-MM-DD):"));
        txtFecha = new JTextField();
        add(txtFecha);

        add(new JLabel("Nueva marca:"));
        txtMarca = new JTextField();
        add(txtMarca);

        add(new JLabel("Nuevo modelo:"));
        txtModelo = new JTextField();
        add(txtModelo);

        JButton btnActualizar = new JButton("Actualizar");
        JButton btnCerrar = new JButton("Cerrar");
        add(btnActualizar);
        add(btnCerrar);

        btnActualizar.addActionListener(e -> actualizar());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void actualizar() {
        try {
            Automovil a = new Automovil(
                    txtMatricula.getText(),
                    Date.valueOf(txtFecha.getText()),
                    txtMarca.getText(),
                    txtModelo.getText()
            );
            if (crud.actualizar(a)) {
                JOptionPane.showMessageDialog(this, "Automóvil actualizado correctamente.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la matrícula o error en la actualización.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage());
        }
    }
}
