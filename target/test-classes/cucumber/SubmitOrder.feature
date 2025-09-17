
@tag
Feature: Purchase the order from Ecommerce Website
	I want to use this template for my feature file
	
	Background:
	Given I landed on Ecommerce Page

	@tag2
	Scenario Outline: Positive Test of submitting the order
		Given Logged in with username <name> and password <password>
		When I add product <productName> to cart
		And Checkout <productName> and submit the order
		Then "Thankyou for the order." message is displayed on confirmationPage
		
		Examples: 
			| name                      | password         | productName
			| hemanthrahul@gmail.com    | Hemanth12*       | ZARA COAT 3
			| hemanthm797@gmail.com     | Hemanth12*       | ZARA COAT 3
			
			
	