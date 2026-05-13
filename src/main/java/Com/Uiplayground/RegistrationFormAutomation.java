package Com.Uiplayground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RegistrationFormAutomation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver();
		wd.get("http://uiplayground.techwithjatin.com/");
		Thread.sleep(5000);
		By FirstNameTextBoxLocator = By.xpath("//input[@data-testid='input-first-name']");
		WebElement FirstNameTextBox = wd.findElement(FirstNameTextBoxLocator);
		FirstNameTextBox.sendKeys("Deepak");
		
		By LastNameTextBoxLocator = By.xpath("//input[@data-testid='input-last-name']");
		WebElement LastNameTextBox = wd.findElement(LastNameTextBoxLocator);
		LastNameTextBox.sendKeys("Kumar");
		 
		By EmailTextBoxLocator = By.xpath("//input[@name='email']");
		WebElement EmailTextBox = wd.findElement(EmailTextBoxLocator);
		EmailTextBox.sendKeys("Deepak@gmail.com");
		
		By PasswordTextBoxLocator = By.xpath("//input[@name='password']");
		WebElement PasswordTextBox = wd.findElement(PasswordTextBoxLocator);
		PasswordTextBox.sendKeys("pass1234");
		
		By PhoneNumberTextBoxLocator = By.xpath("//input[@id='phone']");
		WebElement PhoneNumberTextBox = wd.findElement(PhoneNumberTextBoxLocator);
		PhoneNumberTextBox.sendKeys("9674655454");
		
		By MaleRadioButtonLocator = By.xpath("//input[@value='Male']");
		WebElement MaleRadioButton = wd.findElement(MaleRadioButtonLocator);
		MaleRadioButton.click();
		
		By DateCalenderLocator = By.xpath("//input[@data-testid='input-dob']");
		WebElement DateCalender = wd.findElement(DateCalenderLocator);
		DateCalender.sendKeys("10");
		DateCalender.sendKeys("12");
		DateCalender.sendKeys("1990");
		
		By CheckBoxLocator = By.xpath("//input[@data-testid='input-terms']");
		WebElement CheckBox = wd.findElement(CheckBoxLocator);
		CheckBox.click();
		
		
		By CountryDropdownLocator = By.xpath("//select[@data-testid='input-country']");
		WebElement CountryDropdown = wd.findElement(CountryDropdownLocator);
		  Select dropdown = new Select(CountryDropdown);
		  dropdown.selectByVisibleText("UAE");
		
		  
		  By RegistrationButtonLocator = By.xpath("//button[@data-testid ='btn-register']");
		  WebElement RegistrationButton = wd.findElement(RegistrationButtonLocator);
		  RegistrationButton.click();
		
		  By RegistrationMessageLocator = By.xpath("//div[@data-testid='registration-success']/div[2]");
		  WebElement RegistrationMessage = wd.findElement(RegistrationMessageLocator);
		  System.out.println(RegistrationMessage.getText());
		  
		  By WelcomeSuccessNameLocator = By.xpath("//div[@data-testid='registration-success']/div[3]");
		  WebElement WelcomeSuccessName = wd.findElement(WelcomeSuccessNameLocator);
		  System.out.println(WelcomeSuccessName.getText());
		  
		  By SuccessNameLocator = By.xpath("//strong[@data-testid='success-name']");
		  WebElement SuccessName = wd.findElement(SuccessNameLocator);
		  System.out.println(SuccessName.getText());
		
		
		
		
		
		

	}

}
