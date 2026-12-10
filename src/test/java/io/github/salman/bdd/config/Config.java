package io.github.salman.bdd.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

/**
 * Reads config.properties, then lets system properties (-Dkey=value) and
 * environment variables (KEY_NAME) override any value. Precedence: -D > env > file.
 */
public final class Config {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties not found on the classpath");
            }
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read config.properties", e);
        }
    }

    private Config() {
    }

    public static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) {
            return sys;
        }
        String env = System.getenv(key.toUpperCase().replace('.', '_'));
        if (env != null && !env.isBlank()) {
            return env;
        }
        String value = PROPS.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing config key: " + key);
        }
        return value;
    }

    public static boolean getBool(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static Duration seconds(String key) {
        return Duration.ofSeconds(Long.parseLong(get(key)));
    }

    public static String baseUrl() {
        return get("base.url").replaceAll("/$", "");
    }
}
