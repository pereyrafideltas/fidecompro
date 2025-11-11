package GUI;

import service.ProductosService;
import service.SubcategoriasService;
import model.Producto;
import model.Subcategoria;
import base.Exec;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class ProductosDialog extends JDialog {

    private final ProductosService svc = new ProductosService();
    private final SubcategoriasService subSvc = new SubcategoriasService();

    private final JTable tabla = new JTable();
    private final JComboBox<Subcategoria> cbSubs = new JComboBox<>();
    private final JButton btnNuevo = new JButton("Nuevo");
    private final JButton btnRefresh = new JButton("Refrescar");
    private final JTextField txtNombre = new JTextField(12);
    private final JTextField txtColor = new JTextField(8);
    private final JSpinner spPrecio = new JSpinner(
            new SpinnerNumberModel(0.00, 0.00, 9999999.00, 50.00)
    );

    public ProductosDialog(Frame owner){
        super(owner,"Productos",true);
        setLayout(new BorderLayout());
        setSize(800,520);
        setLocationRelativeTo(owner);

        JPanel north = new JPanel(new FlowLayout(FlowLayout.LEFT));
        north.add(new JLabel("Subcategoría:"));
        north.add(cbSubs);
        north.add(new JLabel("Nombre:"));
        north.add(txtNombre);
        north.add(new JLabel("Color:"));
        north.add(txtColor);
        north.add(new JLabel("Precio:"));
        north.add(spPrecio);
        north.add(btnNuevo);

        add(north,BorderLayout.NORTH);

        add(new JScrollPane(tabla),BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnRefresh);
        add(south,BorderLayout.SOUTH);

        btnNuevo.addActionListener(e->crear());
        btnRefresh.addActionListener(e->cargar());

        cargarSubs();
        cargar();
    }

    private void cargarSubs(){
        cbSubs.removeAllItems();
        for(Subcategoria s: subSvc.listar()) cbSubs.addItem(s);
    }

    private void crear(){
        Subcategoria s = (Subcategoria)cbSubs.getSelectedItem();
        if(s == null){
            JOptionPane.showMessageDialog(this,"Seleccione subcategoría");
            return;
        }

        String nombre = txtNombre.getText().trim();
        String color = txtColor.getText().trim();
        BigDecimal precio = new BigDecimal(spPrecio.getValue().toString());

        try{
            svc.crear(nombre, s.getId(), color, precio);
            cargar();
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void cargar(){
        Exec.swingAsync(() -> svc.listar(), list -> {
            Object[][] data = new Object[list.size()][5];

            for(int i=0;i<list.size();i++){
                Producto p = list.get(i);
                data[i][0] = p.getId();
                data[i][1] = p.getNombre();
                data[i][2] = p.getSubcategoriaId();
                data[i][3] = p.getColor();
                data[i][4] = p.getPrecio();
            }

            tabla.setModel(new javax.swing.table.DefaultTableModel(
                    data,
                    new String[]{"ID","Nombre","SubcategoriaId","Color","Precio"}
            ));
        });
    }
}
