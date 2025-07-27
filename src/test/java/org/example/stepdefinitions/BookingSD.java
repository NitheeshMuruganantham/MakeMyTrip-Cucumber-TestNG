package org.example.stepdefinitions;

import java.io.IOException;
import java.util.Properties;

import org.example.base.BaseTest;
import org.example.hooks.Hooks;
import org.example.pages.PassengerDeatils;
import org.example.pages.TrainSelection;
import org.example.pages.TripSelection;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookingSD {
	public WebDriver driver;
	public Properties properties;
	public JavascriptExecutor js;
	TripSelection tripSelection;
	TrainSelection trainSelection;
	PassengerDeatils passengerDetails;
	 
		@Given("Getting drivers")
		public void Getting_drivers() throws InterruptedException, IOException {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("BACKGROUND");
			driver= Hooks.getDriver();
			properties=Hooks.getProp();
			js= Hooks.getJS();
		  
		}
	@Given("User selects the From, To place")
	public void user_selects_the_from_to_place() throws InterruptedException, IOException {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Started");
		driver= Hooks.getDriver();
		properties=Hooks.getProp();
		js= Hooks.getJS();
		tripSelection = new TripSelection(driver, properties);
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
	public void user_selects_the_train() {
	  
		trainSelection=  new TrainSelection(driver, properties, js);
		trainSelection.trainProcess();
	}
	@When("user clicks the desired class and enters the passenger details")
	public void user_clicks_the_desired_class_and_enters_the_passenger_details() {
	    // Write code here that turns the phrase above into concrete actions
		passengerDetails = new PassengerDeatils(driver, properties);
		passengerDetails.passenger();
	}
	@Then("proceed to pay will be appeared")
	public void proceed_to_pay_will_be_appeared() {
	    // Write code here that turns the phrase above into concrete actions
				System.out.println("proceed to pay Page is Displayed");
	}
	
	
}
