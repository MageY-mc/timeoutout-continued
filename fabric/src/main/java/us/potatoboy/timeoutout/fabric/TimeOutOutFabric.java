package us.potatoboy.timeoutout.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import us.potatoboy.timeoutout.TimeOutOut;

public final class TimeOutOutFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        TimeOutOut.init(FabricLoader.getInstance().getConfigDir());
    }
}
