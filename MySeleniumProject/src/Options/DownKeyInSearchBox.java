package Options;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DownKeyInSearchBox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		Actions Act = act.moveToElement(driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]")));
		
		Act.click().sendKeys("Watches").build().perform();
		Act.click().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
				
				
//		act.moveToElement(driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"))).click().sendKeys("Watches").build().perform();
//		Thread.sleep(3000);
//		
//		act.moveToElement(driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"))).click().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
		

		
		

	}

}
