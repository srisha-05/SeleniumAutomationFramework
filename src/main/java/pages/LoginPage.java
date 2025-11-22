package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	
	private By usernameText = By.id("Email");
	private By passwordText =By.id("Password");
	private By Loginbutton =By.xpath("//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/form/div[3]/button");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void enterUsername(String uname) {
		driver.findElement(usernameText).clear();
		driver.findElement(usernameText).sendKeys(uname);
	}
	
	public void enterpassword(String password) {
		driver.findElement(passwordText).clear();
		driver.findElement(passwordText).sendKeys(password);
	}
	public void clicklogin() {
		driver.findElement(Loginbutton).click();
	}

}
