package org.example.hooks;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.example.factory.BrowserFactory_PlayWright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks_Playwright {
	
	public  Playwright playwright;
	 public  Browser browser;
	 public static Page page;
	public  static  Properties properties;
	
	
	@Before("@Trip-Selection")
	public void launch( )throws IOException {
	System.out.println("HOOKS");
	
	properties= BrowserFactory_PlayWright.prop();
	page=BrowserFactory_PlayWright.browserSetup(properties.getProperty("browser"));
	page. navigate(properties.getProperty("url"));
	//max	
	}
	
	public static Page getPage() {
		return page;
	}
	public static Properties getProp() {
		return properties;
	}
	
	@After("@Details-Filling")
	public void turnOff() throws InterruptedException {
	Thread.sleep(5000);
	page.close();
	BrowserFactory_PlayWright.playwright.close();
	}
	
}
