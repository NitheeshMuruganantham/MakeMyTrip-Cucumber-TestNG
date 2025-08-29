package org.example.stepdefinitions;

import java.io.IOException;
import java.util.Properties;

import org.example.basePage.BasePassengerDetails;
import org.example.basePage.BaseTrainSelection;
import org.example.basePage.BaseTripSelection;
import org.example.hooks.Hooks;
import org.example.pages.PassengerDeatils_PlayWright;
import org.example.pages.PassengerDeatils_Selenium;
import org.example.pages.TrainSelection_PlayWright;
import org.example.pages.TrainSelection_Selenium;
import org.example.pages.TripSelection_PlayWright;
import org.example.pages.TripSelection_Selenium;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import com.microsoft.playwright.Page;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookingSD {
	public Page playwrightDriver;
	public Properties properties;
	public WebDriver seleniumdriver;
	public JavascriptExecutor js;
	BaseTripSelection tripSelection;
	BaseTrainSelection trainSelection;
	BasePassengerDetails passengerDetails;
	 
	@Given("Getting Page")
	public void Getting_page() throws InterruptedException, IOException {
	    // Write code here that turns the phrase above into concrete actions
		properties=Hooks.getProp();
		if (properties.getProperty("AutomationTool").equalsIgnoreCase("Playwright")) {
			System.out.println("BACKGROUND");
			playwrightDriver= Hooks.getPlaywrightDriver();
			tripSelection = new TripSelection_PlayWright(playwrightDriver, properties);
			trainSelection=  new TrainSelection_PlayWright(playwrightDriver, properties );
			passengerDetails = new PassengerDeatils_PlayWright(playwrightDriver, properties);
		}
		else {
			seleniumdriver= Hooks.getSeleniumDriver();
			System.out.println("BACKGROUND");
			properties=Hooks.getProp();
			tripSelection = new TripSelection_Selenium(seleniumdriver, properties);
			trainSelection=  new TrainSelection_Selenium(seleniumdriver, properties );
			passengerDetails = new PassengerDeatils_Selenium(seleniumdriver, properties);
		}
	  
	}
	@Given("User selects the From, To place")
	public void user_selects_the_from_to_place() throws InterruptedException, IOException {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Started");
		tripSelection.fromPlace();
		tripSelection.toPlace();    
	}
	@Given("User selects the date of Journey with class as well")
	public void user_selects_the_date_of_journey_with_class_as_well() {
		tripSelection.calender();
	}
	@When("user clicks the Search Button")
	public void user_clicks_the_search_button() {
		tripSelection.classSelection();	
	}
	@Then("The Train list will be available")
	public void the_train_list_will_be_available() {
		System.out.println("Train Page is Displayed");
	}
	@Given("User selects the train")
	public void user_selects_the_train() throws InterruptedException {
	  
		trainSelection.trainProcess();
	}
	@When("user clicks the desired class and enters the passenger details")
	public void user_clicks_the_desired_class_and_enters_the_passenger_details() {
	    // Write code here that turns the phrase above into concrete actions
		
		passengerDetails.passenger();
	}
	@Then("proceed to pay will be appeared")
	public void proceed_to_pay_will_be_appeared() {
	    // Write code here that turns the phrase above into concrete actions
				System.out.println("proceed to pay Page is Displayed");
	}
	
	
}
