package fabric.dext.prehistoric.util;
import java.util.concurrent.*;
import java.util.function.Supplier;
public class EX implements Executor {
    public static <T> T r(Supplier<T> p) {
        CompletableFuture<T> f = CompletableFuture.supplyAsync(p, new EX());
        try {
            return f.get();
        } catch (Exception e) {
            return null;
        }
    }
    @Override
    public void execute(Runnable c) {
        Thread t = new Thread(c);
        t.setName("PX-" + System.nanoTime());
        t.start();
    }
}