package pageObjects_01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AddressInformationPage {
	
	WebDriver driver;
	
	public AddressInformationPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By fName=By.id("first_name");
	By lName=By.id("last_name");
	By company=By.id("company");
	By adress1=By.id("address1");
	By adress2=By.id("address2");
	By country=By.id("country");
	By state=By.id("state");
	By city=By.id("city");
	By zipCode=By.id("zipcode");
	By mobileNum=By.id("mobile_number");
	By createAcc=By.xpath("//button[text()='Create Account']");
	By accText=By.xpath("//h2//b[text()='Account Created!']");
	By cont=By.xpath("//a[text()='Continue']");

	public void enterFirs_tLastName_Company(String first,String last,String com)
	{
		driver.findElement(fName).sendKeys(first);
		driver.findElement(lName).sendKeys(last);
		driver.findElement(company).sendKeys(com);

	}
	public void enterAdress1_Adress2(String ad1,String ad2)
	{
		driver.findElement(adress1).sendKeys(ad1);
		driver.findElement(adress2).sendKeys(ad2);

	}
	public void selectCountry()
	{
		//driver.findElement(country).click();
		Select sel=new Select(driver.findElement(country));
		sel.selectByVisibleText("India");
	}
	public void enterState_City_zipcode_mobileNumber(String sta,String cit,String zip,String mob)
	{
		driver.findElement(state).sendKeys(sta);
		driver.findElement(city).sendKeys(cit);
		driver.findElement(zipCode).sendKeys(zip);
		driver.findElement(mobileNum).sendKeys(mob);
	}

	public void clickCreateAcc()
	{
		driver.findElement(createAcc).click();
	}
	public boolean isAccountCreated()
	{
		return driver.findElement(accText).isDisplayed();
	}
	public void clickContinueButton()
	{
		driver.findElement(cont).click();
	}
}
