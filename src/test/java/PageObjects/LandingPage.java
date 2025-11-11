package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	public WebDriver driver;
	
	By Search=By.xpath("//input[@type='search']");
	By ProductName = By.cssSelector("h4.product-name");
	By TopDeals = By.cssSelector("Top Deals");
	
	public LandingPage(WebDriver driver) {
		this.driver=driver;
	}
	
	
	public void searchitem(String name) {
		driver.findElement(Search).sendKeys(name);
	}

	
	public void getsearchtext() {
		driver.findElement(Search).getText();
	}
	
	
	public String getProductname() {
		return driver.findElement(ProductName).getText();
	}
	
	public void selectTopdeals() {
		driver.findElement(TopDeals).click();
	}
}
