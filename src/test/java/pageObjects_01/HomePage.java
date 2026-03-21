package pageObjects_01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By homePageLogo=By.xpath("//img[@alt='Website for automation practice']");
	By signup=By.xpath("//a[normalize-space()='Signup / Login']");
	By loggedIn=By.xpath("//a[contains(text(),'Logged in as')]");
	By deleteAcc=By.xpath("//a[text()=' Delete Account']");
	By accDeleted=By.xpath("//b[normalize-space()='Account Deleted!']");
	By cont1=By.xpath("//a[text()='Continue']");
	By logout=By.xpath("//a[text()=' Logout']");
	
	
	public boolean isHomePageVisible()
	{
		return driver.findElement(homePageLogo).isDisplayed();
		 
	}
	
	public void clickSignupOrLogin()
	{
		driver.findElement(signup).click();
	}
	
	public boolean isLoggedInUserVisible()
	{
		return driver.findElement(loggedIn).isDisplayed();
	}
	
	public void clickDeleteAcc()
	{
		driver.findElement(deleteAcc).click();
	}
	
	public boolean isAccountDeletetd()
	{
		return driver.findElement(accDeleted).isDisplayed();
	}
	public void clickContinue1Button()
	{
		driver.findElement(cont1).click();
	}
	
	public void clickLogout()
	{
		driver.findElement(logout).click();
	}

}
