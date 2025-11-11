package repo;

import model.InventoryRecord;

public class InventarioRepo extends CsvRepository<InventoryRecord> {

    public InventarioRepo(){
        super("inventario.csv", "productoId,color,stock");
    }

    @Override
    protected InventoryRecord from(String[] r){
        return new InventoryRecord(r[0], r[1], Integer.parseInt(r[2]));
    }

    @Override
    protected String[] to(InventoryRecord rec){
        return new String[]{
            rec.getProductoId(), rec.getColor(), String.valueOf(rec.getStock())
        };
    }

    public InventoryRecord getBy(String productoId, String color){
        return all().stream()
                .filter(x -> x.getProductoId().equals(productoId)
                        && x.getColor().equalsIgnoreCase(color))
                .findFirst()
                .orElse(null);
    }
}
