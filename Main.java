package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Main {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeClass
    public static void setUp() {
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Set up explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    @Test
    public void loginTest() {
        driver.get("https://automationexercise.com/");

        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();

        System.out.println("✅ Login successful!");
    }

    @Test
    public void incorrectUser() {
        // Navigate to login page
        driver.get("https://practicetestautomation.com/practice-test-login/");

        WebElement userName = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement submit = driver.findElement(By.id("submit"));
        WebElement error = driver.findElement(By.id("error")); // ID might differ, see below

        userName.sendKeys("nsdjfkns23");
        password.sendKeys("Password1234");
        submit.click();
        // Validate the error message
        error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));
        String actualText = error.getText();
        String expectedText = "Your username is invalid!";

        // Assertion

        Assert.assertEquals("❌ Error text did not match!", expectedText, actualText);
        System.out.println("✅ Error message correctly displayed: " + actualText);

        System.out.println("❌ Login Failed!");
    }
    @Test
    public void incorrectPassword() {
        driver.get("https://practicetestautomation.com/practice-test-login/");

        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("incorrectPassword");
        driver.findElement(By.id("submit")).click();
        WebElement error = driver.findElement(By.id("error")); // ID might differ, see below

        error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));
        String actualText = error.getText();
        String expectedText = "Your password is invalid!";

        Assert.assertEquals("❌ Error text did not match!", expectedText, actualText);
        System.out.println("✅ Error message correctly displayed: " + actualText);

        System.out.println("❌ Login Failed!");

    }

}
