package qedge.july26;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Myntra_checkbox {

	public static void main(String[] args) throws Throwable {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().deleteAllCookies();
	        driver.get("https://www.myntra.com/");
	        Thread.sleep(5000);
	        WebElement Men = driver.findElement(By.xpath("(//a[contains(text(),'Men')])[1]"));
	        Actions ac =new  Actions(driver);
	        ac.moveToElement(Men).perform();
	        ac.moveToElement(driver.findElement(By.linkText("T-Shirts")));
	        ac.click().perform();
	        //click on more brands 
	        try 
	        {
	        	driver.findElement(By.xpath("//div[@class='brand-more']")).click();
	        	Thread.sleep(5000);
	        	List<WebElement> brandlist =driver.findElements(By.xpath("//label[@class=' common-customCheckbox']"));
	        	System.out.println("No of check Boxes::"+brandlist.size());
	        	for (WebElement each : brandlist)
	        	{
					System.out.println(each.getText());
				}
				
			}
	        catch (Exception e) {
				System.out.println("Error while fetching brands: " + e.getMessage());
			}
	        
	        // Click "+45 more" under Colors and print all color options 
            System.out.println("============== COLORS================");
	        
	        try
	        {
	        	driver.findElement(By.xpath("//span[normalize-space()='+ 45 more']")).click();
		        List<WebElement> colorlist = driver.findElements(By.xpath("//label[@class='common-customCheckbox']"));
		        System.out.println("No of colors::"+colorlist.size());
		        for (WebElement color : colorlist) 
		        {
					System.out.println(color.getText());
				}
			} 
	        catch (Exception e) {
				System.out.println("Error while fetching colors: "+e.getMessage());
			}
	        System.out.println("===================== DISCOUNT================");
	        List<WebElement> discountlist = driver.findElements(By.xpath("//label[@class='common-customRadio vertical-filters-label']"));
	        System.out.println("No of discounts::"+ discountlist.size());
	        for (WebElement discount : discountlist)
	        {
			    System.out.println(discount.getText());	
			}
	        Thread.sleep(2000);
	        driver.quit();
	    }
	}

	


