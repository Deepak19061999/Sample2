package org.day2.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chess {
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.chess.com/");
		
		WebElement findElement = driver.findElement(By.className("index-guest-button-title"));
		findElement.click();
		
		WebElement guest = driver.findElement(By.id("guest-button"));
		guest.click();
		
		
		
		
	}

}
