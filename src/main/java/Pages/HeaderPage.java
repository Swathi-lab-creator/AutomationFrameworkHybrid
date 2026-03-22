package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Base.ElementsInit;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HeaderPage {
	
	private ElementsInit ele;
	
	public HeaderPage(ElementsInit ele) {
		this.ele=ele;
	}
	
	WebElement loginlnk;
	int bcartvalue = 0;
	int acartvalue = 0;
	
	@Given ("User clicks the login link")
	public void clickLoginButton() {
		loginlnk = ele.getDriver().findElement(By.xpath("//div[3]/button[2]"));
		loginlnk.click();
	}
	
	@Then("Login should be successfull")
	public void loginShouldBeSuccessfull() {
		ele.getWait().until(d -> (ele.getDriver().findElement(By.xpath("//button[@class='mat-focus-indicator mat-menu-trigger mat-button mat-button-base ng-star-inserted']/span[@class='mat-button-wrapper']"))).isDisplayed());
		Assert.assertTrue(ele.getDriver().findElement(By.xpath("//*[contains(text(),' Pushpalatha R ')]")).getText().contains(" Pushpalatha R "));
	}
	
	@When("user finds the existing cart value")
	public void findBeforeCartValue() {
		bcartvalue = Integer.parseInt(ele.getDriver().findElement(By.xpath("//*[@id='mat-badge-content-0']")).getText());
	}
	
	@Then("The cart badge should get updated")
	public void theCartBadgeShouldGetUpdated() throws InterruptedException {
		Thread.sleep(500);
		acartvalue = Integer.parseInt(ele.getDriver().findElement(By.xpath("//*[@id='mat-badge-content-0']")).getText());
		Assert.assertEquals(acartvalue>bcartvalue, true);
	}
}
