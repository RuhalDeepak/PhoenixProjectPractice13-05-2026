package Com.Uiplayground;

import java.sql.Time;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitSceanrio {

	public static void main(String[] args) {
		WebDriver wd = new ChromeDriver();
		wd.get("http://uiplayground.techwithjatin.com/");
		//Thread.sleep(5000);
		wd.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20));
		
			
		By explicitWaitMenuLinkLocator = By.xpath("//span[contains(text(), 'Explicit Waits')]");
		WebElement explicitWaitMenuLink = wait.until(ExpectedConditions.elementToBeClickable(explicitWaitMenuLinkLocator));
		explicitWaitMenuLink.click();
		
		// Task 1-------------------
		System.out.println("-----------------task 1--------------------");
		long startTime = System.currentTimeMillis();
		By Task1VisibleTriggerButtonLocator = By.xpath("//button[@data-testid='btn-trigger-visible']");
		WebElement Task1VisibleTriggerButton = wait.until(ExpectedConditions.elementToBeClickable(Task1VisibleTriggerButtonLocator));
		Task1VisibleTriggerButton.click();
		
		By Task1ElementVisibilityLocator = By.xpath("//div[@data-testid='wait-visibility-target']");
		WebElement Task1ElementVisibility = wait.until(ExpectedConditions.visibilityOfElementLocated(Task1ElementVisibilityLocator));
		System.out.println(Task1ElementVisibility.getText());
		
		long endtime = System.currentTimeMillis();
		System.out.println("Execution time: "+ (startTime-endtime)/1000);
		
		// Task 2-------------
		System.out.println("-----------------task 2--------------------");
		
		By Task2DisabledButtonLocator = By.xpath("//button[@data-testid='wait-clickable-target']");
		WebElement Task2DisabledButton = wait.until(ExpectedConditions.visibilityOfElementLocated(Task2DisabledButtonLocator));
		
		String status= Task2DisabledButton.getAttribute("disabled");
		System.out.println("Disabled ? "+ status);
		
		By Task2TriggerButtonLocator = By.xpath("//button[@data-testid='btn-trigger-clickable']");
		WebElement Task2TriggerButton = wait.until(ExpectedConditions.elementToBeClickable(Task2TriggerButtonLocator));
		Task2TriggerButton.click();
		  
		WebElement Task2ClickableButton = wait.until(ExpectedConditions.elementToBeClickable(Task2DisabledButtonLocator));
		 status= Task2ClickableButton.getAttribute("disabled");
		System.out.println("Disabled ? "+ status);
		// task 3
		System.out.println("-----------------task 3--------------------");
		
		By Task3TextBoxLocator = By.xpath("//div[@data-testid='wait-text-target']");
		WebElement Task3TextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(Task3TextBoxLocator));
		System.out.println(Task3TextBox.getText());
		
		
		By Task3TriggerButtonLocator = By.xpath("//button[@data-testid='btn-trigger-text']");
		WebElement Task3TriggerButton = wait.until(ExpectedConditions.elementToBeClickable(Task3TriggerButtonLocator));
		Task3TriggerButton.click();
		
		// wait.until(ExpectedConditions.textToBePresentInElementValue(Task3TextBox, "injected "));
		boolean injectedValue= 	wait.until(ExpectedConditions.textToBePresentInElementLocated(Task3TextBoxLocator, "injected "));
		  System.out.println(injectedValue);
		  System.out.println(Task3TextBox.getText());
		  
		  // Task 4
		  System.out.println("----------------Task 4-------------------");
		  By Task4SppinerLocator = By.xpath("//div[@data-testid='wait-invisible-target']");
		  WebElement Task4Sppiner = wait.until(ExpectedConditions.visibilityOfElementLocated(Task4SppinerLocator));
		  System.out.println("Sppiner is displayed: "+ Task4Sppiner.isDisplayed());
		  
		  By Task4TriggerButtonLocator = By.xpath("//button[@data-testid='btn-trigger-invisible']");
		  WebElement Task4TriggerButton = wait.until(ExpectedConditions.elementToBeClickable(Task4TriggerButtonLocator));
		  Task4TriggerButton.click();
		  
		  boolean statussppiner = wait.until(ExpectedConditions.invisibilityOfElementLocated(Task4SppinerLocator));
		  System.out.println("Status of sppiner: "+ statussppiner);
		  
		  //Task 5
		  System.out.println("----------------Task 5--------------------");
		  By Task5VisibiliyElementLocator =By.xpath("//div[@data-testid='wait-stale-target']");
		  WebElement Task5visibilityElement = wait.until(ExpectedConditions.visibilityOfElementLocated(Task5VisibiliyElementLocator));
		  System.out.println(Task5visibilityElement.getAttribute("data-render-key"));
		  
		  
		  By Task5TriggerButtonLocator = By.xpath("//button[@data-testid='btn-trigger-stale']");
		  WebElement Task5TriggerButton = wait.until(ExpectedConditions.elementToBeClickable(Task5TriggerButtonLocator));
		  Task5TriggerButton.click();
		   boolean stalestatus = wait.until(ExpectedConditions.stalenessOf(Task5visibilityElement));
		   System.out.println(stalestatus);
		   
		   if(stalestatus) {
		   WebElement Task5visibilityElementnew = wait.until(ExpectedConditions.visibilityOfElementLocated(Task5VisibiliyElementLocator));
		   System.out.println(Task5visibilityElementnew.getAttribute("data-render-key"));
		   }
		  
		  
// Task 6
		   System.out.println("------------------Task 6-----------------------------");
		   By Task6CheckBoxLocator  = By.xpath("//input[@data-testid='wait-selected-target']");
		   WebElement Task6CheckBox = wait.until(ExpectedConditions.visibilityOfElementLocated(Task6CheckBoxLocator));
		   System.out.println(Task6CheckBox.isSelected());
		   
		   By Task6TriggerButtonLocator = By.xpath("//button[@data-testid='btn-trigger-selected']");
		   WebElement Task6TriggerButton = wait.until(ExpectedConditions.elementToBeClickable(Task6TriggerButtonLocator));
		   Task6TriggerButton.click();
		   
		   boolean Triggerstatus = wait.until(ExpectedConditions.elementToBeSelected(Task6CheckBoxLocator));
		   System.out.println(Triggerstatus);
		   System.out.println(Task6CheckBox.isSelected());
		   
		   
		
		

	}

}
