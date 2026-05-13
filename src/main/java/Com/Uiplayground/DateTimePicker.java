package Com.Uiplayground;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DateTimePicker {

	public static void main(String[] args) {
		WebDriver wd = new ChromeDriver();
		wd.get("http://uiplayground.techwithjatin.com/");
		//Thread.sleep(5000);
		wd.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20));
		
		By DatePickerElementLocator = By.xpath("//span[contains(text(), 'Date Picker')]");
		WebElement DatePickerElement = wait.until(ExpectedConditions.elementToBeClickable(DatePickerElementLocator));
		DatePickerElement.click();
		
		By SingleDateCalenderLocator = By.xpath("//input[@data-testid='date-single']");
		wait.until(ExpectedConditions.elementToBeClickable(SingleDateCalenderLocator)).sendKeys("07-04-2025");
		
		By selectedDateLocator = By.xpath("//div[@data-testid='date-selected']");
		WebElement SelectedDate = wait.until(ExpectedConditions.visibilityOfElementLocated(selectedDateLocator));
	    System.out.println("Selected Date :"+SelectedDate.getText());
	    
	    By SelectedDateFromLocator = By.xpath("//input[@data-testid='date-from']");
	    wait.until(ExpectedConditions.elementToBeClickable(SelectedDateFromLocator)).sendKeys("07-08-2025");
	    
	    By SelectedDateToLocator = By.xpath("//input[@data-testid='date-to']");
	    wait.until(ExpectedConditions.elementToBeClickable(SelectedDateToLocator)).sendKeys("15-12-2026");
	    
	    By selectedDateFromToLocator = By.xpath("//div[@data-testid='range-result']");
		WebElement SelectedDateFromTo = wait.until(ExpectedConditions.visibilityOfElementLocated(selectedDateFromToLocator));
	    System.out.println("Selected Date :"+SelectedDateFromTo.getText());
	    
	    
	    By SelectedTimeLocator = By.xpath("//input[@data-testid='time-picker']");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(SelectedTimeLocator)).sendKeys("9:15");
	    
	     By TimeSelectedDisplayLocator = By.xpath("//div[@data-testid='time-selected']");
	     WebElement TimeSelectedDisplay = wait.until(ExpectedConditions.visibilityOfElementLocated(TimeSelectedDisplayLocator));
	     System.out.println("Time display : "+TimeSelectedDisplay.getText());
	     
	     
	     
	    
	    
		
		

	}

}
