package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class PantallaBienvenida extends JFrame {

    public PantallaBienvenida() {

        setTitle("AAPHAL");
        setSize(960, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // ==========================
        // FONDO DEGRADADO
        // ==========================
        JPanel fondo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                Color verdeClaro = new Color(225, 240, 225);
                Color verdeOscuro = new Color(16, 90, 48, 189);

                GradientPaint gp = new GradientPaint(
                        0, 0, verdeClaro,
                        0, getHeight(), verdeOscuro
                );

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        fondo.setLayout(new GridBagLayout());
        setContentPane(fondo);

        // ==========================
        // CONTENIDO
        // ==========================
        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        // AÑO
        JLabel anio = new JLabel("2026");
        anio.setAlignmentX(Component.CENTER_ALIGNMENT);
        anio.setFont(new Font("Georgia", Font.PLAIN, 22));
        anio.setForeground(new Color(40, 40, 40));

        // TÍTULO
        JLabel titulo = new JLabel("AAPHAL");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setFont(new Font("Arial Black", Font.BOLD, 72));
        titulo.setForeground(new Color(38, 70, 38));

        // SUBTÍTULO
        JLabel subtitulo = new JLabel(
                "<html><div style='text-align:center;'>"
                        + "ASOCIACIÓN DE AGRICULTORES DE PALTO EN HUAMANPALI — ALTO LARÁN"
                        + "</div></html>"
        );
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(60, 75, 55));

        // ==========================
        // BOTONES
        // ==========================
        JButton btnIngresar = crearBoton("Ingresar",
                new Color(177, 199, 154), new Color(45, 60, 35));

        JButton btnSalir = crearBoton("Salir",
                new Color(177, 199, 154), new Color(45, 60, 35));

        // 🔥 ARREGLADO: ahora sí abre la ventana
        btnIngresar.addActionListener(e -> {
            new UsuarioListaView().setVisible(true);
            dispose();
        });

        btnSalir.addActionListener(e -> System.exit(0));

        JPanel botones = new JPanel();
        botones.setOpaque(false);
        botones.add(btnIngresar);
        botones.add(btnSalir);

        // ==========================
        // ENSAMBLAR
        // ==========================
        contenido.add(anio);
        contenido.add(Box.createRigidArea(new Dimension(0, 5)));
        contenido.add(titulo);
        contenido.add(Box.createRigidArea(new Dimension(0, 10)));
        contenido.add(subtitulo);
        contenido.add(Box.createRigidArea(new Dimension(0, 30)));
        contenido.add(botones);

        fondo.add(contenido);
    }

    // ==========================
    // BOTÓN PÍLDORA
    // ==========================
    private JButton crearBoton(String texto, Color fondoBtn, Color textoColor) {

        JButton b = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 40, 40));

                super.paintComponent(g2);
                g2.dispose();
            }
        };

        b.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        b.setForeground(textoColor);
        b.setBackground(fondoBtn);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setOpaque(false);
        b.setPreferredSize(new Dimension(150, 45));

        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaBienvenida().setVisible(true));
    }
}