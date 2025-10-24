package Base;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	public static WebDriver driver;
	public static Properties prop = new Properties();
	public static FileReader fr;
	
	
	public void setUp() throws IOException {
		
		if(driver==null) {
			FileReader fr = new FileReader("C:\\Users\\HP\\eclipse-workspace\\SeleniumDataDriven\\src\\Config\\config.properties");
			prop.load(fr);
		}
		
		if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().create();
//			driver = new ChromeDriver();
			driver.get(prop.getProperty("testurl"));
		}
		else if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			WebDriverManager.firefoxdriver().create();
//			driver = new FirefoxDriver();
			driver.get(prop.getProperty("testurl"));
		}
		
	}
	
	
	public void tearDown() {
		
		driver.close();
		System.out.println("Teardown successful");
	}
	


	

	}


