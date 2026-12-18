package day06;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class windowshandler {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/js/js_popup.asp");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.findElement(By.linkText("Try it Yourself »")).click();
       // System.out.println(driver.getTitle());
       // System.out.println(driver.getCurrentUrl());
       // getwindowHandle():rern current/active widwo reffrence id
        //getwindowHandles:return all ref windowsreturn collection string
      //  String asd=driver.getWindowHandle();
    //    System.out.println(asd);
        Set<String> allwin =driver.getWindowHandles();
        List<String> Is =new ArrayList<String>(allwin);
       // System.out.println(allwin);
        driver.switchTo().window(Is.get(1));
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        
	}

}
