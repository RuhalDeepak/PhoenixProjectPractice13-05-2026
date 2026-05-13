package Com.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PhoenixLogin {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver();
		wd.get("http://phoenix.techwithjatin.com/sign-in");
		Thread.sleep(5000);
		By UserNameTextBoxLocator = By.id("username");
		WebElement UserNameTextBox = wd.findElement(UserNameTextBoxLocator);
		UserNameTextBox.clear();
		UserNameTextBox.sendKeys("Iamsup");
		
		By PasswordTextBoxLocator = By.id("password");
		WebElement PasswordTextBox = wd.findElement(PasswordTextBoxLocator);
		PasswordTextBox.clear();
		PasswordTextBox.sendKeys("password");
		 
		By SingInButtonLocator = By.xpath("//span[contains(text(), 'Sign in')]/../..");
		WebElement SignInButton = wd.findElement(SingInButtonLocator);
		SignInButton.click();
		


	}

}
