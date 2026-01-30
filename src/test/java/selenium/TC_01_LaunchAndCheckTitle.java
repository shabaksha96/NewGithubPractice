package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_01_LaunchAndCheckTitle {

	public static void main(String[] args){
		String exp_title = "Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com";
		ChromeDriver drivers = new ChromeDriver();
		drivers.manage().window().maximize();
		drivers.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		drivers.get("https://www.flipkart.com");
		String act_title = drivers.getTitle();
		if(act_title.equals(exp_title))
		{
			System.out.println("Test pass");
		}
		else
		{
			System.out.println("Test fail");
		}
		drivers.findElement(By.xpath("//span[text()='Mobiles & Tablets']")).click();
		String new_title = drivers.getTitle();
		if(new_title.equals("Mobile Phones Online at Best Prices in India"))
		{
			System.out.println("Success boy");
		}
		WebElement prop = drivers.findElement(By.xpath("//h1[text()='Mobile Phones' and @class='MNRBKg']"));
		System.out.println("Mobile Phone title is displayed?: "+prop.isDisplayed());
		System.out.println(drivers.getCurrentUrl());
		System.out.println(drivers.getPageSource());
		System.out.println(drivers.getWindowHandle());
		drivers.quit();
		
	}
}
