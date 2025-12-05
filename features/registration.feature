@registration
Feature: Registration functionality
Background: 
Given user is on the registration page

Scenario Outline: user register with valid credientials
When user register with valid "<gender>" "<fname>" "<lname>" "<email>" "<password>"
Then System goes to the confirmation page

Examples:
|gender |fname  |lname  |email            |password    | 
|male   |fname1 |lname1 |email1@email.com |password123 | 
|female |fname2 |lname2 |email2@email.com |password123 | 

Scenario Outline: user register with invalid credientials
When user register with invalid "<gender>" "<fname>" "<lname>" "<email>" "<password>"
Then System displays error message
Examples:
|gender |fname  |lname  |email            |password    | 
|male   |fname1 |lname1 |email1@email.com |password123 | 
|female |fname2 |lname2 |email2@email.com |password123 | 