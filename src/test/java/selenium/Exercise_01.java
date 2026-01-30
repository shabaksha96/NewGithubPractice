package selenium;

import java.io.File;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import com.github.javafaker.Faker;



public class Exercise_01 {

	public static void main(String[] args) {
		ChromeOptions opt =new ChromeOptions();
		//opt.addArguments("--headless=new");
		opt. setExperimentalOption("excludeSwitches" , new String[] {"enable-automation"});
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		/*String main_page =driver.getWindowHandle();
		Actions actions = new Actions(driver);
		driver.findElement(By.xpath("//input[@class='wikipedia-search-input']")).sendKeys("Selenium");
		driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();
		
		List<WebElement> links =driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']"));
		System.out.println(links.size());
		
		for(WebElement link : links) 
		{
		    link.click();
		    driver.switchTo().window(main_page);
		}
		
		List<WebElement> links = driver.findElements(By.xpath("//input[@class='form-check-input' and @type= 'checkbox']"));
		
		for(WebElement link: links)
		{
			link.click();
		}
		
		List<WebElement> new_links = driver.findElements(By.xpath("//a[@target='_blank']"));
		
		
		
		
		
		for(int i=2; i<new_links.size();i++)
		{
			new_links.get(i).click();
		}
		
		
		Set<String> lists =driver.getWindowHandles();   //3
		List<String> windowList = new ArrayList<>(lists);  //3
		
		for(int x=0; x<windowList.size();x++)
		{
			driver.switchTo().window(windowList.get(x));
			String title=driver.getTitle();
			if(title.equals("merrymoonmary Stock Image and Video Portfolio - iStock"))
			{
				driver.close();
			}
		}*/
		Actions act = new Actions(driver);
		WebElement box1 =driver.findElement(By.xpath("//input[@id='input1']"));
		box1.sendKeys("Selenium");
		act.keyDown(Keys.COMMAND).sendKeys("a").sendKeys("c").keyUp(Keys.COMMAND).perform();
		WebElement box2 =driver.findElement(By.xpath("//input[@id='input2']"));
		box2.click();
		act.keyDown(Keys.COMMAND).sendKeys("v").keyUp(Keys.COMMAND).perform();
		WebElement box3 =driver.findElement(By.xpath("//input[@id='input3']"));
		box3.sendKeys("Cell");
		Action box_ex =act.keyDown(Keys.SPACE).keyUp(Keys.SPACE).sendKeys("phone").keyDown(Keys.COMMAND).sendKeys("a").keyUp(Keys.COMMAND).keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).sendKeys("NEW_Text").build();
		box1.click();
		box_ex.perform();
		
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.manage().window().maximize();
		driver.get("https://www.globalapptesting.com/blog/how-to-write-manual-test-cases-for-api-testing");
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File img = ts.getScreenshotAs(OutputType.FILE);
		System.out.println("name is: "+img);
		String path = System.getProperty("user.dir")+"/ScreenShot/fullpage.png";
		File location = new File(path);
		
		img.renameTo(location);
		System.out.println("SS added");
		
		Faker random = new Faker();
		String ran =random.name().firstName();
		WebElement ele = driver.findElement(By.cssSelector("span#hs_cos_wrapper_name"));
		File imgg =ele.getScreenshotAs(OutputType.FILE);
		String path2 = System.getProperty("user.dir")+"/ScreenShot/"+ran+".png";
		File location1 = new File(path2);
		imgg.renameTo(location1);
		
		driver.quit();
		}

}
