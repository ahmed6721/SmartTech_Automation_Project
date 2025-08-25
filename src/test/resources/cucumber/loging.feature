@smoke @regression @Functional

Feature: Login function Test
Background:
Given Open browser
And Go to application login page

@Positive@QB4N-26
Scenario: As a user, login should pass with valid credential
When Put valid user name
And Put valid password
And Click login button
Then Check login status should pass

@Negative@QB4N-27
Scenario: As a user, login should fail with invalid credential
When Put invalid user name
And Put invalid password
And Click login button
Then Check login status should fail

@Negative@QB4N-28
Scenario: As a user, login should fail with null or emptyinvalid credential
When Put null user name
And Put null password
And Click login button
Then Check login status should fail