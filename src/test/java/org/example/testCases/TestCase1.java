package org.example.testCases;


import org.example.base.BaseTest;
import org.example.listeners.RetryAnalyser;
import org.example.pages.PassengerDeatils;
import org.example.pages.TrainSelection;
import org.example.pages.TripSelection;

import org.testng.annotations.Test;

public class TestCase1 extends BaseTest {
	
	@Test(priority =1 ,retryAnalyzer = RetryAnalyser.class)
	public void firstPage() throws InterruptedException {
		//Trip selection page handling
		TripSelection tripSelection = new TripSelection(driver, properties);
		tripSelection.fromPlace();
		tripSelection.toPlace();
		tripSelection.calender();
		tripSelection.classSelection();	
	}
	@Test(priority =2, dependsOnMethods = "firstPage",retryAnalyzer = RetryAnalyser.class)
	public void trainChhosing() {
		//Bus selection page handling
				TrainSelection trainSelection=  new TrainSelection(driver, properties, js);
				trainSelection.trainProcess();
	}
	@Test(priority =3, dependsOnMethods = "trainChhosing",retryAnalyzer = RetryAnalyser.class)
	public void deatilsFilling() {
		//Passenger Details Entering 	
				PassengerDeatils passengerDetails = new PassengerDeatils(driver, properties);
				passengerDetails.passenger();
	}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


