package TestNGLessons;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasicTest {
	ChromeDriver driver;
	
	@BeforeClass
	 public void setupbrowser() {
		 System.out.println("this is before class");
		  WebDriverManager.chromedriver().setup();
		  driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://demoblaze.com/");
	 }


	@AfterClass
	public void AfterClass()
	{
		driver.close();
		 System.out.println("this is after");
	}
	

	@BeforeMethod
	public void BeforeMethod()
	{
		 System.out.println("this is after method");
	}
	
	@AfterMethod
	public void AfteMethod()
	{
		 System.out.println("this is after method");
	}
	
  @Test(priority = 1)
  public void validatePageTitle() {
	  
	  String actualTitle = driver.getTitle();
	  String expectedTitle = "STORE";
	  Assert.assertEquals(actualTitle, expectedTitle);
  }

   @Test(priority = 2)
	public void isSignupLinkPresent() {
	    
		boolean isSignup=driver.findElement(By.linkText("Sign up")).isDisplayed();
		boolean isSignUpExp  = true;
		Assert.assertEquals(isSignup, isSignUpExp);
	
	}
	
}
	
