package model;

import java.math.BigDecimal;

public class Producto extends NamedEntity {

    private String subcategoriaId;
    private String color;
    private BigDecimal precio;

    public Producto(String id, String nombre, String subId, String color, BigDecimal precio){
        super(id, nombre);
        this.subcategoriaId = subId;
        this.color = color;
        this.precio = precio;
    }

    public String getSubcategoriaId(){
        return subcategoriaId;
    }

    public String getColor(){
        return color;
    }

    public BigDecimal getPrecio(){
        return precio;
    }

    @Override
    public String toString(){
        return getNombre();
    }
}
