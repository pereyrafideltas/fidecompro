package service;

import model.Producto;
import repo.ProductosRepo;
import errors.ValidationException;
import java.math.BigDecimal;

public class ProductosService {

    private final ProductosRepo repo = new ProductosRepo();

    public java.util.List<Producto> listar(){
        return repo.all();
    }

    public void crear(String nombre, String subId, String color, BigDecimal precio){
        if(nombre == null || nombre.isBlank()){
            throw new ValidationException("Nombre requerido");
        }
        if(subId == null || subId.isBlank()){
            throw new ValidationException("Subcategoría requerida");
        }
        if(precio == null){
            throw new ValidationException("Precio requerido");
        }
        String id = String.valueOf(System.nanoTime());
        repo.add(new Producto(id, nombre.trim(), subId, color, precio));
    }
}
