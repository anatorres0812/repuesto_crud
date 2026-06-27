package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.UsuarioController;
import vallegrande.edu.pe.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UsuarioListaView extends JFrame {

    private final UsuarioController ctrl = new UsuarioController();
    private DefaultTableModel modelo;
    private JTable tabla;

    public UsuarioListaView() {

        setTitle("AAPHAL — Usuarios");
        setSize(960, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel fondo = new JPanel(new BorderLayout());
        setContentPane(fondo);

        // ==========================
        // TABLA
        // ==========================
        String[] cols = {"ID", "Nombre", "Correo", "Teléfono", "Asunto", "Mensaje"};

        modelo = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tabla);
        fondo.add(scroll, BorderLayout.CENTER);

        cargarDatos();

        // ==========================
        // BOTONES
        // ==========================
        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnVolver = new JButton("Volver");

        JPanel panel = new JPanel();
        panel.add(btnNuevo);
        panel.add(btnEditar);
        panel.add(btnEliminar);
        panel.add(btnVolver);

        fondo.add(panel, BorderLayout.SOUTH);

        // ==========================
        // ACCIONES
        // ==========================
        btnNuevo.addActionListener(e -> {
            new UsuarioFormView(this, null).setVisible(true);
            cargarDatos();
        });

        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) return;

            Usuario u = getUsuario(fila);
            new UsuarioFormView(this, u).setVisible(true);
            cargarDatos();
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) return;

            int id = (int) modelo.getValueAt(fila, 0);
            ctrl.eliminar(id);
            cargarDatos();
        });

        btnVolver.addActionListener(e -> {
            new PantallaBienvenida().setVisible(true);
            dispose();
        });
    }

    public void cargarDatos() {
        modelo.setRowCount(0);
        List<Usuario> lista = ctrl.listar();

        for (Usuario u : lista) {
            modelo.addRow(new Object[]{
                    u.getId(),
                    u.getNombre(),
                    u.getCorreo(),
                    u.getTelefono(),
                    u.getAsunto(),
                    u.getMensaje()
            });
        }
    }

    private Usuario getUsuario(int fila) {
        return new Usuario(
                (int) modelo.getValueAt(fila, 0),
                (String) modelo.getValueAt(fila, 1),
                (String) modelo.getValueAt(fila, 2),
                (String) modelo.getValueAt(fila, 3),
                (String) modelo.getValueAt(fila, 4),
                (String) modelo.getValueAt(fila, 5)
        );
    }
}