Feature: Login Functionality

Scenario: Valid Login


When user enters valid username
And user enters valid password
And user clicks submit button
Then user should login successfully

Scenario: Invalid Login

When user enters invalid username
And user enters invalid password
And user clicks submit button
Then error message should display

Scenario: Invalid Username and Valid Password

When user enters invalid username
And user enters valid password
And user clicks submit button
Then username error message should display

Scenario: Valid Username and Invalid Password


When user enters valid username
And user enters invalid password
And user clicks submit button
Then password error message should display