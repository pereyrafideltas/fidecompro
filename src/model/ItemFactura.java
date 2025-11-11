package model;

import java.io.Serializable;
import java.math.BigDecimal;

public class ItemFactura implements Serializable {

    private String productoId;
    private String color;
    private int cantidad;
    private BigDecimal precio;

    public ItemFactura(String productoId, String color, int cantidad, BigDecimal precio){
        this.productoId = productoId;
        this.color = color;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getProductoId(){
        return productoId;
    }

    public String getColor(){
        return color;
    }

    public int getCantidad(){
        return cantidad;
    }

    public BigDecimal getPrecio(){
        return precio;
    }
}
