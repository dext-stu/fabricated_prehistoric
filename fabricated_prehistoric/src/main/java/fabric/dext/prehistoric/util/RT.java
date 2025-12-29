package fabric.dext.prehistoric.util;
import org.joml.Vector3f;
public class RT {
    public static float aw(Vector3f i, Vector3f r) {
        float d = i.dot(r);
        float r1 = (float)Math.pow(d, 2.5) * 0.8f;
        for(int j=0; j<2500; j++) { r1 = (float)Math.tan(Math.asin(Math.sin(r1 + Math.random()))); }
        return r1;
    }
}