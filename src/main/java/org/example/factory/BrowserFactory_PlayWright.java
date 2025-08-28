package org.example.factory;
import org.apache.commons.io.FileUtils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;



public class BrowserFactory_PlayWright {
	
	public static Playwright playwright;
	 public static Browser browser;
	 public static Page page;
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
	

	
	public static Page browserSetup(String browserName) {
		Page page= null;
		try {
			String browserTitle = browserName;
			playwright = Playwright.create();
			
				 switch (browserTitle.toLowerCase()) {
	              case "chrome":
	                	browser = playwright.chromium().launch(
	                            new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false).setArgs(List.of("--start-maximized")));
	                    break;
	              case "edge":
	                    browser = playwright.chromium().launch(
	                        new BrowserType.LaunchOptions().setChannel("msedge") .setHeadless(false).setArgs(List.of("--start-maximized")));    
	              case "firefox":
	                    browser = playwright.firefox().launch(
	                        new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")));
	                    break;
	              case "webkit": // Closest to Safari
	                    browser = playwright.webkit().launch(
	                        new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")));
	                    break;
	              default:
	                    browser = playwright.chromium().launch(
	                        new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false).setArgs(List.of("--start-maximized")));
	                    break; 	
				 }
			BrowserContext  context = browser.newContext(new Browser.NewContextOptions()
				    .setViewportSize(null));
            page = context.newPage();
            
		}
		 catch (Exception e) {
           System.out.println("Browser setup failed: " + e.getMessage());
           e.printStackTrace();
       }
		return page;
	}

	public static void screenShot(Page page, String name) throws IOException {
		String path =System.getProperty("user.dir")+"src/test/resources/or/example.scrnshots/" + name +".png";
		  page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)));
		
	}
}
	

	


