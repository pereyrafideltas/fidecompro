package GUI;

import javax.swing.*;
import java.awt.*;

import model.*;
import service.FacturacionService;

public class FacturarDialog extends JDialog {

    private final java.util.List<ItemFactura> items;
    private final FacturacionService svc = new FacturacionService();

    public FacturarDialog(Frame owner, java.util.List<ItemFactura> items){
        super(owner,"Facturar",true);
        this.items = new java.util.ArrayList<>(items);
        build();
        pack();
        setLocationRelativeTo(owner);
    }

    private void build(){
        JButton btnOk = new JButton("Confirmar");
        JButton btnCancel = new JButton("Cancelar");

        JTextArea area = new JTextArea(12,50);
        area.setEditable(false);
        area.setText(resumen());

        btnOk.addActionListener(e -> {
            Factura f = svc.facturar(items);
            JOptionPane.showMessageDialog(this, 
                "Factura generada: " + f.getId() + "\nTotal: " + f.getTotal());
            dispose();
        });

        btnCancel.addActionListener(e -> dispose());

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnOk);
        south.add(btnCancel);

        add(new JScrollPane(area), BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);
    }

    private String resumen(){
        StringBuilder sb = new StringBuilder("Detalle de la compra\n\n");
        for(ItemFactura it: items){
            sb.append("- ").append(it.getProductoId())
                    .append(" | ").append(it.getColor())
                    .append(" | x").append(it.getCantidad())
                    .append(" | ¢").append(it.getPrecio())
                    .append("\n");
        }
        return sb.toString();
    }
}
