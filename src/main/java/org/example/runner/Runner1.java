package org.example.runner;

import org.testng.annotations.Listeners;

import com.google.common.util.concurrent.Service.Listener;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@Listeners(org.example.listeners.Listener.class)

@CucumberOptions(
		features = "src\\test\\java\\org\\example\\features\\Booking.feature",
		// . means for class path and / is for file path
		glue= {"org.example.stepdefinitions", "org.example.hooks"},
		monochrome = true,
		plugin = {"pretty","html:extreports/cucumberReports.html",}
	
		)

public class Runner1 extends AbstractTestNGCucumberTests {}

