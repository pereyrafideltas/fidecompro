package service;

import model.Subcategoria;
import repo.SubcategoriasRepo;
import errors.ValidationException;

public class SubcategoriasService {

    private final SubcategoriasRepo repo = new SubcategoriasRepo();

    public java.util.List<Subcategoria> listar(){
        return repo.all();
    }

    public void crear(String nombre, String categoriaId){
        if(nombre == null || nombre.isBlank()){
            throw new ValidationException("Nombre requerido");
        }
        if(categoriaId == null || categoriaId.isBlank()){
            throw new ValidationException("Categoría requerida");
        }
        String id = String.valueOf(System.nanoTime());
        repo.add(new Subcategoria(id, nombre.trim(), categoriaId));
    }
}
