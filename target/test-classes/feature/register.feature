Feature: Register the useer
Scenario: Verify that the home page visible clearly 	
	Given user opens the website "http://automationexercise.com" 	
	Then user is redirect to the home page of title "Automation Exercise"


Scenario: After clicking on the Sugnup/login button user is able to see New user signup page
	Given user opens the website "http://automationexercise.com"
	And  user clicks on the Signin/Login button
	Then "New User Signup!" text is visible
	
	
Scenario:
