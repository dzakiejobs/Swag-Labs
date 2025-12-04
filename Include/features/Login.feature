#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
@tag
Feature: Login Swag Labs
I want to Log In Swag Labs

  @tag1
  Scenario Outline: User Success Login 
    Given The Swag Labs URL
    When I Input <Username> and <Password> in the fields
    And I click login button
    Then The burger menu will be displayed

    Examples: 
      | Username 	 				| Password 					|
      | standard_user		 	| secret_sauce			| 		 				

      
   @tag2
  Scenario Outline: User Failed to Login
 		Given The Swag Labs URL
 		When I Input <Username> and <Password> in the fields
    And I click login button
    Then The <WarningMessage> will appear
    
    Examples: 
      | Username 	 				| Password 					||WarningMessage 	 																														|
      |										|										||Epic sadface: Username is required																					| 
      | standard_user		 	| 									||Epic sadface: Password is required																					|  
      | 								 	| secret_sauce			||Epic sadface: Username is required																					|  
      | ffff		 					| ffff							||Epic sadface: Username and password do not match any user in this service		| 
      | locked_out_user		| secret_sauce			||Epic sadface: Sorry, this user has been locked out.													|
      
    
