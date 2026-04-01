package seleniumjava;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//OK ALERT
//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
//		Thread.sleep(5000);
//		Alert myalert=driver.switchTo().alert();
//		myalert.accept();
//		driver.switchTo().alert();
		
		//ALERT CONFIRM
		//OK-ACCEPT() CANCEL-DISMISS()
		//driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		//Thread.sleep(5000);
		//Alert myalert=driver.switchTo().alert();
		//myalert.dismiss();
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Thread.sleep(5000);
		Alert myalert=driver.switchTo().alert();
		System.out.println("text on alert "+myalert.getText());
		myalert.sendKeys("ammubobby");
		myalert.accept();
		
	    String res = driver.findElement(By.xpath("//p[@id = 'result']")).getText();
		if(res.contains("ammubobby")) 
		{
			System.out.println("test passed");
		}
		else
		{
			System.out.println("test failed");
		}
		

	}

}
