package org.example.runner;

import org.testng.annotations.Listeners;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@Listeners(org.example.listeners.Listener.class)

@CucumberOptions(
		features = "src\\test\\java\\org\\example\\features\\Booking_selenium.feature",
		glue= {"org.example.stepdefinitions", "org.example.hooks"},
		monochrome = true,
		plugin = {"pretty","html:extreports/cucumberReports.html",}
	
		)

public class RunnerSelenium extends AbstractTestNGCucumberTests {}

