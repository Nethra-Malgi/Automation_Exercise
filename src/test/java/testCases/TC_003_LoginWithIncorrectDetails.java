package testCases;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects_01.HomePage;
import pageObjects_01.LoginPage;

public class TC_003_LoginWithIncorrectDetails extends BaseClass {
	
	@Test
	public void verifyLoginWithIncorrectDetails()
	{
		       //home page
				HomePage hp=new HomePage(driver);
				hp.isHomePageVisible();
				hp.clickSignupOrLogin();
				
				//loginpage
				LoginPage lp=new LoginPage(driver);
				lp.isLoginToYourAccountTextVisible();
				lp.enterEmailAndPassword(p.getProperty("email1"), p.getProperty("password1"));
				lp.clickLogin();
				lp.verifyIncorrectText();
	}

}
