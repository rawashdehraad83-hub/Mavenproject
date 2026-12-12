package day04;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class learnXpath {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
      //driver.findElement(By.xpath("//a[@id='btn-make-appointment']")).click();
      //driver.findElement(By.xpath("//a[text()='Make Appointment']")).click();
	 //driver.findElement(By.xpath("//a[text()='Make Appointment']")).click();
	driver.findElement(By.xpath("//a[contains(text(),'Make')]")).click();
	
	}

}
