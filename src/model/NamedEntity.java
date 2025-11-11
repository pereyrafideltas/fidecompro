package model;

public abstract class NamedEntity extends AbstractEntity {

    private String nombre;

    protected NamedEntity(String id, String nombre){
        super(id);
        this.nombre = nombre;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String n){
        this.nombre = n;
    }
}
