package model;

public class Categoria extends NamedEntity {

    private boolean active = true;

    public Categoria(String id, String nombre){
        super(id, nombre);
    }

    public boolean isActive(){
        return active;
    }

    public void setActive(boolean a){
        this.active = a;
    }

    @Override
    public String toString(){
        return getNombre();
    }
}
