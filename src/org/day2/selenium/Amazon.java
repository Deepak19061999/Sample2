package org.day2.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	//till Add to Cart
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		WebElement search = driver.findElement(By.name("field-keywords"));
		search.sendKeys("iphone 15 128+gb");
        
		WebElement submit = driver.findElement(By.id("nav-search-submit-button"));
		submit.click();
		
		WebElement addtocart = driver.findElement(By.name("submit.addToCart"));
		addtocart.click();
		
		
		
		
		
		
		
		
	}

}
