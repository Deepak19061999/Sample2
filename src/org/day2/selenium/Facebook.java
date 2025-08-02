package org.day2.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("Deepak roy");
		
		WebElement userpassword = driver.findElement(By.id("pass"));
		userpassword.sendKeys("4567890");
		
		WebElement viewpassword = driver.findElement(By.className("_9lsb"));
		viewpassword.click();
		
		WebElement loginbutton = driver.findElement(By.name("login"));
		loginbutton.click();
		
		
		
		
		
		
	}

}
