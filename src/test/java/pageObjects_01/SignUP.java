package pageObjects_01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUP {
	
	WebDriver driver;
	
	public SignUP(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By signupText=By.xpath("//h2[text()='New User Signup!']");
	By nameField=By.xpath("//input[@name='name']");
	By emailField=By.xpath("//input[@data-qa='signup-email']");
	By signUpButton=By.xpath("//button[normalize-space()='Signup']");
	
	public boolean isNewUserSignUpVisible()
	{
		return driver.findElement(signupText).isDisplayed();
	}
	
	public void enterName(String name)
	{
		driver.findElement(nameField).sendKeys(name);
	}

	public void enterEmail(String email)
	{
		driver.findElement(emailField).sendKeys(email);
	}
	public void clickSignUp()
	{
		driver.findElement(signUpButton).click();
	}
}
