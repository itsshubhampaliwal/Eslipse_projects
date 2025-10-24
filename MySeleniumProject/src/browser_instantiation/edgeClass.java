package browser_instantiation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class edgeClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Step 1 :Set the system property with the browser driver name and location of the browser driver in your local system
		  System.setProperty("webdriver.edge.driver", "D:\\Class\\Notes\\Automation\\Selenium\\Edge\\msedgedriver.exe");
		
		//Step 2 : Create the object of WebDriver interface as per the browser needed
		  WebDriver driver=new EdgeDriver();
		
		//Step 3 : Launch the UI
		  driver.get("https://www.youtube.com/");

	}

}
