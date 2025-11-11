package GUI;

import service.SubcategoriasService;
import service.CatalogService;
import model.Subcategoria;
import model.Categoria;
import base.Exec;

import javax.swing.*;
import java.awt.*;

public class SubcategoriasDialog extends JDialog {

    private final SubcategoriasService svc = new SubcategoriasService();
    private final CatalogService catSvc = new CatalogService();

    private final JTable tabla = new JTable();
    private final JButton nuevo = new JButton("Nueva subcategoría");
    private final JButton refrescar = new JButton("Refrescar");
    private final JComboBox<Categoria> cbCategorias = new JComboBox<>();

    public SubcategoriasDialog(Frame owner){
        super(owner,"Subcategorías",true);
        setLayout(new BorderLayout());

        JPanel north = new JPanel(new FlowLayout(FlowLayout.LEFT));
        north.add(new JLabel("Categoría:"));
        north.add(cbCategorias);
        add(north,BorderLayout.NORTH);

        add(new JScrollPane(tabla),BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(refrescar);
        south.add(nuevo);
        add(south,BorderLayout.SOUTH);

        setSize(700,450);
        setLocationRelativeTo(owner);

        nuevo.addActionListener(e->crear());
        refrescar.addActionListener(e->cargar());

        cargarCategorias();
        cargar();
    }

    private void cargarCategorias(){
        cbCategorias.removeAllItems();
        for(Categoria c : catSvc.categorias()) cbCategorias.addItem(c);
    }

    private void crear(){
        Categoria cat = (Categoria) cbCategorias.getSelectedItem();
        if(cat == null){
            JOptionPane.showMessageDialog(this,"Seleccione categoría","Validación",JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = JOptionPane.showInputDialog(this,"Nombre subcategoría:");
        if(nombre == null || nombre.isBlank()) return;

        try{
            svc.crear(nombre.trim(), cat.getId());
            cargar();
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargar(){
        Exec.swingAsync(() -> svc.listar(), list -> {
            Object[][] data = new Object[list.size()][3];
            for(int i=0;i<list.size();i++){
                Subcategoria s = list.get(i);
                data[i][0] = s.getId();
                data[i][1] = s.getNombre();
                data[i][2] = s.getCategoriaId();
            }

            tabla.setModel(new javax.swing.table.DefaultTableModel(
                    data,
                    new String[]{"ID","Nombre","CategoriaID"}
            ));
        });
    }
}
