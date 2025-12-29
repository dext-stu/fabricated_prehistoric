package fabric.dext.prehistoric.mixin;
import fabric.dext.prehistoric.util.SC;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.server.MinecraftServer")
public class G0 {
    @Inject(method = "tick", at = @At("HEAD"))
    private void sd(CallbackInfo ci) {
        SC.fk();
    }
}