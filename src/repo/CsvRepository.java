package repo;

import base.Csv;
import base.AppConfig;
import java.io.File;
import java.io.IOException;
import java.util.*;

public abstract class CsvRepository<T> implements Repository<T> {

    private final String fileName;
    private final String header;

    protected CsvRepository(String fileName, String header){
        this.fileName = fileName;
        this.header = header;
        ensure();
    }

    private void ensure(){
        try{
            Csv.ensure(file(), header);
        }catch(IOException ignored){}
    }

    protected File file(){
        return new File(AppConfig.dir(), fileName);
    }

    protected abstract T from(String[] r);

    protected abstract String[] to(T t);

    @Override
    public List<T> all(){
        try{
            List<String[]> rows = Csv.read(file());
            List<T> out = new ArrayList<>();
            for(int i=1; i<rows.size(); i++){
                String[] r = rows.get(i);
                if(r.length > 0) out.add(from(r));
            }
            return out;
        }catch(IOException e){
            return Collections.emptyList();
        }
    }

    @Override
    public void add(T o){
        try{
            Csv.append(file(), to(o));
        }catch(IOException ignored){}
    }
}
