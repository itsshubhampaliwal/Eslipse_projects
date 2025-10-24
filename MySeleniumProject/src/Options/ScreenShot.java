package Options;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShot {

	public static void main(String[] args) throws IOException {
		
		
		System.setProperty("webdriver.chrome.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Crome\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();
		

		
		// Save Title of Web Page as String
		String Title = driver.getTitle();
		System.out.println(Title);
		
		//Step1 Takes ScreenShot
	
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		File screenshotfile = new File("C:\\Users\\HP\\Desktop\\SeleniumScreenShot\\"+ Title +".png");
		
//		FileUtils.copyFile(src, screenshotfile);
		
		
		if(screenshotfile.exists())
		{
			System.out.println("Screenshot exists");
			screenshotfile.delete();
		    System.out.println("Old [" + screenshotfile + "] deleted");
		    FileUtils.copyFile(src, screenshotfile);
		    System.out.println("[" + screenshotfile + " ]copied in directory");
		}
		    else
		    {
		    	System.out.println("Screenshot doesn't exists");
		    	FileUtils.copyFile(src, screenshotfile);
		    	System.out.println("[" + screenshotfile + " ] copied");
		    }
		

	}

}
