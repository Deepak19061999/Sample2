package org.day2.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Youtube {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.youtube.com/");
		
		WebElement search = driver.findElement(By.name("search_query"));
        search.sendKeys("GTA 6 Trailer");
        
        WebElement enterSearch = driver.findElement(By.className("ytSearchboxComponentSearchButton"));
        enterSearch.click();
        
   //   driver.quit();
		
		
	}
	
}
