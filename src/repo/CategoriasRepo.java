package repo;

import model.Categoria;

public class CategoriasRepo extends CsvRepository<Categoria> {

    public CategoriasRepo(){
        super("categorias.csv", "id,nombre,active");
    }

    @Override
    protected Categoria from(String[] r){
        return new Categoria(r[0], r[1]);
    }

    @Override
    protected String[] to(Categoria c){
        return new String[]{ c.getId(), c.getNombre(), "true" };
    }
}
