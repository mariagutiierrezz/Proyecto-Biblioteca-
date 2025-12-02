import javax.swing.*;
import java.awt.*;

public class PanelBuscarLibro extends JPanel {

    public PanelBuscarLibro(Biblioteca bib) {

        setLayout(new BorderLayout(10, 10));

        JPanel arriba = new JPanel(new GridLayout(1, 2, 10, 10));
        JLabel lblTitulo = new JLabel("Título del libro:");
        JTextField txtTitulo = new JTextField();
        arriba.add(lblTitulo);
        arriba.add(txtTitulo);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        JButton btnBuscar = new JButton("Buscar");

        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(btnBuscar, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> {
            String titulo = txtTitulo.getText();
            Libro l = bib.buscarLibroPorTitulo(titulo);

            area.setText("");

            if (l == null) {
                area.setText("No se encontró el libro.");
            } else {
                area.append("Libro encontrado:\n");
                area.append(l.toString());
            }
        });
    }
}
