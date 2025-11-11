package repo;

import model.Producto;

public class ProductosRepo extends CsvRepository<Producto> {

    public ProductosRepo(){
        super("productos.csv", "id,nombre,subcategoriaId,color,precio");
    }

    @Override
    protected Producto from(String[] r){
        return new Producto(r[0], r[1], r[2], r[3], new java.math.BigDecimal(r[4]));
    }

    @Override
    protected String[] to(Producto p){
        return new String[]{
            p.getId(), p.getNombre(), p.getSubcategoriaId(),
            p.getColor(), p.getPrecio().toPlainString()
        };
    }
}
