import javax.swing.*;
import java.awt.*;

public class PanelAgregarAutor extends JPanel {

    public PanelAgregarAutor(Biblioteca bib) {

        setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblId = new JLabel("ID:");
        JTextField txtId = new JTextField();

        JLabel lblNom = new JLabel("Nombre:");
        JTextField txtNom = new JTextField();

        JLabel lblPais = new JLabel("País:");
        JTextField txtPais = new JTextField();

        JLabel lblNacimiento = new JLabel("Año de nacimiento:");
        JTextField txtNac = new JTextField();

        JButton btnGuardar = new JButton("Guardar Autor");

        add(lblId); add(txtId);
        add(lblNom); add(txtNom);
        add(lblPais); add(txtPais);
        add(lblNacimiento); add(txtNac);
        add(new JLabel());
        add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            String id = txtId.getText();
            String nom = txtNom.getText();
            String pais = txtPais.getText();
            int nacimiento;

            if (id.isEmpty() || nom.isEmpty() || pais.isEmpty() || txtNac.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Faltan datos.");
                return;
            }

            try {
                nacimiento = Integer.parseInt(txtNac.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Año inválido.");
                return;
            }

            bib.agregarAutor(new Autor(id, nom, pais, nacimiento));
            JOptionPane.showMessageDialog(this, "Autor guardado.");

            txtId.setText("");
            txtNom.setText("");
            txtPais.setText("");
            txtNac.setText("");
        });
    }
}

