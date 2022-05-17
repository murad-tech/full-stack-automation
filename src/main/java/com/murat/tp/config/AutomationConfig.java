package com.murat.tp.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.ConfigFactory;

@Config.Sources({"system:properties", "system:env", "classpath:config.properties"})
@Config.LoadPolicy(Config.LoadType.MERGE)
public interface AutomationConfig extends Config {
    @Key("base.url")
    String baseUrl();

    @Key("api.url")
    String apiUrl();

    @Key("browser")
    String browser();

    @Key("remote.url")
    String remoteUrl();

    @Key("timeouts.implicit")
    int implicitTimeoutSeconds();

    @Key("timeouts.explicit")
    int explicitTimeoutSeconds();

    @Key("timeouts.page-load")
    int pageLoadTimeoutSeconds();

    static AutomationConfig create() {
        return ConfigFactory.create(AutomationConfig.class);
    }
}
