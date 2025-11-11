package GUI;

import javax.swing.*;
import java.awt.*;

import model.*;
import service.ProductosService;

public class CarritoDialog extends JDialog {

    private final ProductosService pSvc = new ProductosService();
    private final java.util.List<ItemFactura> carrito = new java.util.ArrayList<>();

    private final JTable tabla = new JTable();
    private final JComboBox<Producto> cbProd = new JComboBox<>();
    private final JTextField txtColor = new JTextField(8);
    private final JSpinner spCant = new JSpinner(new SpinnerNumberModel(1,1,9999,1));
    private final JButton btnAdd = new JButton("Agregar");
    private final JButton btnFacturar = new JButton("Facturar");
    private final JButton btnCancelar = new JButton("Cerrar");

    public CarritoDialog(Frame owner){
        super(owner,"Carrito",true);
        setLayout(new BorderLayout());
        setSize(820,520);
        setLocationRelativeTo(owner);

        JPanel north = new JPanel(new FlowLayout(FlowLayout.LEFT));
        north.add(new JLabel("Producto:"));
        north.add(cbProd);
        north.add(new JLabel("Color:"));
        north.add(txtColor);
        north.add(new JLabel("Cant:"));
        north.add(spCant);
        north.add(btnAdd);

        add(north,BorderLayout.NORTH);

        add(new JScrollPane(tabla),BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnFacturar);
        south.add(btnCancelar);
        add(south,BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> agregar());
        btnFacturar.addActionListener(e -> abrirFacturar());
        btnCancelar.addActionListener(e -> dispose());

        cargarProductos();
        render();
    }

    private void cargarProductos(){
        cbProd.removeAllItems();
        for(Producto p: pSvc.listar()) cbProd.addItem(p);
    }

    private void agregar(){
        Producto p = (Producto)cbProd.getSelectedItem();
        if(p == null) return;

        String color = txtColor.getText().trim();
        int cant = (int) spCant.getValue();
        if(cant <= 0) return;

        carrito.add(new ItemFactura(p.getId(), color, cant, p.getPrecio()));
        render();
    }

    private void render(){
        Object[][] data = new Object[carrito.size()][5];

        java.math.BigDecimal total = java.math.BigDecimal.ZERO;

        for(int i=0;i<carrito.size();i++){
            ItemFactura it = carrito.get(i);
            data[i][0] = it.getProductoId();
            data[i][1] = it.getColor();
            data[i][2] = it.getCantidad();
            data[i][3] = it.getPrecio();

            java.math.BigDecimal sub = it.getPrecio().multiply(new java.math.BigDecimal(it.getCantidad()));
            data[i][4] = sub;
            total = total.add(sub);
        }

        tabla.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{"ProductoId","Color","Cant","Precio","Subtotal"}
        ));

        setTitle("Carrito – Total: " + total.toPlainString());
    }

    private void abrirFacturar(){
        new FacturarDialog((Frame)getOwner(), carrito).setVisible(true);
        dispose();
    }
}
