package base;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Csv {

    public static void ensure(File f, String header) throws IOException{
        if(!f.exists()){
            f.getParentFile().mkdirs();
            try(Writer w = writer(f,false)){
                w.write(header + "\n");
            }
        }
    }

    public static List<String[]> read(File f) throws IOException{
        List<String[]> rows = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))){
            String line;
            while((line = br.readLine()) != null){
                rows.add(line.split(",", -1));
            }
        }
        return rows;
    }

    public static void append(File f, String[] cols) throws IOException{
        try(Writer w = writer(f,true)){
            w.write(String.join(",", cols) + "\n");
        }
    }

    private static Writer writer(File f, boolean append) throws IOException{
        return new OutputStreamWriter(new FileOutputStream(f,append), StandardCharsets.UTF_8);
    }
}
