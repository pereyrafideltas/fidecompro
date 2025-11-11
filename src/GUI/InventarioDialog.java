package GUI;

import javax.swing.*;
import java.awt.*;

import service.InventarioService;
import service.ProductosService;
import model.Producto;
import base.Exec;
import model.InventoryRecord;

public class InventarioDialog extends JDialog {

    private final InventarioService svc = new InventarioService();
    private final ProductosService pSvc = new ProductosService();

    private final JTable tabla = new JTable();
    private final JComboBox<Producto> cbProd = new JComboBox<>();
    private final JTextField txtColor = new JTextField(8);
    private final JSpinner spCant = new JSpinner(new SpinnerNumberModel(1,1,999999,1));
    private final JButton btnIngresar = new JButton("Ingresar");
    private final JButton btnRef = new JButton("Refrescar");

    public InventarioDialog(Frame owner){
        super(owner,"Inventario",true);
        setLayout(new BorderLayout());
        setSize(800,470);
        setLocationRelativeTo(owner);

        JPanel north = new JPanel(new FlowLayout(FlowLayout.LEFT));
        north.add(new JLabel("Producto:"));
        north.add(cbProd);
        north.add(new JLabel("Color:"));
        north.add(txtColor);
        north.add(new JLabel("Cant:"));
        north.add(spCant);
        north.add(btnIngresar);

        add(north,BorderLayout.NORTH);
        add(new JScrollPane(tabla),BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnRef);
        add(south,BorderLayout.SOUTH);

        btnIngresar.addActionListener(e -> ingresar());
        btnRef.addActionListener(e -> cargar());

        cargarProductos();
        cargar();
    }

    private void cargarProductos(){
        cbProd.removeAllItems();
        for(Producto p : pSvc.listar()) cbProd.addItem(p);
    }

    private void ingresar(){
        Producto p = (Producto)cbProd.getSelectedItem();
        if(p == null) return;

        String color = txtColor.getText().trim();
        int cant = (int) spCant.getValue();

        svc.ingresar(p.getId(), color, cant);
        cargar();
    }

    private void cargar(){
        Exec.swingAsync(() -> svc.listar(), list -> {
            Object[][] data = new Object[list.size()][3];
            for(int i=0;i<list.size();i++){
                InventoryRecord r = list.get(i);
                data[i][0] = r.getProductoId();
                data[i][1] = r.getColor();
                data[i][2] = r.getStock();
            }

            tabla.setModel(new javax.swing.table.DefaultTableModel(
                    data,
                    new String[]{"ProductoId","Color","Stock"}
            ));
        });
    }
}
