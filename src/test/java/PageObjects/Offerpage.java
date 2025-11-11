package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Offerpage {
public WebDriver driver;
	
	By Search=By.xpath("//input[@type='search']");
	By ProductName = By.cssSelector("tr td:nth-child(1)");
	
	public Offerpage(WebDriver driver) {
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
	

}
