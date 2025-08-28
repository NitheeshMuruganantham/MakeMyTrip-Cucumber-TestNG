Feature: Booking the train with positive flow

Background: 
    Given Getting drivers Selenium

@TripSelection
  Scenario: Place Selection
	Given User selects the From, To place Selenium
	And User selects the date of Journey with class as well Selenium
	When user clicks the Search Button Selenium
	Then The Train list will be available Selenium


@DetailsFilling
  Scenario: train Selection and passenger details Selenium
	Given User selects the train Selenium
	When user clicks the desired class and enters the passenger details Selenium
	Then proceed to pay will be appeared Selenium
	