package model;

import java.io.Serializable;

public class InventoryRecord implements Serializable {

    private String productoId;
    private String color;
    private int stock;

    public InventoryRecord(String productoId, String color, int stock){
        this.productoId = productoId;
        this.color = color;
        this.stock = stock;
    }

    public String getProductoId(){
        return productoId;
    }

    public String getColor(){
        return color;
    }

    public int getStock(){
        return stock;
    }

    public void setStock(int s){
        this.stock = s;
    }
}
