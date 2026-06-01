package example;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LevelupTesting {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://automationexercise.com/login");
    }

    @Test
    public void verifyValidLogin() {

        driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys("paviramesh1812@gmail.com");

        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys("Pavi1812@");

        driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();

        String loggedInText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Logged in as')]"))).getText();

        Assert.assertTrue(loggedInText.contains("Logged in as"),
                "Login failed");
    }
    @Test
    public void verifyProductSearch() {

        // Click Products tab
        driver.findElement(By.xpath("//a[@href='/products']")).click();

        // Wait for search box
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("search_product")));

        // Enter product name
        driver.findElement(By.id("search_product"))
                .sendKeys("saree");

        // Click Search button
        driver.findElement(By.id("submit_search"))
                .click();

        // Verify search results section is displayed
        WebElement searchedProducts = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(text(),'Searched Products')]")));

        Assert.assertTrue(searchedProducts.isDisplayed(),
                "Search results are not displayed");

        System.out.println("Search for Saree completed successfully");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }

    }
}