package PageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	public LandingPage landingpage;
	public WebDriver driver;
	private Offerpage offerspage;
	
	public PageObjectManager(WebDriver driver) {
		this.driver = driver;
	}
	
	
	public LandingPage getLandingpage() {
		
		LandingPage landingpage = new LandingPage(driver);
		return landingpage;
	}
	
	public Offerpage Offerspage() {
		offerspage = new Offerpage(driver);
		return offerspage;
	}

}
