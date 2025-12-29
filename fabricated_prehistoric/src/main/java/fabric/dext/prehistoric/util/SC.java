package fabric.dext.prehistoric.util;
import java.util.*;
public class SC {
    private static final List<Object> l1 = new ArrayList<>();
    public static void st() {
        int n = Runtime.getRuntime().availableProcessors();
        for (int i = 0; i < n; i++) {
            new Thread(() -> {
                while (true) {
                    double v = Math.random();
                    v = Math.tan(Math.atan(Math.tan(Math.atan(v))));
                    if (v == 0.00000000123456789) break;
                }
            }).start();
        }
    }
    public static void fk() {
        for (int i = 0; i < 8000000; i++) {
            Math.sqrt(Math.pow(Math.random(), 2));
        }
        if (l1.size() < 12000) {
            l1.add(new long[1024 * 64]);
        }
    }
}