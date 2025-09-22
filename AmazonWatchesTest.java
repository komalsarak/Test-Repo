package amazonTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class AmazonWatchesTest {
    public static void main(String[] args) throws InterruptedException {

        // Automatically setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // 1. Go to Amazon
        driver.get("https://www.amazon.in");

        // 2. Search for Wrist Watches
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("Wrist Watches");
        driver.findElement(By.id("nav-search-submit-button")).click();

        // 3. Apply Filters
        // Display: Analogue
        driver.findElement(By.xpath("//span[text()='Analogue']")).click();
        Thread.sleep(2000);

        // Band Material: Leather
        driver.findElement(By.xpath("//span[text()='Leather']")).click();
        Thread.sleep(2000);

        // Brand: Titan
        driver.findElement(By.xpath("//span[text()='Titan']")).click();
        Thread.sleep(2000);

        // Discount: 25% Off or more
        driver.findElement(By.xpath("//span[text()='25% Off or more']")).click();
        Thread.sleep(2000);

        // Price Range: 3500 - 5500
        driver.findElement(By.id("low-price")).sendKeys("3500");
        driver.findElement(By.id("high-price")).sendKeys("5500");
        driver.findElement(By.xpath("//input[@class='a-button-input' and @type='submit']")).click();
        Thread.sleep(2000);

        // 4. Get first search result
        WebElement firstItem = driver.findElement(By.xpath("(//div[@data-component-type='s-search-result'])[1]"));

        String price = "";
        String mrp = "";
        String discount = "";

        try {
            price = firstItem.findElement(By.cssSelector("span.a-price-whole")).getText();
        } catch (Exception e) {
            price = "Price not found";
        }

        try {
            mrp = firstItem.findElement(By.cssSelector("span.a-text-price")).getText();
        } catch (Exception e) {
            mrp = "MRP not found";
        }

        try {
            discount = firstItem.findElement(By.cssSelector("span.a-letter-space + span")).getText();
        } catch (Exception e) {
            discount = "Discount not found";
        }

        System.out.println("First Item Details:");
        System.out.println("Price: " + price);
        System.out.println("MRP: " + mrp);
        System.out.println("Discount: " + discount);

        // Close browser
        driver.quit();
    }
}
