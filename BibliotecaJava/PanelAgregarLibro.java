import javax.swing.*;
import java.awt.*;

public class PanelAgregarLibro extends JPanel {

    public PanelAgregarLibro(Biblioteca bib) {

        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel lblTitulo = new JLabel("Título:");
        JTextField txtTitulo = new JTextField();

        JLabel lblAutor = new JLabel("Autor:");
        JComboBox<Autor> combo = new JComboBox<>();

        JButton btnGuardar = new JButton("Guardar Libro");

        add(lblTitulo); add(txtTitulo);
        add(lblAutor); add(combo);
        add(new JLabel()); add(btnGuardar);

        // Recargar autores al abrir
        combo.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent e) {
                combo.removeAllItems();
                for (Autor a : bib.getAutores()) combo.addItem(a);
            }
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent e) {}
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent e) {}
        });

        btnGuardar.addActionListener(e -> {
            String titulo = txtTitulo.getText();
            Autor autor = (Autor) combo.getSelectedItem();

            if (titulo.isEmpty() || autor == null) {
                JOptionPane.showMessageDialog(this, "Faltan datos.");
                return;
            }

            bib.agregarLibro(new Libro(titulo, autor));
            JOptionPane.showMessageDialog(this, "Libro guardado.");

            txtTitulo.setText("");
        });
    }
}

