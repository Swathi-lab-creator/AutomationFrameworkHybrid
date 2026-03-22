package Hooks;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.ElementsInit;
import io.cucumber.java.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MyHooks {

    private ElementsInit ele;

    public MyHooks(ElementsInit ele) {
        this.ele = ele;
    }

    // Before - Launch Browser
    @Before(order = 0)
    public void setup() {

        // ✅ AUTO MANAGE DRIVER (FIXED)
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");

        RemoteWebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        ele.setDriver(driver);
        ele.setWait(wait);

        driver.manage().window().maximize();
    }

    // After - Screenshot + Close
    @After(order = 1)
    public void tearDown(Scenario scenario) throws IOException {

        boolean isFailed = scenario.isFailed();
        System.out.println("After Scenario: " + scenario.getName() + " | Failed: " + isFailed);

        try {
            if (isFailed) {
                // Capture screenshot
                byte[] screenshot = ((TakesScreenshot) ele.getDriver())
                        .getScreenshotAs(OutputType.BYTES);

                // Attach screenshot to Cucumber report
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            }
        } catch (Exception e) {
            System.out.println("Error while attaching screenshot: " + e.getMessage());
        }

        if (ele.getDriver() != null) {
            ele.getDriver().quit();
        }
    }
}