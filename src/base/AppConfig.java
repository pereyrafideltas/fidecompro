package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class AppConfig {

    private static final String FILE = System.getProperty("user.home") 
            + File.separator + ".fidecompro.properties";

    private static final String KEY_DIR = "csv.dir";

    private static String dir;

    public static void load(){
        Properties p = new Properties();
        try(FileInputStream in = new FileInputStream(FILE)){
            p.load(in);
            dir = p.getProperty(KEY_DIR, defaultFolder());
        } catch(IOException e){
            dir = defaultFolder();
            save();
        }
        try{
            Files.createDirectories(Path.of(dir));
        }catch(IOException ignored){}
    }

    public static void save(){
        Properties p = new Properties();
        p.setProperty(KEY_DIR, dir != null ? dir : defaultFolder());
        try(FileOutputStream out = new FileOutputStream(FILE)){
            p.store(out, "Fidecompro");
        }catch(IOException ignored){}
    }

    private static String defaultFolder(){
        return System.getProperty("user.home") + File.separator + "FidecomproData";
    }

    public static String dir(){
        if(dir == null) load();
        return dir;
    }

    public static void dir(String d){
        dir = d;
        save();
        try{
            Files.createDirectories(Path.of(dir));
        }catch(IOException ignored){}
    }
}
