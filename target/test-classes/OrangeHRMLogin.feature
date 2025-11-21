@Smoke @Functional @Regression
Feature: Login functionality testing
Description: Login should successful with valid credential
Background: 
Given Open the browser
And Pass the URL
@Positive @PO-3
Scenario: As a OrangeHRm user,I want to login with valid credential,
so that  I can use the website sucessfully
When Enter the username in the username field 
And Enter the password in the password field 
And Click on login button
Then validate that login is successful
 @Negative @PO-9
Scenario: As a OrangeHRm user,I want to login with invalid credential,
so that  I can see the error  message
When Enter the invalid username in the username field 
And Enter the invalid password in the password field 
And Click on login button
Then validate that login is failed
 @Negative @PO-4
Scenario: As a OrangeHRm user,I want to login with invalid username and valid password,
so that  I can see the error  message
When Enter the invalid username in the username field 
And Enter the valid password in the password field 
And Click on login button
Then validate that login is failed
@Negative @PO-5
Scenario: As a OrangeHRm user,I want to login with valid username and invalid password,
so that  I can see the error  message
When Enter the valid username in the username field 
And Enter the invalid password in the password field 
And Click on login button
Then validate that login is failed
  @Negative @PO-7
Scenario: As a OrangeHRm user,I want to login with null username and valid password,
so that  I can see the error  message
When Enter the null username in the username field 
And Enter the valid password in the password field 
And Click on login button
Then validate that login is failed
 @Negative @PO-8
Scenario: As a OrangeHRm user,I want to login with valid username and null password,
so that  I can see the error  message
When Enter the valid username in the username field 
And Enter the null password in the password field 
And Click on login button
Then validate that login is failed
 @Negative @PO-9
Scenario: As a OrangeHRm user,I want to login with null username and null password,
so that  I can see the error  message
When Enter the null username in the username field 
And Enter the null password in the password field
And Click on login button
Then validate that login is failed



 