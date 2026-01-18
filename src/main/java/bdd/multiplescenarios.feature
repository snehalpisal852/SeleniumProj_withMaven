Feature: To perform multiple scenarios

Background:To automate login form
Given We are on login page
When will enter valid username is username field
And will enter valid password in password field
Then will click on login button

Scenario: To perform mouse hover on every menu options
When we will mouse hover on admin option
And we  will mouse hover on PIM  option
When we will  mouse hover on leave option
And we will mouse hover on Time option
Then we will mouse hover on Recruitment option

Scenario:To add multiple employees in PIM option
When we will navigate to PIM option and click on add button
And we will enter <firstname> in firstname field
When we will enter <middlename> in middlename field
And we will enter <lastname> in lastname field
Then we will click on save button

Examples:
|firstname|middlename|lastname|
|Snehal|Rohit|Jadhav|
|Komal|Vasant|Pisal|
