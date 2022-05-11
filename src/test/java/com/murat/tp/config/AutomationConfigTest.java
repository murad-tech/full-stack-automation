package com.murat.tp.config;

import org.aeonbits.owner.Config;
import org.testng.annotations.Test;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;

public class AutomationConfigTest {
    @Test
    public void everyConfigKeyIsDefinedInPropertiesFile() throws Exception {
        Properties defaults = new Properties();
        try (InputStream in = getClass().getResourceAsStream("/config.properties")) {
            assertThat(in).as("config.properties on classpath").isNotNull();
            defaults.load(in);
        }

        List<String> keys = Arrays.stream(AutomationConfig.class.getDeclaredMethods())
                .map(method -> method.getAnnotation(Config.Key.class))
                .filter(key -> key != null)
                .map(Config.Key::value)
                .toList();

        assertThat(keys).isNotEmpty();
        assertThat(defaults.stringPropertyNames()).containsAll(keys);
    }
}
