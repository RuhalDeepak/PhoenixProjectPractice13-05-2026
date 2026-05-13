package Com.Uiplayground;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicElementsAutomationExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver();
		wd.get("http://uiplayground.techwithjatin.com/");
		//Thread.sleep(5000);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(10));
		
		By DynamicMenuLinkLocator = By.xpath("//span[contains(text(),'Dynamic Elements')]/..");
	//	WebElement DynamicMenuLink = wd.findElement(DynamicMenuLinkLocator);
		WebElement DynamicMenuLink = wait.until(ExpectedConditions.elementToBeClickable(DynamicMenuLinkLocator));
		DynamicMenuLink.click();
		  
		
		By AddItemButtonLocator = By.xpath("//button[@data-testid='btn-add-item']");
	//	WebElement AddItemButton = wd.findElement(AddItemButtonLocator);
		WebElement AddItemButton = wait.until(ExpectedConditions.elementToBeClickable(AddItemButtonLocator));
		AddItemButton.click();
		//Thread.sleep(5000);
		wait.until(ExpectedConditions.elementToBeClickable(AddItemButtonLocator));
		AddItemButton.click();
		//Thread.sleep(5000);
		wait.until(ExpectedConditions.elementToBeClickable(AddItemButtonLocator));
		AddItemButton.click();
		//Thread.sleep(5000);
		
		
		By SwiggyCardLocator = By.xpath("//div[@class='swiggy-card']");
		WebElement SwiggyCard = wd.findElement(SwiggyCardLocator);
		System.out.println(SwiggyCard.getText());
		
		//----list of item---
		

		By SwiggyCardLocator1 = By.xpath("//div[@class='swiggy-card']");
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(SwiggyCardLocator1, 2));
		
		List<WebElement> Fooditemlist = wd.findElements(SwiggyCardLocator1);
		for(WebElement fooditem : Fooditemlist) 
		{
		System.out.println(fooditem.getText());
		}
		
		
 //-------------Chaining of webelement---
		By SwiggyCardLocator2 = By.xpath("//div[@class='swiggy-card']");
		List<WebElement> Fooditemlist1 = wd.findElements(SwiggyCardLocator2);
		for(WebElement fooditem : Fooditemlist1) 
		{
			By FoodItemNameLocator = By.xpath(".//div[@class='swiggy-name']");
			WebElement FoodItemName = fooditem.findElement(FoodItemNameLocator);
			//System.out.println(FoodItemName.getText());
		
			
			By FoodItemPriceLocator = By.xpath(".//span[@class='swiggy-price']");
			WebElement FoodItemPrice = fooditem.findElement(FoodItemPriceLocator);
			System.out.println(FoodItemName.getText()+ ":" +" "+ FoodItemPrice.getText());
		}
		
		
		
		By LiveCounterLocator = By.className("counter-badge");
		WebElement LiveCounter = wait.until(ExpectedConditions.visibilityOfElementLocated(LiveCounterLocator));
		System.out.println(LiveCounter.getText());
		
      
		By TogglebuttonVisibilityLocator = By.xpath("//button[@data-testid='btn-toggle-visibility']");
		WebElement ToggleButton = wait.until(ExpectedConditions.elementToBeClickable(TogglebuttonVisibilityLocator));
		ToggleButton.click();
		
		By VisibilityButtonStateLocator = By.xpath("//span[@data-testid='visibility-state']");
		WebElement VisibilityState = wait.until(ExpectedConditions.visibilityOfElementLocated(VisibilityButtonStateLocator));
		System.out.println("Visibilty state of Button: "+VisibilityState.getText());
		
//		By TogglebuttonVisibilityLocator1 = By.xpath("//button[@data-testid='btn-toggle-visibility']");
//		WebElement ToggleButton1 = wd.findElement(TogglebuttonVisibilityLocator1);
//		ToggleButton1.click();
//		
//		By VisibilityButtonStateLocator1 = By.xpath("//span[@data-testid='visibility-state']");
//		WebElement VisibilityState1 = wd.findElement(VisibilityButtonStateLocator1);
//		System.out.println("Visibilty state of Button: "+VisibilityState1.getText());
	}

}
