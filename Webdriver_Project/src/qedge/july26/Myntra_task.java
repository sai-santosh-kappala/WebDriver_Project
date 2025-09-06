package qedge.july26;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Myntra_task {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();

		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		// Hover on Men -> Click T-Shirts
		Actions ac = new Actions(driver);
		WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
		ac.moveToElement(men).perform();
		Thread.sleep(1000);
		WebElement tshirts = driver.findElement(By.linkText("T-Shirts"));
		tshirts.click();
		Thread.sleep(3000);
		// Click "+1345 more" under Brands and print all brand names
		try {
			WebElement moreBrands = driver.findElement(By.xpath("//div[@class='brand-more']"));
			ac.moveToElement(moreBrands).click().perform();
			Thread.sleep(1000);

			List<WebElement> brandsList = driver.findElements(By.xpath("//ul[@class='brand-list']//label"));
			System.out.println("Number of Brands: " + brandsList.size());
			for (WebElement brand : brandsList) {
				System.out.println(brand.getText());
			}
		} catch (Exception e) {
			System.out.println("Error while fetching brands: " + e.getMessage());
		}

		System.out.println("=========== COLORS ===========");

		// Click "+45 more" under Colors and print all color options
		try {
			WebElement moreColors = driver.findElement(By.xpath("//span[normalize-space()='+ 45 more']"));
			ac.moveToElement(moreColors).click().perform();
			Thread.sleep(1000);

			List<WebElement> colorList = driver.findElements(By.xpath("//ul[@class='color-list']//label"));
			System.out.println("Number of Colors: " + colorList.size());
			for (WebElement color : colorList) {
				System.out.println(color.getText());
			}
		} catch (Exception e) {
			System.out.println("Error while fetching colors: " + e.getMessage());
		}
		System.out.println("=========== DISCOUNTS ===========");
		// Fetch all discount filters
		try {
			List<WebElement> discountList = driver.findElements(By.xpath("//label[contains(@class, 'vertical-filters-label')]"));
			System.out.println("Number of Discounts: " + discountList.size());
			for (WebElement discount : discountList) {
				System.out.println(discount.getText());
			}
		} catch (Exception e) {
			System.out.println("Error while fetching discounts: " + e.getMessage());
		}
		Thread.sleep(2000);
		driver.quit();


	}

}
