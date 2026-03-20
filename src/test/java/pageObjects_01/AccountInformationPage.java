package pageObjects_01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class AccountInformationPage {

	WebDriver driver;
	
	public AccountInformationPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By accInfoText=By.xpath("//b[contains(text(),'Enter')]");
	By title=By.xpath("//input[@value='Mrs']");
	By nameFiled=By.id("name");
	By emailField=By.id("email");
	By password=By.id("password");
	By day=By.id("days");
	By month=By.id("months");
	By year=By.id("years");
	By newsletter=By.id("newsletter");
	By offer=By.id("optin");
	
	public boolean isAccInfoTextVisible()
	{
		return driver.findElement(accInfoText).isDisplayed();
	}
	
	public void selectTitle()
	{
		driver.findElement(title).click();
	}
//	public void enterNameAndEmail(String name, String email)
//	{
//		driver.findElement(nameFiled).sendKeys(name);
//		driver.findElement(emailField).sendKeys(email);
//	}
	
	public void enterPassword(String pass)
	{
		driver.findElement(password).sendKeys(pass);
	}
	
	public void selectDayMonthYear()
	{

	  driver.findElement(day).click();
	  Select sel=new Select(driver.findElement(day));
	  sel.selectByVisibleText("1");
	  driver.findElement(month).click();
	  Select sel1=new Select(driver.findElement(month));
	  sel1.selectByVisibleText("February");
	  driver.findElement(year).click();
	  Select sel2=new Select(driver.findElement(year));
	  sel2.selectByVisibleText("2021");
	  }
	
	public void clickCheckboxes()
	{
		driver.findElement(newsletter).click();
		driver.findElement(offer).click();
	}
}
