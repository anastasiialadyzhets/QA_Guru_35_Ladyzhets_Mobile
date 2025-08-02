package config;
import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:androidDevice.properties",
        "system:properties"
})

public interface AndroidDeviceConfig extends Config {
    @Key("device")
    String device();
    @Key("os_version")
    String osVersion();
}
