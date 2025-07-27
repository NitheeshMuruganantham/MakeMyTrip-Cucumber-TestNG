package org.example.base;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.example.factory.BrowserFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
	
	public WebDriver driver;
	public JavascriptExecutor js;
	public Properties properties;
	

	public void launch( )throws IOException {
	properties= BrowserFactory.prop();
	driver=BrowserFactory.browserSetup(properties.getProperty("browser"));
	driver. navigate().to(properties.getProperty("url"));
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
	js = (JavascriptExecutor) driver;
	}
	

	@AfterClass
	public void turnOff() throws InterruptedException {
	Thread.sleep(5000);
	driver.quit();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
