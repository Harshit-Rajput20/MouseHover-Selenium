package com.moursehover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.utility.Helper;
import library.Resuablility;

public class MouseHoverSelenium {
	
	public WebDriver driver;
    @Test
	public void mouse() throws Exception {
		
    driver = Helper.startBrowser("Edge");
    driver.get("https://www.easemytrip.com/");
    Resuablility.ssCaptured(driver,"Launch Application");
    
    Actions action = new Actions(driver);
    action.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']"))).build().perform();
    
    Thread.sleep(5000);
	driver.findElement(By.xpath("//span[normalize-space()='Login & check bookings']")).click();
	Resuablility.ssCaptured(driver,"Login Page");
	driver.quit();
		
	}

}
