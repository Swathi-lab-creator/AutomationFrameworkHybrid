package Pages;

import Utilities.*;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.testng.Assert;

import Base.ElementsInit;

public class LoginPage {

    private ElementsInit ele;

    public LoginPage(ElementsInit ele) {
        this.ele = ele;
    }

    @Given("User navigates to the {string} env of bookcart website")
    public void userLoginToTheEnvOfBookcartWebsite(String env) throws InterruptedException {
        String envirnment = utilities.getConfig(env);
        if (envirnment.equals("QA")) {
            ele.getDriver().get("https://bookcart.azurewebsites.net/login");
        } else if (envirnment.equals("QA3")) {
            ele.getDriver().get("https://bookcart.azurewebsites.net/login");
        }
        Assert.assertEquals((ele.getDriver().findElement(By.xpath(utilities.getLocator("bookcart_website.loginPage.title"))).getText()).trim(), "Book Cart");
        common.waitForPageLoad(ele.getDriver());
    }

    @Given("user logins using the {string}")
    public void userLoginsUsingThe(String userName) {
        ele.getDriver().findElement(By.xpath(utilities.getLocator("bookcart_website.loginPage.userName"))).sendKeys(userName);
        ele.getDriver().findElement(By.xpath(utilities.getLocator("bookcart_website.loginPage.password"))).sendKeys(utilities.getConfig("password"));
        ele.getDriver().findElement(By.xpath(utilities.getLocator("bookcart_website.loginPage.loginBtn"))).click();
        common.waitForElementToDisappear(ele.getDriver(), By.xpath(utilities.getLocator("bookcart_website.loginPage.loginBtn")));
        common.waitForPageLoad(ele.getDriver());
    }
}