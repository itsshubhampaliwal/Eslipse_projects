package Options;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class MyntraActionsOFMouseKeyboard {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		
        System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(option);
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		// Mover hover at Web Element profile 
		act.moveToElement(driver.findElement(By.xpath("//span[text()=\"Profile\"]"))).build().perform();
		Thread.sleep(5000);
		
		// Mouse Hover at Web Element Beauty and double click on it
		act.moveToElement(driver.findElement(By.xpath("//a[@style=\"border-bottom-color:#0db7af;\"]"))).doubleClick().build().perform();
		Thread.sleep(5000);
			
		// Mouse hover at Web element search and search for WATCHES in Upper case 
		act.moveToElement(driver.findElement(By.xpath("//input[@class=\"desktop-searchBar\"]"))).click().keyDown(Keys.SHIFT).sendKeys("watches").build().perform();
		Thread.sleep(3000);
				
		//selecting "watches for men" from Auto Suggestive drop down
		List<WebElement> list = driver.findElements(By.xpath("//ul[@class=\"desktop-group\"]/li"));
	
		int count=list.size();
		for(int i=0; i<count; i++) 
		{
			String Text = list.get(i).getText();
			System.out.println(Text);
			
			if ( Text.equalsIgnoreCase("watches for men")) {
				list.get(i).click();
				break;
			}
		}
		System.out.println("The No. of option availabale in Dropdown are:" +count);
		
		// Mover hover at Web Element profile and right click on it
		act.moveToElement(driver.findElement(By.xpath("//span[text()=\"Profile\"]"))).contextClick().build().perform();

	}

}
