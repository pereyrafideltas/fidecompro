package model;

public class Subcategoria extends NamedEntity {

    private String categoriaId;

    public Subcategoria(String id, String nombre, String categoriaId){
        super(id, nombre);
        this.categoriaId = categoriaId;
    }

    public String getCategoriaId(){
        return categoriaId;
    }

    @Override
    public String toString(){
        return getNombre();
    }
}
