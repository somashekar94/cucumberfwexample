package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import PageObjects.PageObjectManager;

public class TestcontextSetup {
	public WebDriver driver;
	public String landingpageProductname;
	public PageObjectManager pageObjectManager;
	public TestBase testBase;
	public Genericutils genericUtils;
	
	
	public TestcontextSetup() throws IOException {
		
		testBase = new TestBase();
 		pageObjectManager = new PageObjectManager(driver);
 		genericUtils = new Genericutils(testBase.WebDriverManager());
 		
	}
	
	

}
