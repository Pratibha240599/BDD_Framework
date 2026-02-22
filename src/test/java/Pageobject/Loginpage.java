package Pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

	WebDriver ldriver;

	public Loginpage(WebDriver rdriver) {
		ldriver = rdriver;

		PageFactory.initElements(rdriver, this);
	}

	@FindBy(id = "Email")
	@CacheLookup
	WebElement email;

	@FindBy(id = "Password")
	@CacheLookup
	WebElement password;

	@FindBy(xpath = "//button[normalize-space()='Log in']")
	@CacheLookup
	WebElement button;
	
	@FindBy(xpath = "//a[normalize-space()='Logout']")
	@CacheLookup
	WebElement logout;

	public void enterEmail(String mail) {
		email.clear();
		email.sendKeys(mail);
	}

	public void enterPassword(String pwd) {
		password.clear();
		password.sendKeys(pwd);

	}

	public void clickOnLoginButton() {
		button.click();
	}

	public void clickOnLogOutButton() {
		logout.click();
	}

}
