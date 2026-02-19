package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterationPage extends BasePage {

	public RegisterationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@name='firstname']")
	WebElement txt_firstname;
	
	@FindBy(xpath="//input[@name='lastname']")
	WebElement txt_lastname;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@name='telephone']")
	WebElement txt_telephone;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txt_password;
	
	@FindBy(xpath="//input[@name='confirm']")
	WebElement txt_confirm;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement btn_agree;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement btn_submit;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement txt_msg;
	
	public void setFirstname(String fname)
	{
		txt_firstname.sendKeys(fname);
	}
	
	public void setLastname(String lname)
	{
		txt_lastname.sendKeys(lname);
	}
	
	public void setEmail(String email)
	{
		txt_email.sendKeys(email);
	}
	
	public void setTelephone(String telephone)
	{
		txt_telephone.sendKeys(telephone);
	}
	
	public void setPassword(String pwd)
	{
		txt_password.sendKeys(pwd);
	}
	
	public void setConfirmPassword(String confirmPwd)
	{
		txt_confirm.sendKeys(confirmPwd);
	}
	
	public void clickAgree()
	{
		btn_agree.click();
	}
	
	public void clickSubmit()
	{
		btn_submit.click();
	}
	
	public String setConfirmMsg()
	{
		try {
			return txt_msg.getText();
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
	}
	
	}
