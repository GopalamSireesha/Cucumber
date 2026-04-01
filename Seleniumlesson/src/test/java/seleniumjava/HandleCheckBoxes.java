package seleniumjava;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//select check box
		WebElement checkbox = driver.findElement(By.xpath("//input[@id='sunday']"));
		
		System.out.println("before selection: "+checkbox.isSelected()); 
		 driver.findElement(By.xpath("//input[@id='sunday']")).click();
		 System.out.println("After selection: "+checkbox.isSelected()); 
		
		 //capturing number of checkboxes
		 List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class = 'form-check-input' and @type='checkbox']"));
		 System.out.println("number of checkboxes: " + checkboxes.size());
		 
//		 //selecting all the check boxes
//		 for(int i = 0; i < checkboxes.size();i++) {
//			 checkboxes.get(i).click();
//		 }
		 //foreach cselect all
		 for(WebElement chk:checkboxes) {
			 chk.click();
		 }
		 //selecting last 4 checkboxes by int 1 = 3 starting
		 for(int i = 3; i < checkboxes.size();i++) {
		 checkboxes.get(i).click();
		 }
		 //first 3 chkboxes should be clicked
		 for(int i = 0; i < 2; i++) {
			 checkboxes.get(i).click();
		 }
		 //select randomly
		 for(int i = 0; i < checkboxes.size(); i++) {
			 if(i ==1 || i == 3) {
			 checkboxes.get(i).click();
			 }
		 }
		 
		 
		 
		 
	}

}
