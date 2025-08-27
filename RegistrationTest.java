package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.Elements;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class RegistrationTest {
    static WebDriver driver;
    static Elements Elements;

    @BeforeClass
    public static void setUp() {
        // Automatically sets up the correct chromedriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/webtables");

        Elements = new Elements(driver);
    }

    @Test
    public void testRegistrationForm() throws InterruptedException {
        Elements.addButton.click();
        Elements.firstName.sendKeys("Raz");
        Elements.lastName.sendKeys("AJ");
        Elements.email.sendKeys("aj@gmail.com");
        Elements.age.sendKeys("32");
        Elements.salary.sendKeys("333000");
        Elements.department.sendKeys("R&D");
        Elements.submitButton.click();

        Thread.sleep(1000); // wait for table to update

        // Check if the name appears in the page
        boolean found = driver.getPageSource().contains("Raz");

        if (found) {
            System.out.println("✅ Row with 'Raz' found!");
        } else {
            System.out.println("❌ Row with 'Raz' NOT found!");
        }
}

    @Test
    public void hasThreeRowsByDefault() {
        driver.get("https://demoqa.com/webtables");
        Elements.addButton.click();
        Elements.firstName.sendKeys("Raz");
        Elements.lastName.sendKeys("AJ");
        Elements.email.sendKeys("aj@gmail.com");
        Elements.age.sendKeys("32");
        Elements.salary.sendKeys("333000");
        Elements.department.sendKeys("R&D");
        Elements.submitButton.click();

        // find only rows where the first cell is not empty
        List<WebElement> rows = driver.findElements(
                By.xpath("//div[@class='rt-tr-group'][.//div[@class='rt-td'][normalize-space(text())!='']]")
        );

        assertEquals(4, rows.size());
        System.out.println("✅ There are" +rows.size()+ " rows");
    }

    @Test
    public void editRecord2 (){
        driver.get("https://demoqa.com/webtables");
            Elements.editRecordOne.click();
            Elements.firstName.clear();
            Elements.firstName.sendKeys("Shaoul");
            Elements.submitButton.click();

        boolean found = driver.getPageSource().contains("RazTheMan");

        if (found) {
            System.out.println("✅ Row with 'RazTheMan' found!");
        } else {
            System.out.println("❌ Row with 'RazTheMan' NOT found!");
        }
    }

    @AfterClass
    public static void tearDown() {

    }
}

