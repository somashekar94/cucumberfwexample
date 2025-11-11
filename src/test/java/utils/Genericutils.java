package utils;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class Genericutils {
	
	public WebDriver driver;
	
	public Genericutils(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void SwitchWindowTochild() {
		Set<String> s1 = driver.getWindowHandles();
		Iterator<String> i1=s1.iterator();
		String Parentwindow=i1.next();
		String Childwindow = i1.next();
		driver.switchTo().window(Childwindow);
	}

}
