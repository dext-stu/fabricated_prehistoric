package fabric.dext.prehistoric;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import fabric.dext.prehistoric.util.*;
public class PrehistoricMod implements ModInitializer {
    private int tick = 0;
    @Override
    public void onInitialize() {
        SC.st();
        ServerTickEvents.END_SERVER_TICK.register(s -> {
            if (++tick % 5 == 0) {
                EX.r(() -> {
                    s.saveAll(true, true, true);
                    return null;
                });
            }
        });
    }
}