package pageObjects_01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	

	By loginText=By.xpath("//h2[contains(text(),'Login to')]");
	By email=By.name("email");
	By password=By.name("password");
	By loginButton=By.xpath("//button[@data-qa='login-button']");
	By incorrectMail=By.xpath("//p[contains(text(),'incorrect!')]");
	
	public boolean isLoginToYourAccountTextVisible()
	{
		return driver.findElement(loginText).isDisplayed();
		
	}
	public void enterEmailAndPassword(String mail,String pass)
	{
		driver.findElement(email).sendKeys(mail);
		driver.findElement(password).sendKeys(pass);

	}
	public void clickLogin()
	{
		driver.findElement(loginButton).click();
	}
	
	public void verifyIncorrectText()
	{
		boolean status=driver.findElement(incorrectMail).isDisplayed();
		System.out.println(status);
	}
}
