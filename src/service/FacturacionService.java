package service;

import repo.FacturasRepo;
import model.*;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class FacturacionService {

    private final FacturasRepo repo = new FacturasRepo();

    private String hoy(){
        return new SimpleDateFormat("ddMMyyyy").format(new Date());
    }

    private String nextId(){
        String day = hoy();
        int n = repo.countToday(day) + 1;
        return String.format("FAC%03d%s", n, day);
    }

    public Factura facturar(List<ItemFactura> items){
        BigDecimal total = items.stream()
                .map(it -> it.getPrecio().multiply(new BigDecimal(it.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Factura f = new Factura(nextId(), hoy(), total, new java.util.ArrayList<>(items));
        repo.save(f);
        return f;
    }
}
