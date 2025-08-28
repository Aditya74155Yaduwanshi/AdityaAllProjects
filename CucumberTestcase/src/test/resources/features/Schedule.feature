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




#@tag
#Feature: Title of your feature
  #I want to use this template for my feature file
#
  #@tag1
  #Scenario: Title of your scenario
    #Given I want to write a step with precondition
    #And some other precondition
    #When I complete action
    #And some other action
    #And yet another action
    #Then I validate the outcomes
    #And check more outcomes
#
  #@tag2
  #Scenario Outline: Title of your scenario outline
    #Given I want to write a step with <name>
    #When I check for the <value> in step
    #Then I verify the <status> in step
#
    #Examples: 
      #| name  | value | status  |
      #| name1 |     5 | success |
      #| name2 |     7 | Fail    |

      
   Feature: Schedule functionality
	@tagSchedule1
  Scenario: Verify that users are restricted from approving shifts scheduled for future dates.
    Given user is on login page
    When user enters valid username and password
    Then user clicks on staflexx
    Then user redirect to Schedule page
    #/////////#Then select the employee and future date in a current week
    Then select the desired date in which shift is already created and also published
    Then search for an employee and click for its shift
    Then the promt message is displayed you cannot approve a future date shift.
	

	@tagSchedule2
	  Scenario: Verify that a user cannot be scheduled post their termination date.
	    Given user is on login page
	    When user enters valid username and password
	    Then user clicks on staflexx
	    Then user redirect to Schedule page
	    And select the desired date which is higher than the termination date of an selected employee.
	    Then fill the details and click on save 
	    Then The prompt message is displayed regarding shift not created after termination
	
	@tagSchedule3
	  Scenario: Verify that a user cannot be scheduled prior to their hiring date..
	    Given user is on login page
	    When user enters valid username and password
	    Then user clicks on staflexx
	    Then user redirect to Schedule page
	    And select the desired date which is less than the hiring date of an selected employee.
	    Then The prompt message is displayed regarding shift not created before hiring date 
	
	
	@tagSchedule4
	  Scenario: Verify that overlapping shifts trigger an appropriate error message or validation alert.
	    Given user is on login page
	    When user enters valid username and password
	    Then user clicks on staflexx
	    Then user redirect to Schedule page
	    And select the employee and create a shift for a date in which shift is already created.
	    Then fill the details and click on save 
	    Then the message is displayed that the following employees have an overlapping shift.
	
  @tagSchedule5
    Scenario: Verify that applied leaves for employees are displayed in the schedule grid over the axis of employees name and the date to which leave is applied.
    	Given user is on login page
	    When user enters valid username and password
	    Then user clicks on staflexx
	    Then user redirect to Schedule page 
			Then user select employee and desired date in which he applied the leave and check that the leave status is displaying as expected

  @tagSchedule6
    Scenario: Verify that Bank Holiday for employees are displayed in the schedule grid over the axis of employees name and the date to which there is a bank holiday in the calendar as per the work pattern assigned.
    	Given user is on login page
	    

	    Then user clicks on staflexx
	    Then user redirect to Schedule page 
			Then user select employee and desired date in which there is a bank holiday and verify that status is displaying as expected

	@tagSchedule7
	  Scenario: Verify that scheduled wage cost is displayed accurately in the UI.
	  Given User successfully login into Staflexx with valid access(show wage = ON)
	  And is on Schedule Page.
	  Then User should be able to see shifts of searched employee
	  And the row total should display sum of scheduled wage cost.
	   
	 
	@tagSchedule8
	  Scenario: Verify that approved wage cost is displayed accurately in the UI.
	  Given User successfully login into Staflexx with valid access(show wage = ON)
	  And is on Schedule Page.
	  Then User should be able to see shifts of given employee
	  And the actual row total should display sum of actual wage cost.
	   



















 #@tag2
  #Scenario: Login fails with invalid credentials
    #Given user is on login page
    #When user enters invalid username and password
    #Then error message is displayed
      