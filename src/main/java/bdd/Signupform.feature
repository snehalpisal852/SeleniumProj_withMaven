Feature: to test sign up form of facebook


Scenario: To perform smoke testing of sign up form



Given user is on sign up page of facebook
When user will enter firstname in firstname field
And user will enter surname in surname field
When user will select DOB field
And user will select gender option
When user will enter email address in email address field
And user will enter new password in new password field
Then user will click on Signup button