package Tests;

import org.openqa.selenium.By;

import Base.BaseTest;

public class Prec extends BaseTest {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		


		
		driver.findElement(By.id("login-username")).sendKeys("xyz@gmail.com");
		driver.findElement(By.id("login-password")).sendKeys("Password@123");
		driver.findElement(By.className("Type__TypeElement-goli3j-0 dmuHFl sc-hKwDye eKDPqH"));
		
	}

}
