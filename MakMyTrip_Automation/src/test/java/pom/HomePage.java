package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class HomePage {
	
	                  //login page//
	@FindBy (xpath = "// div[@class=\"makeFlex column flexOne whiteText latoBold\"]")//click the search barr
	private WebElement LoginOrCreateAccount ;//
	
	@FindBy (xpath = "//li[@data-acctype='personal']")
	private WebElement PersonalAccount;//
	
	@FindBy (xpath = "//i[@data-cy='MobileCodeDropDown_60']")
	private WebElement DorpwDownButton;//
	
	@FindBy (id = "enterCountry")
	private WebElement Country;//
	
	@FindBy (xpath = "//span[@class='flag__sprite offset flag-in']")
	private WebElement SelectCountry;//
	
	@FindBy (xpath = "//input[@placeholder='Enter Mobile Number']")
	private WebElement MobileNumber;//
	
	@FindBy (xpath = "//span[text()='Continue']")
	private WebElement ContinueButton;//
	
	@FindBy (id = "otp")
	private WebElement OTP;//
	
	@FindBy (xpath = "//button[@data-cy='login']")
	private WebElement LoginButton1;//
	
	                //flight//
	
	@FindBy (xpath = "//li[@data-cy='menu_Flights']")
	private WebElement Flight1;//
	
	@FindBy (xpath = "//li[@data-cy='oneWayTrip']")
	private WebElement OneWayTrip;//
	
	@FindBy (xpath = "//label[@for='fromCity']")
	private WebElement FromCity;//
	
	@FindBy (xpath = "(//li[@aria-selected='false'])[1]")
	private WebElement ClickFromCity;//
	
	@FindBy (xpath = "//label[@for='toCity']")
	private WebElement ToCity;//
	
	@FindBy (xpath = "(//li[@role='option'])[1]")
	private WebElement ClickToCity;//
	
	@FindBy (xpath = "//label[@for='departure']")
	private WebElement Departure;//
	
	@FindBy (xpath = "//div[@aria-label='Tue Jan 13 2026']")
	private WebElement Date;//
	
	@FindBy (xpath = "// label[@for='travellers']")
	private WebElement TravellersAndClass;//
	
	@FindBy (xpath = "//li[@data-cy='adults-1']")
	private WebElement Adulta;//
	
	@FindBy (xpath = "//li[contains(text() , 'First Class' )]")
	private WebElement ChooseTravelClass;//
	
	@FindBy (xpath = " //button[contains(text() , 'APPLY' )]")
	private WebElement ApplyButton;//
	
	@FindBy (xpath = " //a[contains(text() , 'Search' )]")
	private WebElement SearchButton;//
	
	            //booking//
	
	@FindBy (xpath = "	//button[@fdprocessedid='w5ri5m']")
	private WebElement ViewPrices;//
	
	@FindBy (xpath = "(//p[@class='fontSize12 capText'])[2]")
	private WebElement  SelectPrice;//
	
	@FindBy (xpath = "//button[@fdprocessedid='tmayij']")
	private WebElement BookNow;//
		
	@FindBy(xpath = "(//label[@class='radioboxContainer '])[1]")
	private WebElement  Securemytrip;
	
                    //passenger details//

	
	@FindBy (xpath = "//div[@class='adultList ']")
	private WebElement AdultList;
	
	@FindBy (xpath = "//input[@placeholder='First & Middle Name']")
	private WebElement FirstName;
	
	@FindBy (xpath = "//input[@placeholder='Last Name']")
	private WebElement LastName;
	
	@FindBy (xpath = "//input[@value='MALE']")
	private WebElement Gender;
	
	@FindBy (xpath = "(//div[@class='dropdown__indicators css-1wy0on6'])[2]")
	private WebElement CountryCode;
	
	@FindBy (xpath = "(//input[@placeholder='Mobile No'])")//
	private WebElement MobileNumber1;
	
	@FindBy (xpath = "(//input[@placeholder='Email'])")//
	private WebElement Email1;
	
	@FindBy (xpath = "(// button[@type='button'])[7]")
	private WebElement ContinueButton1;
	
	@FindBy (xpath = "//button[text()='CONFIRM']")
	private WebElement ConfirmButton;
	
	@FindBy (xpath = "//div[@id='BLR$BOM$2026-01-08 06:30$AI-2402_17B']")
	private WebElement Seats;
	
	@FindBy (xpath = "(//button[@type='button'])[5]")
	private WebElement ContinueButton2;
	
	
	
	//@FindBy (xpath = "(//div[@class='selectItem relative '])[1]")
	//private WebElement CountryCode;
	
	private WebDriver driver;
	private WebDriverWait wait;
	private Actions act;
	private Actions actions;
	private SoftAssert softAssert;
	
	public HomePage(WebDriver driver, SoftAssert softAssert)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.actions = new Actions(driver);
		this.softAssert = softAssert;
		PageFactory.initElements(driver, this);
	}
	

	public void clickonloginbutton(String Login) {//
        wait.until(ExpectedConditions.elementToBeClickable(LoginOrCreateAccount));
		this.LoginOrCreateAccount.click();
		softAssert.assertTrue(LoginOrCreateAccount.isDisplayed(), "Login button not visible after click");
	}
	
	public void selectaccount(String Account) {
		this.PersonalAccount.click();
		softAssert.assertTrue(PersonalAccount.isDisplayed(),"Personal account option not visible");
	}
	
	public void clickbutton(String DropButton) {
		this.DorpwDownButton.click();
	}
	
	public void country(String Country) {
		this.Country.click();
		this.Country.sendKeys("india");
	}
	
	public void select(String Country) {
        wait.until(ExpectedConditions.elementToBeClickable(SelectCountry));
		this.SelectCountry.click();
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].value=arguments[1];", MobileNumber, MobileNumber);
		
	}
	
	public void clickmobilenumber(String number) {
        wait.until(ExpectedConditions.elementToBeClickable(MobileNumber));
		this.MobileNumber.click();
	}
	
	public void clickbutton1(String Button) {
        wait.until(ExpectedConditions.elementToBeClickable(ContinueButton));
		this.ContinueButton.click();
	}
	
	public void clickOTP(String OTP1) {
        wait.until(ExpectedConditions.elementToBeClickable(OTP));//
		this.OTP.click();
		System.out.println("enter the manual OTP");
	}
	public void clickbutton2(String LoginButton) {
        wait.until(ExpectedConditions.elementToBeClickable(LoginButton1));//
		this.LoginButton1.click();
	}
	
	public void clickflightmanu(String Flight) {
        wait.until(ExpectedConditions.elementToBeClickable(Flight1));
		this.Flight1.click();
	}
	
	public void selectonewaytrip(String string) {
		if(OneWayTrip.isSelected()) {
			OneWayTrip.click();
		}
	}
	
	public void clickfromcity(String city) {
        wait.until(ExpectedConditions.elementToBeClickable(FromCity));
		this.FromCity.click();
		this.FromCity.sendKeys(city);
		softAssert.assertEquals(FromCity.getAttribute("value"), city, "From city mismatch");
	}
	
	public void selectfromcity(String FromCity) {
        wait.until(ExpectedConditions.elementToBeClickable(ClickFromCity));
		this.ClickFromCity.click();
	}
	
	public void clicktocity(String city1) {
        wait.until(ExpectedConditions.elementToBeClickable(ToCity));
		this.ToCity.click();
		this.ToCity.sendKeys(city1);
		softAssert.assertEquals(ToCity.getAttribute("value"), city1, "To city mismatch");

	}
	
	public void selecttocity(String ToCity) {
        wait.until(ExpectedConditions.elementToBeClickable(ClickToCity));
		this.ClickToCity.click();
	}
	
	public void clickdeparture(String departure) {
        wait.until(ExpectedConditions.elementToBeClickable(Departure));
		this.Departure.click();//to click the departure only
	}
	
	public void selectdate(String date) {
        wait.until(ExpectedConditions.elementToBeClickable(Date));
		this.Date.click();
	}
	
	public void clickTravellersAndClass(String TravellersAndclass) {
        wait.until(ExpectedConditions.elementToBeClickable(TravellersAndClass));
		this.TravellersAndClass.click();//click the travelers and class
	}
	
	public void selectadults(String Adults) {
		this.Adulta.click();
	}
	
	public void chooseclass(String TravelClass) {
		this.ChooseTravelClass.click();
	}
	
	public void clickthebutton(String Button) {
		this.ApplyButton.click();
	}
	
	public void clicksearchbutton(String Button2) {
		this.SearchButton.click();
	}
	
	public void clickviewpricesbutton(String Button3) {
		this.ViewPrices.click();	
	}
	
	public void pirce(String Price) {
		this.SelectPrice.click();
	}
	
	public void booknow(String Book) {
		this.BookNow.click();
	}
	
	public void Securemytrip(String Yes) {
		this.Securemytrip.isSelected();
	}
	
	public void selectadult(String Adult) {
		this.AdultList.isSelected();
	}
	
	public void clickname1(String First) {
		this.FirstName.click();
		this.FirstName.sendKeys("swapnil");
	}
	
	public void clickname2(String Last) {
		this.LastName.click();
		this.LastName.sendKeys("kesbhat");
	}
	
	public void selectgender(String Gender) {
		this.Gender.click();
	}
	
	public void countrycode(String code) {
		this.CountryCode.click();
		this.CountryCode.sendKeys("country code");
	}
	
	public void entermoblienumber(String number) {
		this.MobileNumber1.click();
		this.MobileNumber1.sendKeys(number);
	}

	public void enteremail(String email) {
		this.Email1.click();
		this.Email1.sendKeys(email);
	}
	
	public void clickcontinuebutton(String Button) {
		this.ContinueButton1.clear();
	}
	
	public void clickconfirmbutton(String button) {
		this.ConfirmButton.click();
		softAssert.assertTrue(ConfirmButton.isDisplayed(), "Confirm button not visible");
	}
	
	public void selectseats(String seats) {
		this.Seats.click();
	}
	
	public void continuebutton(String button2) {
		this.ContinueButton2.click();
	}
	
	
}
