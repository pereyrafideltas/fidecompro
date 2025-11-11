package repo;

import model.Subcategoria;

public class SubcategoriasRepo extends CsvRepository<Subcategoria> {

    public SubcategoriasRepo(){
        super("subcategorias.csv", "id,nombre,categoriaId");
    }

    @Override
    protected Subcategoria from(String[] r){
        return new Subcategoria(r[0], r[1], r[2]);
    }

    @Override
    protected String[] to(Subcategoria s){
        return new String[]{ s.getId(), s.getNombre(), s.getCategoriaId() };
    }
}
