package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects_01.HomePage;
import pageObjects_01.LoginPage;

public class TC_002_LoginUser extends BaseClass{


	
    @Test
	public void loginFunctionality()
	{
		//home page
		HomePage hp=new HomePage(driver);
		hp.isHomePageVisible();
		hp.clickSignupOrLogin();
		
		//loginpage
		LoginPage lp=new LoginPage(driver);
		lp.isLoginToYourAccountTextVisible();
		lp.enterEmailAndPassword(p.getProperty("email"), p.getProperty("password"));
		lp.clickLogin();
		
		//verify in homepage
		hp.isLoggedInUserVisible();
		hp.clickDeleteAcc();
		hp.isAccountDeletetd();
	}
}
