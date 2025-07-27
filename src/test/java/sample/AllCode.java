package sample;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class AllCode {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();
driver. navigate().to("https://www.makemytrip.com/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
JavascriptExecutor js = (JavascriptExecutor) driver;

//closing the ALERT of the opening page
driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
//clicking the train icon
driver.findElement(By.xpath("//span[text()='Trains']/parent::a[contains(@href,'railways')]")).click();
//Click on the from place and enter the inputs
driver.findElement(By.cssSelector("#fromCity")).click();
//entering the from place
driver.findElement(By.xpath("//*[@id='fromCity']/ancestor::div[contains(@class,'selectRailCity')]//div[@role='combobox']//input[@type='text']")).sendKeys("TPJ");
Thread.sleep(2000);
//entering the from place
List<WebElement> fromSearch = driver.findElements(By.xpath("//*[@id='fromCity']/ancestor::div[contains(@class,'selectRailCity')]//ul/li"));
for(WebElement from: fromSearch) {
	System.out.println(from.getText());
	if (from.getText().contains("Tiruchirappalli")) {
		from.click();
		break;
	}
}

//entering the to place
driver.findElement(By.xpath("//*[@id='toCity']/ancestor::div[contains(@class,'selectRailCity')]//div[@role='combobox']//input[@type='text']")).sendKeys("TBM");
Thread.sleep(2000);
//entering the to place
List<WebElement> toSearch = driver.findElements(By.xpath("//*[@id='toCity']/ancestor::div[contains(@class,'selectRailCity')]//ul/li"));
for(WebElement to: toSearch) {
	System.out.println(to.getText());
	if (to.getText().contains("Tambaram Railway Station")) {
		to.click();
		break;
	}
}
//selecting the date
while (true){
	WebElement firstMonth= driver.findElement(By.xpath("(//div[@class='DayPicker-Months']//div[@class='DayPicker-Caption'])[1]"));
	WebElement secMonth= driver.findElement(By.xpath("(//div[@class='DayPicker-Months']//div[@class='DayPicker-Caption'])[2]"));
	WebElement nextMonth= driver.findElement(By.xpath("//span[@aria-label='Next Month']"));
	if (firstMonth.getText().equals("September 2025")) {
		List<WebElement> firstMonthDates= firstMonth.findElements(By.xpath(".//following-sibling::div[@class='DayPicker-Body']/div/div"));
		for(WebElement date: firstMonthDates) {
			if(date.getText().contains("10")) {
				date.click();
				break;
			}
		}	break;
	}else if (secMonth.getText().equals("September 2025")) {
			List<WebElement> secMonthDates= secMonth.findElements(By.xpath(".//following-sibling::div[@class='DayPicker-Body']/div/div"));
			for(WebElement date: secMonthDates) {
				if(date.getText().contains("10")) {
					date.click();
					break;
		}	
	}	break;
	}
	else {
		nextMonth.click();
	}
}
	//selecting the class
	driver.findElement(By.xpath("//li[text()='Sleeper Class']")).click();
	//Clicking on the search Button
	driver.findElement(By.xpath("//a[text()='Search']")).click();
	//sort by train name
	driver.findElement(By.xpath("//p[text()='Train Name']")).click();
	//taking train list
	List<WebElement> trainLists= driver.findElements(By.xpath("//*[@aria-label='Train Listings']/div"));
	for(WebElement train: trainLists) {
		if(train.getText().contains("Maq Chennai Exp")) {
			js.executeScript("arguments[0].scrollIntoView(true);", train);
			//selecting sleeper in selected trajn
			train.findElement(By.xpath(".//div[@class='Cards_cardContainer__GnUL3 ']/div[1]")).click();
			break;
		}
	}
	
	//Click on Add passenger
	driver.findElement(By.xpath("//span[text()='Add Traveller']/parent::a")).click();
	//js.executeScript("arguments[0].scrollIntoView(true);", train);
	//Entering the Name
	driver.findElement(By.xpath("//label[text()='Name']/following-sibling::input")).sendKeys("MNitheesh");
	//Entering the Age
	driver.findElement(By.xpath("//label[text()='Age (in years)']/following-sibling::input")).sendKeys("26");
	//Selecting the gender
	driver.findElement(By.xpath("//label[text()=' Gender ']/following-sibling::div")).click();
	List<WebElement> genders= driver.findElements(By.xpath("//label[text()=' Gender ']/following-sibling::div//ul/li/span"));
	for(WebElement gender: genders) {
		if(gender.getText().equalsIgnoreCase("Male")){
			gender.click();
		}
	}
	//click on Add 
	driver.findElement(By.xpath("//button[text()='Add']")).click();



	}

}
