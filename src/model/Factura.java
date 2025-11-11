package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

public class Factura implements Serializable {

    private String id;
    private String fecha;
    private BigDecimal total;
    private List<ItemFactura> items;

    public Factura(String id, String fecha, BigDecimal total, List<ItemFactura> items){
        this.id = id;
        this.fecha = fecha;
        this.total = total;
        this.items = items;
    }

    public String getId(){
        return id;
    }

    public String getFecha(){
        return fecha;
    }

    public BigDecimal getTotal(){
        return total;
    }

    public List<ItemFactura> getItems(){
        return items;
    }
}
