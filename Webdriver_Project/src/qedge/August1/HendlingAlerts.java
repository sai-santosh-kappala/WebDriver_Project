package qedge.August1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HendlingAlerts {

	public static void main(String[] args) throws Exception {
		 WebDriver driver = new ChromeDriver();
	        try {
	            driver.manage().window().maximize();
	            driver.manage().deleteAllCookies();
	            driver.get("https://flights.qedgetech.com/login.html");

	            WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys("saisantosh@gmail.com");
	            driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Santosh!@#");
	            driver.findElement(By.xpath("//button[@type='submit']")).click();

	            mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Flight Bookings']")));
	            driver.findElement(By.xpath("//a[normalize-space()='Flight Bookings']")).click();

	            mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[normalize-space()='Orders']")));
	            driver.findElement(By.xpath("(//a[contains(text(),'Delete')])[1]")).click();

	            // Handling alert using try-catch inside if block
	            if (mywait.until(ExpectedConditions.alertIsPresent()) != null) {
	                try {
	                    String alertMsg = driver.switchTo().alert().getText();
	                    System.out.println(alertMsg);
	                    driver.switchTo().alert().accept();
	                } catch (Exception e) {
	                    System.out.println("Error handling alert: " + e.getMessage());
	                }
	            } else {
	                System.out.println("No alert present.");
	            }

	        } catch (Exception e) {
	            System.out.println("Error during login or booking deletion: " + e.getMessage());
	        } finally {
	            driver.quit();
	        }
	    }
	}
	

