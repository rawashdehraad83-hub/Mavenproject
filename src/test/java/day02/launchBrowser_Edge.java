package day02;

import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class launchBrowser_Edge {

	public static void main(String[] args) {
		WebDriverManager.edgedriver().setup();
		EdgeDriver driveredge=new EdgeDriver();
		driveredge.get("https://katalon-demo-cura.herokuapp.com/");
	}

}
