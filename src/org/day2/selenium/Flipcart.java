package org.day2.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipcart {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		WebElement findElement = driver.findElement(By.className("_1jKL3b"));
		findElement.click();
		
		WebElement no = driver.findElement(By.className("r4vIwl"));
		no.sendKeys("7845216876");

		WebElement otp = driver.findElement(By.className("QqFHMw"));
		otp.click();
		
		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("iq mobiles");
		
		WebElement clickSearch = driver.findElement(By.className("EwE-Fa"));
		clickSearch.click();
	    
//		WebElement clickfk = driver.findElement(By.className("ngOQ7L"));
//		clickfk.click();
		
//		WebElement cart = driver.findElement(By.className("_9Wy27C"));
//		cart.click();
//		
	//	driver.quit();
		
		
		
		
		
	}
	
	
}
