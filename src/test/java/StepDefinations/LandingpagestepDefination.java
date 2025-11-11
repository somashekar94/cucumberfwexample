package StepDefinations;


import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestcontextSetup;

public class LandingpagestepDefination {
	public TestcontextSetup testcontextsetup;

	public LandingpagestepDefination(TestcontextSetup testcontextsetup) {
		
	this.testcontextsetup = testcontextsetup;
	}
	
	
	@Given("User is on Greenkart Landing page")
	public void user_is_on_greenkart_landing_page() {
	
		testcontextsetup.driver = new ChromeDriver();
		testcontextsetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	
	}
	
	
	
	@When("User Searched with the shortname {string} and extract actual name of product")
	public void user_searched_with_the_shortname_and_extract_actual_name_of_product(String shortname) throws InterruptedException {
LandingPage landingpage= testcontextsetup.pageObjectManager.getLandingpage();
landingpage.searchitem(shortname);
	Thread.sleep(2000);
	testcontextsetup.landingpageProductname=landingpage.getProductname().split("-")[0].trim();
		System.out.println(testcontextsetup.landingpageProductname+"is extracted from home page");
		
	}
	

}
