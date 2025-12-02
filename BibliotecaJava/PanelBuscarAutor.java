import javax.swing.*;
import java.awt.*;

public class PanelBuscarAutor extends JPanel {

    public PanelBuscarAutor(Biblioteca bib) {

        setLayout(new BorderLayout(10, 10));

        JPanel arriba = new JPanel(new GridLayout(1, 2, 10, 10));
        JLabel lblNom = new JLabel("Nombre del autor:");
        JTextField txtNom = new JTextField();
        arriba.add(lblNom);
        arriba.add(txtNom);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        JButton btnBuscar = new JButton("Buscar");

        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(btnBuscar, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> {
            String nombre = txtNom.getText();
            Autor a = bib.buscarAutorPorNombre(nombre);

            area.setText("");

            if (a == null) {
                area.setText("No se encontró el autor.");
            } else {
                area.append("Autor encontrado:\n");
                area.append(a.toString());
            }
        });
    }
}

