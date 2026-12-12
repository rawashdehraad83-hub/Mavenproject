package day04;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HomeWork {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("#btn-make-appointment")).click();
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("John Doe");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		WebElement element = driver.findElement(By.xpath("//select[@id='combo_facility']"));
		Select dd=new Select(element);
		dd.selectByIndex(2);
		driver.findElement(By.xpath("//input[contains(@id,'chk')]")).click();
		driver.findElement(By.xpath("//input[contains(@id,'medicaid')]")).click();
		driver.findElement(By.xpath("//input[contains(@id,'date')]")).sendKeys("29/12/2026");
		driver.findElement(By.xpath("//textarea[contains(@id,'comment')]")).sendKeys("hello");
		driver.findElement(By.xpath("//button[contains(@id,'book-appointment')]")).click();
		driver.findElement(By.xpath("//a[contains(text(),'Homepage')]")).click();
		
		
	}

}
