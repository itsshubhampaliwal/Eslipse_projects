package Tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.BaseTest;

public class MyFirstTestCase extends BaseTest {
	
	@Test
	public static void LoginTest()
	{
	
	driver.findElement(By.id("login-username")).sendKeys("xyz@gmail.com");
	driver.findElement(By.id("login-password")).sendKeys("Password@123");
	driver.findElement(By.className("Type__TypeElement-goli3j-0 dmuHFl sc-hKwDye eKDPqH"));
	}

}
