package us.potatoboy.timeoutout.neoforge;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import us.potatoboy.timeoutout.TimeOutOut;

@Mod(TimeOutOut.MOD_ID)
public final class TimeOutOutNeoForge {
    public TimeOutOutNeoForge() {
        TimeOutOut.init(FMLPaths.CONFIGDIR.get());
    }
}
