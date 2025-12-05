@login
Feature: Login functionality

Background: 
Given user is on the login page

Scenario Outline: user login with valid credientials
When user login with valid "<email>" and "<password>"
Then System goes to the HOME page

Examples:
 	|email            |password    | 
	|email1@email.com |password123 | 


Scenario Outline: user login with invalid credientials
When user login with invalid "<email>" and "<password>"
Then System displays invalid credientials

Examples:
 	|email            |password    | 
	|email1@email.com |password123 | 
 