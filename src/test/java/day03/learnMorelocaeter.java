package day03;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class learnMorelocaeter {
public static void main(String[] args) {
	
	WebDriverManager.chromedriver().setup();
	  ChromeDriver driver=new ChromeDriver();
	  driver.manage().window().maximize();
	 // driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
	  driver.get("https://katalon-demo-cura.herokuapp.com/");
	 // driver.findElement(By.linkText("info@katalon.com")).click();
	//  driver.findElement(By.partialLinkText("info@katalon")).click();
	  //  هاي بستخدمها لما يكون في ارقام بلينك تكست 
	  driver.findElement(By.id("btn-make-appointment")).click();
	  String title = driver.findElement(By.tagName("h2")).getText();
	 System.out.println(title);
	// driver.close();
	 driver.quit();
	 //ثنتين نفس الاشي
}

}


