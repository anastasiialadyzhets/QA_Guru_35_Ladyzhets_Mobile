package config;
import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:browserstack.properties",
        "system:properties"
})
public interface MobileConfig extends Config {


    @Key("browserstack.user")
    String bsUserName();
    @Key("browserstack.key")
    String bsUserKey();
    @Key("browserstack.url")
    String bsUrl();
    @Key("browserstack.app")
    String bsApp();
    @Key("browserstack.project")
    String bsProject();
    @Key("browserstack.build")
    String bsBuild();
    @Key("browserstack.name")
    String bsName();
    @Key("browserstack.sessionName")
    String bsSessionName();
    @Key("browserstack.attachVideoUrl")
    String attachVideoUrl();
}
