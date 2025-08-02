package org.day2.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Instagram {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.instagram.com/");
		
		WebElement userName = driver.findElement(By.className("_aa4b"));
		userName.sendKeys("Deepak Roy");
		
		
		

		WebElement login = driver.findElement(By.className("x9f619"));
		login.click();
		
		
		
		
	}
	
	
}
