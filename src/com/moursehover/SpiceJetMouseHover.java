package com.moursehover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.utility.Helper;

import library.Resuablility;

public class SpiceJetMouseHover {
	
	public WebDriver driver;
	@Test
	public void mouse() throws Exception {
		
    driver = Helper.startBrowser("Edge");
    driver.get("https://www.ixigo.com/offers/spicejet-flight-offers?utm_source=bing&utm_medium=paid_search_bing&utm_campaign=DSA_Generic_Flight_bing&msclkid=ecc1f76f0ac81d1257719e3ef612abd7&utm_term=flight&utm_content=Ad%20group%202");
    Resuablility.ssCaptured(driver,"Launch Application Spice Jet");
    
    Actions action = new Actions(driver);
    action.moveToElement(driver.findElement(By.xpath("//div[@class='flex gap-5 items-center cursor-pointer relative']"))).build().perform();
    
    Thread.sleep(5000);
	driver.findElement(By.xpath("//p[normalize-space()='Book Visa']")).click();
	Thread.sleep(5000);
	Resuablility.ssCaptured(driver,"Login Page Spice Jet");
	driver.quit();
		
	}

}
