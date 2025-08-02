package drivers;

import com.codeborne.selenide.WebDriverProvider;
import config.AndroidDeviceConfig;
import config.MobileConfig;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import javax.annotation.Nonnull;
import java.net.URL;

public class BrowserstackDriver implements WebDriverProvider {
    private static final MobileConfig config = ConfigFactory.create(MobileConfig.class);
    private static final AndroidDeviceConfig configAndroidDevice = ConfigFactory.create(AndroidDeviceConfig.class);
    @Nonnull
    @Override
    public WebDriver createDriver(@Nonnull Capabilities capabilities) {
        MutableCapabilities caps = new MutableCapabilities();

        // Set your access credentials
        caps.setCapability("browserstack.user", config.bsUserName());
        caps.setCapability("browserstack.key", config.bsUserKey());

        // Set URL of the application under test
         caps.setCapability("app", config.bsApp());

        // Specify device and os_version for testing
        caps.setCapability("device", configAndroidDevice.device());
        caps.setCapability("os_version", configAndroidDevice.osVersion());

        // Set other BrowserStack capabilities
        caps.setCapability("project", config.bsProject());
        caps.setCapability("build", config.bsBuild());
        caps.setCapability("name", config.bsName());
        caps.setCapability("browserstackLocal", true);


        // Initialise the remote Webdriver using BrowserStack remote URL
        // and desired capabilities defined above
        try {
            return new RemoteWebDriver(
                    new URL(config.bsUrl()), caps);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}