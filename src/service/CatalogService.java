package service;

import model.Categoria;
import repo.CategoriasRepo;
import errors.ValidationException;

public class CatalogService {

    private final CategoriasRepo categorias = new CategoriasRepo();

    public java.util.List<Categoria> categorias(){
        return categorias.all();
    }

    public void crearCategoria(String nombre){
        if(nombre == null || nombre.isBlank()){
            throw new ValidationException("Nombre requerido");
        }
        String id = String.valueOf(System.nanoTime());
        categorias.add(new Categoria(id, nombre.trim()));
    }
}
