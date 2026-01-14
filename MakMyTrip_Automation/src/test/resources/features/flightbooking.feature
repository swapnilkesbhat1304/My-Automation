Feature: To verify the Make My Trip Flight Booking.

  Scenario: verify the login page with the mobile number.
  Given User hit the URL
  And User open the make my trip
  And User click on the login or create account
  And User can click the Personal account
  When User enter the mobile number          
  Then User can click the continue button
  And User enter the OTP
  And User can click the login button

  Scenario: Verify the One Way Flight Booking
  Given User open the make my trip
  And User click on the Flight option
  And User select the One Way button
  When User enter "Mumbai" in departure city
  And User enter "Delhi" in the arrival city
  And User select the travel date
  And User select the number of Adults
  And User select the travellers class
  And user click on the Apply Button
  And User click on the Search Button
  Then User click the View Prices
  And User click on the Book Now Button
  And User go the Traveller and Details
  When User can select the Adult1
  Then User enter the First Name
  And User enter the Last Name
  And User Select the gender  
  And User enter the Counter Code
  When User click on the Secure My Trip  
  And User clicking the Booking Details Will Be Sent To
  And User select the country code
  And User enter the mobile number
  And User enter the email id
  And User select the State
 And User click on the continue button