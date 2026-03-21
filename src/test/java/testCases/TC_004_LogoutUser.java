package testCases;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects_01.HomePage;
import pageObjects_01.LoginPage;

public class TC_004_LogoutUser extends BaseClass {
	
	@Test
	public void verifyLogout()
	{
		//home page
				HomePage hp=new HomePage(driver);
				hp.isHomePageVisible();
				hp.clickSignupOrLogin();
				
				//loginpage
				LoginPage lp=new LoginPage(driver);
				lp.isLoginToYourAccountTextVisible();
				lp.enterEmailAndPassword(p.getProperty("email2"), p.getProperty("password2"));
				lp.clickLogin();
				hp.isLoggedInUserVisible();
				hp.clickLogout();
				lp.isLoginToYourAccountTextVisible();
				
	}

}
