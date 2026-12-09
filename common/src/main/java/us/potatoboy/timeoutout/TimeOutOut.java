package us.potatoboy.timeoutout;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Path;

public final class TimeOutOut {
    public static final String MOD_ID = "timeoutout";
    public static final Logger LOGGER = LoggerFactory.getLogger("TimeOutOut");

    private static volatile TimeOutOutConfig config = new TimeOutOutConfig();

    private TimeOutOut() {
    }

    public static void init(Path configDir) {
        File file = configDir.resolve("timeoutout.json").toFile();
        config = TimeOutOutConfig.loadConfig(file);
        LOGGER.info(
                "TimeOutOut loaded config: readTimeoutSeconds={}, loginTimeoutTicks={}, keepAlivePacketIntervalSeconds={}",
                config.readTimeoutSeconds,
                config.loginTimeoutTicks,
                config.keepAlivePacketIntervalSeconds
        );
    }

    public static TimeOutOutConfig getConfig() {
        return config;
    }
}
