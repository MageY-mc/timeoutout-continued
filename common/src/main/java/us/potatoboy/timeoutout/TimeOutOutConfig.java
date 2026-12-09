package us.potatoboy.timeoutout;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

public class TimeOutOutConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public int readTimeoutSeconds = 120;
    public long loginTimeoutTicks = 2400;
    public long keepAlivePacketIntervalSeconds = 15;

    public static TimeOutOutConfig loadConfig(File file) {
        TimeOutOutConfig config = null;

        if (file.exists() && file.isFile()) {
            try (
                    FileInputStream fileInputStream = new FileInputStream(file);
                    InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader)
            ) {
                config = GSON.fromJson(bufferedReader, TimeOutOutConfig.class);
            } catch (IOException | JsonParseException e) {
                TimeOutOut.LOGGER.warn("Failed to read timeoutout.json, falling back to defaults", e);
            }
        }

        if (config == null) {
            config = new TimeOutOutConfig();
        }

        config.sanitize();
        config.saveConfig(file);
        return config;
    }

    private void sanitize() {
        if (readTimeoutSeconds < 1) {
            readTimeoutSeconds = 120;
        }
        if (loginTimeoutTicks < 20L) {
            loginTimeoutTicks = 2400L;
        }
        if (keepAlivePacketIntervalSeconds < 1L) {
            keepAlivePacketIntervalSeconds = 15L;
        }
    }

    public void saveConfig(File file) {
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        try (
                FileOutputStream stream = new FileOutputStream(file);
                Writer writer = new OutputStreamWriter(stream, StandardCharsets.UTF_8)
        ) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save timeoutout.json", e);
        }
    }
}
