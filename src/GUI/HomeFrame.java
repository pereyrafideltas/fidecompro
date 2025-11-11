package GUI;

import model.User;
import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    private final User current;

    public HomeFrame(User u){
        this.current = u;
        setTitle("Fidecompro – Home ("+u.getUsername()+")");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000,650);
        setLocationRelativeTo(null);
        setJMenuBar(menu());
        add(center(), BorderLayout.CENTER);
    }

    private JMenuBar menu(){
        JMenuBar mb = new JMenuBar();

        JMenu mCat = new JMenu("Catálogos");
        JMenuItem miCat = new JMenuItem("Categorías");
        miCat.addActionListener(e -> new CategoriasDialog(this).setVisible(true));
        JMenuItem miSub = new JMenuItem("Subcategorías");
        miSub.addActionListener(e -> new SubcategoriasDialog(this).setVisible(true));
        JMenuItem miProd = new JMenuItem("Productos");
        miProd.addActionListener(e -> new ProductosDialog(this).setVisible(true));
        mCat.add(miCat);
        mCat.add(miSub);
        mCat.add(miProd);

        JMenu mInv = new JMenu("Inventario");
        JMenuItem miInv = new JMenuItem("Ingresos");
        miInv.addActionListener(e -> new InventarioDialog(this).setVisible(true));
        mInv.add(miInv);

        JMenu mVentas = new JMenu("Ventas");
        JMenuItem miCarrito = new JMenuItem("Carrito");
        miCarrito.addActionListener(e -> new CarritoDialog(this).setVisible(true));
        mVentas.add(miCarrito);

        JMenu mCfg = new JMenu("Configuración");
        JMenuItem miCfg = new JMenuItem("Ruta CSV...");
        miCfg.addActionListener(e -> new ConfigDialog(this).setVisible(true));
        mCfg.add(miCfg);

        JMenu mArchivo = new JMenu("Archivo");
        JMenuItem miSalir = new JMenuItem("Salir");
        miSalir.addActionListener(e -> System.exit(0));
        mArchivo.add(miSalir);

        mb.add(mArchivo);
        mb.add(mCat);
        mb.add(mInv);
        mb.add(mVentas);
        mb.add(mCfg);

        return mb;
    }

    private JComponent center(){
        JTable t = new JTable(
                new Object[][]{{"Bienvenido","Use el menú para comenzar"}},
                new Object[]{"Mensaje","Detalle"}
        );
        JPopupMenu pop = new JPopupMenu();
        pop.add(new JMenuItem("Copiar"));
        t.setComponentPopupMenu(pop);
        return new JScrollPane(t);
    }
}
