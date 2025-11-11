package service;

import repo.InventarioRepo;
import model.InventoryRecord;

public class InventarioService {

    private final InventarioRepo repo = new InventarioRepo();

    public java.util.List<InventoryRecord> listar(){
        return repo.all();
    }

    public void ingresar(String productoId, String color, int cantidad){
        InventoryRecord r = repo.getBy(productoId, color);
        if(r == null){
            r = new InventoryRecord(productoId, color, cantidad);
            repo.add(r);
        } else {
            r.setStock(r.getStock() + cantidad);
            repo.add(r);
        }
    }
}
