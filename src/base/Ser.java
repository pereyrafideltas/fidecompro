package base;

import java.io.*;

public class Ser {

    public static void write(Object o, File f){
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(f))){
            out.writeObject(o);
        } catch(IOException ignored){}
    }

    public static Object read(File f){
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))){
            return in.readObject();
        }catch(Exception e){
            return null;
        }
    }
}
