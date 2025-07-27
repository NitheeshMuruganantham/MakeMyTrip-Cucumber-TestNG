package org.example.factory;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {
	
	public WebDriver driver;
	public  static Properties properties;
	
	
	public static Properties prop() throws IOException {
	try {
        FileInputStream devStream = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/org/example/properties/config.properties");
        properties = new Properties();
        properties.load(devStream);
    } catch (IOException e) {
        e.printStackTrace();
    }
    return properties;
	}
	
	public static WebDriver browserSetup(String browserName) {
        WebDriver driver= null;

        try {
            String browser = browserName;
            if (browser.equalsIgnoreCase("chrome")) {
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
            } else if (browser.equalsIgnoreCase("edge")) {
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
            } 
        } catch (Exception e) {
            System.out.println("Browser setup failed: " + e.getMessage());
            e.printStackTrace();
        }

        return driver;
    }
	public static void screenShot(WebDriver driver, String name) throws IOException {
		String path =System.getProperty("user.dir")+"src/test/resources/or/example.scrnshots/" + name +".png";
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		  FileUtils.copyFile(src, new File(path));
		
	}
}
	

	


