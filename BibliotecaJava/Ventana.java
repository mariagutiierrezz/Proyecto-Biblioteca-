import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal corregida y compatible con:
 *  - PanelAgregarAutor
 *  - PanelAgregarLibro
 *  - PanelBuscarAutor
 *  - PanelBuscarLibro
 *  Todos deben existir en la misma carpeta.
 */
public class Ventana extends JFrame {

    private final Biblioteca bib = new Biblioteca();
    private final JPanel panelContenido = new JPanel(new CardLayout());

    public Ventana() {
        super("📚 Biblioteca - Versión corregida");

        // Ventana
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(920, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setResizable(false);

        // Fuente y colores
        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 22);
        Font fontBoton = new Font("Segoe UI", Font.PLAIN, 14);
        Color bgSidebar = new Color(48, 50, 54);
        Color bgMain = new Color(245, 246, 248);

        // PANEL SUPERIOR (header)
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(35, 36, 38));
        header.setPreferredSize(new Dimension(0, 64));
        JLabel lbl = new JLabel("  📚 Sistema Biblioteca", SwingConstants.LEFT);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(fontTitulo);
        header.add(lbl, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(bgSidebar);
        sidebar.setLayout(new GridBagLayout()); // para centrar verticalmente
        sidebar.setPreferredSize(new Dimension(220, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 12, 8, 12);

        JPanel btns = new JPanel(new GridLayout(6, 1, 10, 10));
        btns.setOpaque(false);

        JButton bInicio = createSidebarButton("Inicio", fontBoton);
        JButton bAgregarAutor = createSidebarButton("➕ Agregar Autor", fontBoton);
        JButton bAgregarLibro = createSidebarButton("📘 Agregar Libro", fontBoton);
        JButton bBuscarAutor = createSidebarButton("🔎 Buscar Autor", fontBoton);
        JButton bBuscarLibro = createSidebarButton("🔎 Buscar Libro", fontBoton);

        btns.add(bInicio);
        btns.add(bAgregarAutor);
        btns.add(bAgregarLibro);
        btns.add(bBuscarAutor);
        btns.add(bBuscarLibro);

        sidebar.add(btns, gbc);
        add(sidebar, BorderLayout.WEST);

        // PANEL CONTENIDO (cards)
        panelContenido.setBackground(bgMain);
        panelContenido.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        // Panel inicio (centrado)
        panelContenido.add(createInicioPanel(), "INICIO");

        // Panels que requieren Biblioteca en constructor
        panelContenido.add(new PanelAgregarAutor(bib), "ADD_AUTOR");
        panelContenido.add(new PanelAgregarLibro(bib), "ADD_LIBRO");
        panelContenido.add(new PanelBuscarAutor(bib), "BUSCAR_AUTOR");
        panelContenido.add(new PanelBuscarLibro(bib), "BUSCAR_LIBRO");

        add(panelContenido, BorderLayout.CENTER);

        // Acciones botones -> mostrar card
        bInicio.addActionListener(e -> showCard("INICIO"));
        bAgregarAutor.addActionListener(e -> showCard("ADD_AUTOR"));
        bAgregarLibro.addActionListener(e -> showCard("ADD_LIBRO"));
        bBuscarAutor.addActionListener(e -> showCard("BUSCAR_AUTOR"));
        bBuscarLibro.addActionListener(e -> showCard("BUSCAR_LIBRO"));

        // Mostrar inicio
        showCard("INICIO");

        setVisible(true);
    }

    // Crea un JButton estilizado para la barra lateral
    private JButton createSidebarButton(String text, Font f) {
        JButton b = new JButton(text);
        b.setFont(f);
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(70, 73, 77));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(180, 36));

        // efecto hover
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(95, 99, 104));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(70, 73, 77));
            }
        });
        return b;
    }

    // Panel inicial centrado y con resumen básico
    private JPanel createInicioPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(new Color(245, 246, 248));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.insets = new Insets(8, 8, 8, 8);

        JLabel titulo = new JLabel("Bienvenido a la Biblioteca");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subt = new JLabel("<html><div style='text-align:center;'>Usa el menú para agregar o buscar autores y libros.<br>Haz clic en \"Refrescar\" para actualizar el resumen.</div></html>");
        subt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subt.setHorizontalAlignment(SwingConstants.CENTER);

        JTextArea resumen = new JTextArea(6, 36);
        resumen.setEditable(false);
        resumen.setFont(new Font("Consolas", Font.PLAIN, 13));
        resumen.setText(buildResumenTexto());

        JButton btnRef = new JButton("Refrescar");
        btnRef.setPreferredSize(new Dimension(120, 36));
        btnRef.addActionListener(e -> resumen.setText(buildResumenTexto()));

        JPanel box = new JPanel();
        box.setBackground(new Color(245, 246, 248));
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        subt.setAlignmentX(Component.CENTER_ALIGNMENT);
        resumen.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRef.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.add(titulo);
        box.add(Box.createVerticalStrut(8));
        box.add(subt);
        box.add(Box.createVerticalStrut(12));
        box.add(new JScrollPane(resumen));
        box.add(Box.createVerticalStrut(12));
        box.add(btnRef);

        p.add(box, c);
        return p;
    }

    // Texto con resumen de la biblioteca
    private String buildResumenTexto() {
        StringBuilder sb = new StringBuilder();
        sb.append("Autores registrados: ").append(bib.getAutores().size()).append("\n");
        sb.append("Libros registrados: ").append(bib.getLibros().size()).append("\n\n");
        sb.append("Lista rápida de autores:\n");
        for (Autor a : bib.getAutores()) {
            sb.append(" - ").append(a.toString()).append("\n");
        }
        return sb.toString();
    }

    // Muestra la card por nombre
    private void showCard(String name) {
        CardLayout cl = (CardLayout) panelContenido.getLayout();
        cl.show(panelContenido, name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ventana());
    }
}





