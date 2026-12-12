package day04;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HomeWork1 {
	
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);

		options.setExperimentalOption("prefs", prefs);
		options.addArguments("--disable-notifications");
	WebDriverManager.chromedriver().setup();
	ChromeDriver driver1=new ChromeDriver(options);
driver1.manage().window().maximize();
driver1.get("https://katalon-demo-cura.herokuapp.com/");
driver1.findElement(By.id("btn-make-appointment")).click();
String consol = driver1.findElement(By.tagName("h2")).getText();
System.out.println(consol);
driver1.findElement(By.name("username")).sendKeys("John Doe");
driver1.findElement(By.name("password")).sendKeys("ThisIsNotAPassword");
driver1.findElement(By.id("btn-login")).click();
String consol2 = driver1.findElement(By.tagName("h2")).getText();
System.out.println(consol2);
WebElement element = driver1.findElement(By.id("combo_facility"));
Select dd1=new Select(element);
dd1.selectByVisibleText("Hongkong CURA Healthcare Center");
driver1.findElement(By.id("chk_hospotal_readmission")).click();
driver1.findElement(By.id("radio_program_medicaid")).click();
driver1.findElement(By.id("txt_visit_date")).sendKeys("30/10/2003");

	driver1.findElement(By.id("txt_comment")).sendKeys("Hello");
	driver1.findElement(By.id("btn-book-appointment")).click();
	String consol3 = driver1.findElement(By.className("lead")).getText();
	System.out.println(consol3);
	driver1.findElement(By.partialLinkText("Homepage")).click();
	driver1.close();
	
	
	}

	
}
	


