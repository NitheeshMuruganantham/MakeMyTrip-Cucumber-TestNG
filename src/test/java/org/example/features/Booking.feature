Feature: Booking the train with positive flow

Background: 
    Given Getting drivers

@Initial
  Scenario: Place Selection
	Given User selects the From, To place
	And User selects the date of Journey with class as well
	When user clicks the Search Button
	Then The Train list will be available


@Final
  Scenario: train Selection and passenger details
	Given User selects the train
	When user clicks the desired class and enters the passenger details
	Then proceed to pay will be appeared
	