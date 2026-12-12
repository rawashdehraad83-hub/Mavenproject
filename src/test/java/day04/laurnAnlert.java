package day04;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class laurnAnlert {

	public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Alerts.html");
	driver.manage().window().maximize();
	WebDriverWait wait=new WebDriverWait(
			driver,Duration.ofSeconds(10)
			);
/*	wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[contains(@onclick,'alertbox')]")
        )).click();
	
	String String = driver.switchTo().alert().getText();
	System.out.println(String);
	driver.switchTo().alert().accept();
	wait.until(ExpectedConditions.elementToBeClickable(
            By.partialLinkText("Alert with OK & Cancel")
        )).click();
	wait.until(ExpectedConditions.elementToBeClickable(By.id("CancelTab"))).click();
	String text = driver.switchTo().alert().getText();
	System.out.println(text);
	driver.switchTo().alert().accept();*/
	wait.until(ExpectedConditions.elementToBeClickable(
            By.partialLinkText("Alert with Textbox")
        )).click();
	wait.until(ExpectedConditions.elementToBeClickable(By.id("Textbox"))).click();
driver.switchTo().alert().sendKeys("twest");
driver.switchTo().alert().dismiss();
	}

}
