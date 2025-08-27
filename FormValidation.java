package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.Elements;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;


public class FormValidation {
    static WebDriver driver;
    static Elements Elements;

    @BeforeClass
    public static void setUp() {
        // Automatically sets up the correct chromedriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");

        Elements = new Elements(driver);
    }

    @Test
    public void testRegistrationForm() throws InterruptedException {
        Elements.fullName.sendKeys("Raz test");
        Elements.email.sendKeys("Razt@test.com");
        Elements.currentAddress.sendKeys("current address");
        Elements.permanentAddress.sendKeys("permanent address");
        Thread.sleep(1000); // wait for table to update
        Elements.closeFixedban.click();
        Elements.submitButton.click();


        Thread.sleep(1000); // wait for table to update

        String outputText = Elements.outputBox.getText();
        assertTrue(outputText.contains("Name:Raz test"));
        assertTrue(outputText.contains("Email:Razt@test.com"));
        assertTrue(outputText.contains("Current Address :current address"));
        assertTrue(outputText.contains("Permananet Address :permanent address"));

    }


    @AfterClass
    public static void tearDown() {

    }
}


