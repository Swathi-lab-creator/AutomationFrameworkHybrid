package Utilities;

import Base.ElementsInit;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.function.Function;

public class common {
    private ElementsInit ele;

    public common(ElementsInit ele) {
        this.ele = ele;
    }

    public static void waitForPageLoad(WebDriver ele) {
        Wait<WebDriver> wait = new FluentWait<>(ele)
                .withTimeout(Duration.ofSeconds(30))   // max wait time
                .pollingEvery(Duration.ofSeconds(1))   // check every 2 seconds
                .ignoring(Exception.class);

        wait.until(new Function<WebDriver, Boolean>() {
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .toString().equals("complete");
            }
        });
    }

    public static void waitForElementToDisappear(WebDriver ele, By locator) {
        new FluentWait<>(ele)
                .withTimeout(Duration.ofSeconds(30))   // max wait time
                .pollingEvery(Duration.ofSeconds(1))   // check every 2 seconds
                .ignoring(Exception.class)
                .until(d -> {
                    try {
                        return !d.findElement(locator).isDisplayed();
                    } catch (Exception e) {
                        // If element is not found, treat it as disappeared
                        return true;
                    }
                });
    }
}
