package org.example.hooks;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.example.factory.BrowserFactory;
import org.example.factory.BrowserFactory_PlayWright;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	public  Playwright playwright;
	 public  Browser browser;
	 public static Page playwrightDriver;
	public  static  Properties properties;
	public static WebDriver seleniumDriver;
	public static JavascriptExecutor js;
	
	@Before("@Trip-Selection")
	public void launch( )throws IOException {
	System.out.println("HOOKS");
	properties= BrowserFactory.prop();
	if (properties.getProperty("AutomationTool").equalsIgnoreCase("Playwright")) {
		properties= BrowserFactory_PlayWright.prop();
		playwrightDriver=BrowserFactory_PlayWright.browserSetup(properties.getProperty("browser"));
		playwrightDriver. navigate(properties.getProperty("url"));
	}else {
		seleniumDriver=BrowserFactory.browserSetup(properties.getProperty("browser"));
		seleniumDriver. navigate().to(properties.getProperty("url"));
		seleniumDriver.manage().window().maximize();
		seleniumDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		js = (JavascriptExecutor) seleniumDriver;
	}
	}
	public static WebDriver getSeleniumDriver() {
		return seleniumDriver;
	}
	public static Page getPlaywrightDriver() {
		
		return playwrightDriver;
		
	}
	public static Properties getProp() {
		return properties;
	}
	
	public static JavascriptExecutor getJS() {
		return js;
	}
	
	@After("@Details-Filling")
	public void turnOff() throws InterruptedException {
	Thread.sleep(5000);
	
	if (properties.getProperty("AutomationTool").equalsIgnoreCase("Playwright")) {
	playwrightDriver.close();
	BrowserFactory_PlayWright.playwright.close();
	}
	else {
	seleniumDriver.quit();
	}
	
	}
	
}
