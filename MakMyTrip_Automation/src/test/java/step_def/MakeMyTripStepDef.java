package step_def;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import driversetup.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.HomePage;

public class MakeMyTripStepDef  extends DriverFactory{
	//private WebDriver driver;
	private HomePage homepage;
	SoftAssert softAssert = new SoftAssert();
	
//	@Given("User open the browser")
	//public void openbrowser() {
		// driver = new ChromeDriver();
		//driver.manage().window().maximize();
		//homepage = new HomePage(driver, softAssert);
		
	//}             //login page
	
	@Given("User hit the URL")
	public void openapplication() {
		driver.get("https://www.makemytrip.com/");
	}
	
	@Given("User open the make my trip")
	public void verify_the_page() {
		String title = driver.getTitle();
		System.out.println("page title is: " + title);
		softAssert.assertTrue(title.contains("MakeMyTrip"),"page title mismatch");
	}
	
	@Given("User click on the login or create account")
	public void cretae_account() {
		homepage.clickonloginbutton("Login");
	}
	
	@Given("User can click the Personal account")
	public void personal_account() {
		homepage.selectaccount("Personal");
	}
	
	@When("User enter the mobile number")
	public void mobile_number() {
		homepage.clickmobilenumber("7666336397");
	}
	
	@Then("User can click the continue button")
	public void continue_button() {
		homepage.clickbutton1("Cotinue");
	}
	
	@Then("User enter the OTP")
	public void OTP() {
		homepage.clickOTP(null);//OTP is enter the manually
	}
	
	@Then("User can click the login button")
	public void Login_Button() {
		homepage.clickbutton2("Login");
	}
	
	
	              //flight booking
	@Given("User click on the Flight option")
	public void Flight_Booking() {
		homepage.clickflightmanu("Flight");
	}
	
	@Given("User select the One Way button")
	public void One_Way() {
		homepage.selectonewaytrip("OneWay");
	}
	
	@When("User enter {string} in departure city")
	public void Departure_City(String city) {
		homepage.clickfromcity(city);
		homepage.selectfromcity(city);
	}
	
	@When("User enter {string} in the arrival city")
	public void Arrival_City(String City) {
		homepage.clicktocity(City);
		homepage.selecttocity(City);
	}
	
	@When("User select the travel date")
	public void Travel_Date() {
		homepage.clickdeparture("Departure");
		homepage.selectdate("2026-01-13");
	}
	
	@When("User select the number of Adults")
	public void Adults() {
		homepage.clickTravellersAndClass("Travellers");
		homepage.selectadults("1");
	}
	
	@When("User select the travellers class")
	public void Select_class() {
		homepage.chooseclass("First Class");
	}
	
	@When("user click on the Apply Button")
	public void Apply_Button() {
		homepage.clickthebutton("Apply");
	}
	
	@When("User click on the Search Button")
	public void Search_Button() {
		homepage.clicksearchbutton("Search");
	}
           //booking
	@Then("User click the View Prices")
	public void Prices() {
		homepage.clickviewpricesbutton("View Prices");
	}
	        
	@Then("User click on the Book Now Button")
	public void Book_Now() {
		homepage.booknow("Book");
	}
	
	@When("User can select the Adult1")
	public void Select_The_Adult1() {
		homepage.selectadult("Adult1");
	}
	
	@Then("User enter the First Name")
	public void First_Name() {
		homepage.clickname1("swapnil");
	}
	
	@Then("User enter the Last Name")
	public void Last_Name() {
		homepage.clickname2("Kesbhat");
	}
	
	@Then("User Select the gender")
	public void Gender() {
		homepage.selectgender("Gender");
	}
	
	@Then("User enter the Counter Code")
	public void Counter_Code() {
		homepage.countrycode("91");
	}
	
	//@When ("User enter the mobile number")
	//public void mobile_number1() {
		//homepage.entermoblienumber(null);
	//}
	
	@When("User enter the email id")
	public void Email_id() {
		homepage.enteremail("email");
	}
	
	@When("User click on the Secure My Trip")
	public void Secure_My_Trip() {
		homepage.Securemytrip("Yes");
	}
	
	@When("User clicking the Booking Details Will Be Sent To")
	public void Booking_Details() {
	System.out.println("Booking details confirmation step executed");
	}
	
	

}
