package base;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.swing.SwingWorker;
import java.util.function.Consumer;

public class Exec {

    private static final ExecutorService IO =
            Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()/2));

    public static void io(Runnable r){
        IO.submit(r);
    }

    public static <T> void swingAsync(Callable<T> task, Consumer<T> ui){
        new SwingWorker<T,Void>(){
            @Override
            protected T doInBackground() throws Exception{
                return task.call();
            }
            @Override
            protected void done(){
                try{ ui.accept(get()); }catch(Exception ignored){}
            }
        }.execute();
    }
}
