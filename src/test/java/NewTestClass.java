import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeout;

public class NewTestClass {
    private WebDriver driver;
    private String expectedTitle = "Swag Labs";
    private String expectedURL = "https://www.saucedemo.com/inventory.html";
    private String errorMessage = "Epic sadface: Username and password do not match any user in this service";
    private String lockedOutMessage = "Epic sadface: Sorry, this user has been locked out.";

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    void testLoginSuccessful() {

//        WebElement usernameInput = driver.findElement(By.id("user-name"));
//        usernameInput.sendKeys("standard_user");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        assertEquals(expectedTitle, driver.getTitle());
        assertEquals(expectedURL, driver.getCurrentUrl());
    }

    @Test
    void testLoginUnsuccessful() {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

//        System.out.println(driver.findElement(By.tagName("h3")).getText());

//        System.out.println(driver.getTitle());
//        System.out.println(driver.getCurrentUrl());

        assertEquals(errorMessage, driver.findElement(By.tagName("h3")).getText());
    }

    @Test
    void testUserLockedOut() {

        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        assertEquals(lockedOutMessage, driver.findElement(By.tagName("h3")).getText());
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/logins.csv", numLinesToSkip = 1)
    void testWithCsvFile(String userName, String password) {

        driver.findElement(By.id("user-name")).sendKeys(userName);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        assertEquals(expectedTitle, driver.getTitle());
        assertEquals(expectedURL, driver.getCurrentUrl());
    }

    @Test
    void testAssertTimeOut() {
        assertTimeout(Duration.ofSeconds(2), () -> {
            driver.findElement(By.id("user-name")).sendKeys("performance_glitch_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            assertEquals(expectedTitle, driver.getTitle());
            assertEquals(expectedURL, driver.getCurrentUrl());
        });
    }


    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/logins.csv", numLinesToSkip = 1)
    void testWithCsvFile2(String userName, String password) {
        assertTimeout(Duration.ofSeconds(2), () -> {
        driver.findElement(By.id("user-name")).sendKeys(userName);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        assertEquals(expectedTitle, driver.getTitle());
        assertEquals(expectedURL, driver.getCurrentUrl());
        });
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
