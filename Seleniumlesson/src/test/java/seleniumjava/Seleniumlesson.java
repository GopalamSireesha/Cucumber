package seleniumjava;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Seleniumlesson {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		String actualPageTitle = driver.getTitle();
		String expectedPageTitle = "Selenium";
		if(actualPageTitle.equals(expectedPageTitle))
		{
			System.out.println("Title is correct");
		}
		else
		{
			System.out.print("Title is incorrect");
		}
		
		//to open some(web element) files or elements in the web page
		driver.findElement(By.linkText("Downloads")).click();
		
		//driver.findElement(By.linkText("Documentation")).click();
 
	}

}
