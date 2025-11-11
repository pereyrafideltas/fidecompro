package repo;

import model.Factura;
import model.ItemFactura;
import base.Csv;
import base.AppConfig;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

public class FacturasRepo {

    private File fileF(){
        return new File(AppConfig.dir(), "facturas.csv");
    }

    private File fileD(){
        return new File(AppConfig.dir(), "factura_detalle.csv");
    }

    public FacturasRepo(){
        try{
            Csv.ensure(fileF(), "id,fecha,total");
            Csv.ensure(fileD(), "facturaId,productoId,color,cantidad,precio");
        }catch(IOException ignored){}
    }

    public List<Factura> all(){
        try{
            List<String[]> r = Csv.read(fileF());
            List<Factura> out = new ArrayList<>();
            for(int i=1; i<r.size(); i++){
                String[] a = r.get(i);
                out.add(new Factura(a[0], a[1], new BigDecimal(a[2]), Collections.emptyList()));
            }
            return out;
        }catch(IOException e){
            return Collections.emptyList();
        }
    }

    public int countToday(String dia){
        int c = 0;
        for(Factura f: all()){
            if(dia.equals(f.getFecha())) c++;
        }
        return c;
    }

    public void save(Factura f){
        try{
            Csv.append(fileF(), new String[]{
                    f.getId(), f.getFecha(), f.getTotal().toPlainString()
            });
            for(ItemFactura it: f.getItems()){
                Csv.append(fileD(), new String[]{
                        f.getId(),
                        it.getProductoId(),
                        it.getColor(),
                        String.valueOf(it.getCantidad()),
                        it.getPrecio().toPlainString()
                });
            }
        }catch(IOException ignored){}
    }
}
