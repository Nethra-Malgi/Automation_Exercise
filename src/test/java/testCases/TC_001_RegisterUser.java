package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects_01.AccountInformationPage;
import pageObjects_01.AddressInformationPage;
import pageObjects_01.HomePage;
import pageObjects_01.SignUP;

public class TC_001_RegisterUser extends BaseClass{
	
	@Test
	public void registerUserTest()
	{
		HomePage hp=new HomePage(driver);
		Assert.assertTrue(hp.isHomePageVisible(), "home page is not visible");
		hp.clickSignupOrLogin();
	    //signup page
        SignUP sp=new SignUP(driver);
		Assert.assertTrue(sp.isNewUserSignUpVisible(), "signup text is not visible");
		sp.enterName(p.getProperty("name"));
		sp.enterEmail(p.getProperty("name")+System.currentTimeMillis()+ "@gmail.com");
		sp.clickSignUp();
	    
		//account information page
		AccountInformationPage ap=new AccountInformationPage(driver);
		Assert.assertTrue(ap.isAccInfoTextVisible(), "Account info page is not visible");
		
		ap.selectTitle();
		String pass= randomPassword();
		ap.enterPassword(pass);
		ap.selectDayMonthYear();
		ap.clickCheckboxes();
		
		//adress information
		AddressInformationPage ai=new AddressInformationPage(driver);
		ai.enterFirs_tLastName_Company("neha", "M", "XYZ");
		ai.enterAdress1_Adress2("abcdeee", "bnuhgggg");
		ai.selectCountry();
		ai.enterState_City_zipcode_mobileNumber("Karnataka", "Bangalore", "583201", "2345698789");
		ai.clickCreateAcc();
		Assert.assertTrue(ai.isAccountCreated(), "account is not created!");
		ai.clickContinueButton();
		Assert.assertTrue(hp.isLoggedInUserVisible(), "logged in user is not visible!");
		hp.clickDeleteAcc();
		Assert.assertTrue(hp.isAccountDeletetd(), "account is not deleted!");
		hp.clickContinue1Button();
		
		
	}

}
