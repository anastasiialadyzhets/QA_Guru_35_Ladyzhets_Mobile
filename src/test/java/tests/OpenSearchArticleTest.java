package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.$;
import static io.appium.java_client.AppiumBy.*;
import static io.qameta.allure.Allure.step;

public class OpenSearchArticleTest extends TestBase {

    @Test
    void successfulOpenArticleTest() {
        step("Type search", () -> {
            $(accessibilityId("Search Wikipedia")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Appium");
        });
        step("Click first search item", () -> {
            $(id("org.wikipedia.alpha:id/page_list_item_title")).click();
        });
        step("Verify article name", () -> {
            $(className("android.widget.TextView")).getText().equalsIgnoreCase("Appium");
        });
    }
}
