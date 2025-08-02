package org.day2.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ceipal {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://portal.procurewise.com/vmsweb/login/weblogin");
		
		WebElement emailid = driver.findElement(By.id("pwusername"));
		emailid.sendKeys("vigneshvaran@gmail.com");
		
		WebElement password = driver.findElement(By.id("pwpassword"));
		password.sendKeys("Vignesh@100");
		
		WebElement eyeicon = driver.findElement(By.className("fa"));
		eyeicon.click();
		
		WebElement login = driver.findElement(By.id("signInId"));
		login.click();
		
	//	driver.quit();
		
		
		
		
		
		
	}
	
	
}
