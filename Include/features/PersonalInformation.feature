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
Feature: Check Out: Personal Information
  I want to fill in my information

  @tag1
  Scenario Outline: Valid Personal Information
    Given The Swag Labs URL
    When I Input <Username> and <Password> in the fields
    And I click login button
    Then The burger menu will be displayed
    Then I click addtocart button
    Then I click shopping cart icon
    Then I click check out button
    When I Input <Fname> <Lname> and <ZipCode>
    Then I click continue button

   Examples: 
      | Username 	 				| Password 					|	|Fname 	 				| Lname					|ZipCode	|
      | standard_user		 	| secret_sauce			| |DG		 					| Zakie					| 12440		|
    
    
   @tag2
  Scenario Outline: Invalid Personal Information
    Given The Swag Labs URL
    When I Input <Username> and <Password> in the fields
    And I click login button
    Then The burger menu will be displayed
    Then I click addtocart button
    Then I click shopping cart icon
    Then I click check out button
    When I Input <Fname> <Lname> and <ZipCode>
    Then I click continue button
    Then A <WarningMSG> will appear

   Examples: 
      | Username 	 				| Password 					|	|Fname 	 				| Lname					|ZipCode	||WarningMSG											|
      | standard_user		 	| secret_sauce			|	|								|								|					||Error: First Name is required		|
      | standard_user		 	| secret_sauce			|	| 		 					| Zakie					| 12440		||Error: First Name is required		|
      | standard_user		 	| secret_sauce			|	|DG		 					| 							| 12440		||Error: Last Name is required		|
      | standard_user		 	| secret_sauce			| |DG		 					| Zakie					| 				||Error: Postal Code is required	|
      | standard_user		 	| secret_sauce			| |DG		 					| 							| 				||Error: Last Name is required		|  
      | standard_user		 	| secret_sauce			|	|			 					| Zakie					| 				||Error: First Name is required		|
      | standard_user		 	| secret_sauce			|	|			 					| 							|12440 		||Error: First Name is required		| 