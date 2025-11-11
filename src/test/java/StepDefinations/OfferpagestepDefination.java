package StepDefinations;


import java.awt.geom.GeneralPath;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.LandingPage;
import PageObjects.Offerpage;
import PageObjects.PageObjectManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestcontextSetup;

public class OfferpagestepDefination {
	
	public String offerpageproductname;
	public TestcontextSetup testcontextsetup;
	PageObjectManager pageObjectManager;

	public OfferpagestepDefination(TestcontextSetup testcontextsetup) {
		
	this.testcontextsetup = testcontextsetup;
	}
	
	
	@Then("user search for the {string} shortname in offers page")
	public void user_search_for_the_same_shortname_in_offers_page_to_check_if_product_is_exist(String shortname) throws InterruptedException {
		switchToOfferpage();
		Offerpage offerpage=new Offerpage(testcontextsetup.driver);
		offerpage.searchitem(shortname);
		Thread.sleep(2000);
		offerpageproductname = offerpage.getProductname();
	
	}
	
	public void switchToOfferpage() {
//		if(testcontextsetup.driver.getCurrentUrl().equalsIgnoreCase("https://rahulshettyacademy.com/seleniumPractise/#/"));
//		pageObjectManager = new PageObjectManager(testcontextsetup.driver);
		LandingPage landingPage = testcontextsetup.pageObjectManager.getLandingpage();
//		LandingPage landingpage= new LandingPage(testcontextsetup.driver);
		landingPage.selectTopdeals();
	testcontextsetup.genericUtils.SwitchWindowTochild();
	}
	
	
	@Then("Validate product name in offers page matches with landing page")
	public void product_name_in_offers_page() 
	{
	 Assert.assertEquals(offerpageproductname, testcontextsetup.landingpageProductname);
	}

}
