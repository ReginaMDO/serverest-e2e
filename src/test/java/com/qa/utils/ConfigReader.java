package com.qa.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Logger log = LoggerFactory.getLogger(ConfigReader.class);
    private static final Properties props = new Properties();

    static {
        try (InputStream is = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (is == null) {
                throw new RuntimeException("config.properties não encontrado no classpath");
            }

            props.load(is);
            log.debug("config.properties carregado com sucesso");

        } catch (Exception e) {
            throw new RuntimeException("Falha ao carregar config.properties: " + e.getMessage(), e);
        }
    }

    public static String get(String key) {
        return System.getProperty(key, props.getProperty(key));
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static String getApiBaseUrl() {
        return get("api.base.url");
    }

    public static String getTestPassword() {
        return get("test.password");
    }

    public static int getExplicitTimeout() {
        return Integer.parseInt(get("timeout.explicit"));
    }
}
