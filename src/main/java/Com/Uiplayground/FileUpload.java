package Com.Uiplayground;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver wd = new ChromeDriver();
		wd.get("http://uiplayground.techwithjatin.com/");
		//Thread.sleep(5000);
		wd.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20));
		
		By FileUploadElementLocator = By.xpath("//span[contains(text(), 'File Upload')]");
		WebElement FileUploadElement = wait.until(ExpectedConditions.elementToBeClickable(FileUploadElementLocator));
		FileUploadElement.click();
		
		By FileInputLocator = By.xpath("//input[@data-testid='file-input']");
		WebElement FileInput = wait.until(ExpectedConditions.presenceOfElementLocated(FileInputLocator));
				FileInput.sendKeys("C:\\Users\\UIS\\Downloads\\passport-photo-portrait-young-man-260nw-2438329737.jpeg");
				
			By FileUploadListLocator = By.xpath("//div[@data-testid='file-list']");
			   wait.until(ExpectedConditions.presenceOfElementLocated(FileUploadListLocator));
				
				 wait.until(ExpectedConditions.presenceOfElementLocated(FileInputLocator))
				.sendKeys("C:\\Users\\UIS\\Downloads\\baseimage.jpg");
				 
				 By FileInfoElement =By.xpath("//div[@data-testid='file-list']/div");
				 wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(FileInfoElement,1));
				 List<WebElement> FileInfoList = wd.findElements(FileInfoElement);
				 System.out.println(FileInfoList.size());
				 
				 int uploaded =0;
				 int rejected = 0;
				 
				 for(WebElement fileData : FileInfoList) {
					 System.out.print(fileData.findElement(By.xpath(".//span[@class='file-name']")).getText()+" ");
					 System.out.print(fileData.findElement(By.xpath(".//span[@class='file-size']")).getText()+" ");
					String status = fileData.findElement(By.xpath(".//span[@class='file-status']")).getText();
					 System.out.println(status+"");
					 
					 if(status.trim().equalsIgnoreCase("uploaded")) {
						 uploaded++;
					 }
						 else {
							 rejected++;
						 }
						 System.out.println(" ");
						 System.out.println("Uploaded"+uploaded);
						 System.out.println("rejected"+rejected);
					 }
				
				 }

	}

