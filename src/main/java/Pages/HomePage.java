package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Base.ElementsInit;
import io.cucumber.java.en.When;

public class HomePage{
	
	private ElementsInit ele;
	
	public HomePage(ElementsInit ele) {
		this.ele = ele;
	}
	
	WebElement searchbox, dis;
	
	@When("User search for a {string} and click add to cart")
	public void userSearchForAAndClickAddToCart(String s2) throws InterruptedException {
		ele.getDriver().findElement(By.xpath("//input[@placeholder='Search books or authors']")).sendKeys(s2);
		ele.getDriver().findElement(By.xpath("//*[@class='mat-option mat-focus-indicator ng-star-inserted']/span")).click();
		ele.getDriver().findElement(By.xpath("//mat-card-content[2]/app-addtocart/button")).click();	
		}

}
