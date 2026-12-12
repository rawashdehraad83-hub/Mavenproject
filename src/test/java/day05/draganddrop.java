package day05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class draganddrop {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();                              //لما استخدم الماوس او كيبورد او دراقن دروب منستخدم كلاس action
		ChromeDriver driver=new ChromeDriver();                               //لما استخدم الاكشن لازم انهيا perfrome()
		driver.manage().window().maximize();
		
		driver.get("https://jqueryui.com/droppable/");
		driver.switchTo().frame(0);
		WebElement drag = driver.findElement(By.id("draggable"));
        WebElement drop = driver.findElement(By.id("droppable"));
        Actions builder=new Actions(driver);
        builder.dragAndDrop(drag, drop).perform();
	}

}
