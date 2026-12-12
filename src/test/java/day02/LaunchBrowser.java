package day02;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchBrowser {

	public static void main(String[] args) {
		//بحدد الاليوزر الي بشتغل عليه
		WebDriverManager.chromedriver().setup();
		//classname anynameof=new classnmae();
		//  بعمل اوبجكت من الكلاس الي بدي استخدمه
         ChromeDriver driver=new ChromeDriver();
         //way01
        // driver.get("https://katalon-demo-cura.herokuapp.com/");
         //way02
         driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
        // driver.navigate().back();
       //  driver.navigate().forward();
         driver.findElement(By.id("btn-make-appointment")).click();
         driver.findElement(By.name("username")).sendKeys("John Doe");
         driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
         driver.findElement(By.id("btn-login")).click();
	}

}
