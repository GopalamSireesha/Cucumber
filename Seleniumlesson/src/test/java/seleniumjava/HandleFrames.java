package seleniumjava;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https:ui.vision/demo/webtest/frames");
		driver.manage().window().maximize();
		
		WebElement Frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		//FRAME1
		driver.switchTo().frame(Frame1);
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("ammubobby");
		
		//we cant switch to frame to frame then we need to go main page and then do actions
		driver.switchTo().defaultContent();
		//FRAME2
		WebElement Frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(Frame2);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("bobby");
		
		driver.switchTo().defaultContent();
		//FRAME3
		WebElement Frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(Frame3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("AMMU");
		
		//switch to inner frame, which is part of FRAME3
		driver.switchTo().frame(0);   //switched to iframe
		driver.findElement(By.xpath("//div[@id='i5']//div[@class='AB7Lab Id5V1']")).click();
		
		
	}

}
