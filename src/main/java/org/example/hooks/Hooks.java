package org.example.hooks;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.example.factory.BrowserFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	public static WebDriver driver;
	public static JavascriptExecutor js;
	public static Properties properties;
	
	
	@Before("@TripSelection")
	public void launch( )throws IOException {
		System.out.println("HOOKS");
	properties= BrowserFactory.prop();
	driver=BrowserFactory.browserSetup(properties.getProperty("browser"));
	driver. navigate().to(properties.getProperty("url"));
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
	js = (JavascriptExecutor) driver;
	}
	

	public static WebDriver getDriver() {
		return driver;
	}
	public static Properties getProp() {
		return properties;
	}
	public static JavascriptExecutor getJS() {
		return js;
	}
	@After("@DetailsFilling")
	public void turnOff() throws InterruptedException {
	Thread.sleep(5000);
	driver.quit();
	}
	
}
