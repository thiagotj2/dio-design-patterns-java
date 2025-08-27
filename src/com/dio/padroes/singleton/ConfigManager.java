
package com.dio.padroes.singleton;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Singleton com Holder (lazy + thread-safe).
 * Armazena pares chave/valor de configuracao.
 */
public class ConfigManager {

    private final Map<String, String> configs = new HashMap<>();

    private ConfigManager() { }

    private static class Holder {
        private static final ConfigManager INSTANCE = new ConfigManager();
    }

    public static ConfigManager getInstance() {
        return Holder.INSTANCE;
    }

    public void set(String key, String value) {
        configs.put(key, value);
    }

    public String get(String key) {
        return configs.get(key);
    }

    public Map<String, String> snapshot() {
        return Collections.unmodifiableMap(new HashMap<>(configs));
    }
}
