package dev.personal.turnlimit;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

/** config/sodium-turn-limit.properties. Se cambia desde el menu de video o editando el archivo. */
public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("sodium-turn-limit.properties");

    private static long nextCheck;
    private static int maxTurns;

    /** 0 = Aggressive, 1 = Normal, 2 = Conservative, -1 = apagado. */
    public static synchronized int maxTurns() {
        long now = System.nanoTime();
        if (nextCheck == 0 || now - nextCheck >= 0) {
            nextCheck = now + 1_000_000_000L;
            maxTurns = load();
        }
        return maxTurns;
    }

    /** Aplica el valor al momento; save() lo guarda en disco. */
    public static synchronized void setMaxTurns(int value) {
        maxTurns = value;
        nextCheck = System.nanoTime() + 1_000_000_000L;
    }

    public static synchronized void save() {
        try {
            write(maxTurns);
        } catch (IOException e) {
            System.err.println("[sodium-turn-limit] No se pudo guardar la configuracion: " + e);
        }
    }

    private static void write(int value) throws IOException {
        Files.writeString(FILE, "# 0 = Aggressive, 1 = Normal, 2 = Conservative, -1 = apagado\nmaxTurns=" + value + "\n");
    }

    private static int load() {
        try {
            if (Files.notExists(FILE)) {
                write(0);
            }
            Properties properties = new Properties();
            try (Reader reader = Files.newBufferedReader(FILE)) {
                properties.load(reader);
            }
            return Integer.parseInt(properties.getProperty("maxTurns", "0").trim());
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }
}
