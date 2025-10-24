package Base;

import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchGoogle {

	public static void main(String[] args) {
		
		 
		  WebDriver driver = WebDriverManager.chromedriver().create();
		
		  driver.get("https://reqres.in/");

	}

}
