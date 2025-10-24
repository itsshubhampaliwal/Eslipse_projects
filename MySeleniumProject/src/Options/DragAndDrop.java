package Options;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"]")));
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"]")));
		act.dragAndDrop(driver.findElement(By.xpath("//p[text()=\"Drag me to my target\"]")), driver.findElement(By.xpath("//p[text()=\"Drop here\"]"))).build().perform();
		
		driver.switchTo().defaultContent();
		act.moveToElement(driver.findElement(By.xpath("//a[text()=\"Themes\"]"))).doubleClick().build().perform();
		

	}

}
