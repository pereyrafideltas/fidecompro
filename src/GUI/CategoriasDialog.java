package GUI;

import service.CatalogService;
import model.Categoria;
import base.Exec;

import javax.swing.*;
import java.awt.*;

public class CategoriasDialog extends JDialog {

    private final CatalogService service = new CatalogService();
    private final JTable tabla = new JTable();
    private final JButton btnNuevo = new JButton("Nueva categoría");
    private final JButton refrescar = new JButton("Refrescar");

    public CategoriasDialog(Frame owner) {
        super(owner, "Categorías", true);
        buildUI();
        setSize(650,420);
        setLocationRelativeTo(owner);
        cargar();
    }

    private void buildUI() {
        setLayout(new BorderLayout());

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(refrescar);
        south.add(btnNuevo);

        add(south, BorderLayout.SOUTH);

        btnNuevo.addActionListener(e -> crear());
        refrescar.addActionListener(e -> cargar());
    }

    private void crear() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre categoría:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            try {
                service.crearCategoria(nombre.trim());
                cargar();
            } catch (Exception ex){
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void cargar() {
        Exec.swingAsync(() -> service.categorias(), list -> {
            Object[][] data = new Object[list.size()][2];

            for (int i=0;i<list.size();i++){
                Categoria c = list.get(i);
                data[i][0] = c.getId();
                data[i][1] = c.getNombre();
            }

            tabla.setModel(new javax.swing.table.DefaultTableModel(
                    data,
                    new String[]{"ID","Nombre"}
            ));
        });
    }
}
