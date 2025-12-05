@logout
Feature: logout functionality
Scenario:
user logout of the application
Given user is logged in "amir@email.com" "amir123"
When user logout of the application
Then System goes to HOME page