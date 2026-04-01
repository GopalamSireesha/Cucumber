package seleniumjava;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//find total number of rows in table
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size(); //o/p:7
		//if we have multiple tables this 2nd approach is not accepted
		//returned all tr from all tables in page
		//int rows = driver.findElements(By.tagName("tr")).size();     //o/p:14 all rows returned
		System.out.println(rows);
		
		//WE PREFER XPATH THAN TAGNAME
		//same here as like rows
		int cols = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		//if we use tagname then all elements will be returned in page
		//int cols = driver.findElements(By.tagName("th")).size();
		System.out.println(cols);
		
		//getting specific row and specific col value
		//we use index value 
		/*
		String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(bookname);
		
		for(int r=1;r<=rows;r++) {
			for(int c=1;c<=cols;c++) {
				String value = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(value+"\t");
			}
			System.out.println();
			
		}
		*/
		/*
		//print bookNames whose name is matched with mukes
		for(int r=2; r<=rows; r++) {
			String authorName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			
			if(authorName.equals("Mukesh")) {
				String bookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(bookName+"\t"+authorName);
			}
			//System.out.println(authorName);//to get all the rows in one col
		}
	
	*/
		int total = 0;
		for(int r=2; r<=rows; r++) {
			
			String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total = total+Integer.parseInt(price);
		}
		System.out.println(total);
		
		
	}

}


//
