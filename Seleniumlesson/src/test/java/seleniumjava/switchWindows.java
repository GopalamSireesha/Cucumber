package seleniumjava;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class switchWindows {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowIDs = driver.getWindowHandles();
		
		//APPROACH 1 WITH 2 WINDOWS
		//CONVERT SET COLLECTION INTO LIST COLLECTION
		List<String> windowList = new ArrayList(windowIDs);
		//we don't have get methods in SET methods so we converted into list
		String parentID=windowList.get(0);
		String childID=windowList.get(1);
		
		System.out.println("before switching");
		System.out.println(driver.getTitle());


		System.out.println("After  switching");
		driver.switchTo().window(childID);
		System.out.println(driver.getTitle());
		
		//again back to parent
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		
		
		/*APPROACH 2 WITH MULTI WINDOWS
		for(String winId:windowIDs) {
			String title = driver.switchTo().window(winId).getTitle();
			
			if(title.equals("OrangeHRM")) {
				System.out.println(driver.getCurrentUrl());
			} 
			
		}
		*/
		 
		
	}

}
