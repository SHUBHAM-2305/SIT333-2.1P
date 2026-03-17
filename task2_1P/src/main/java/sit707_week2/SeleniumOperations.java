package sit707_week2;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class SeleniumOperations {

    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void officeworks_registration_page(String url) {

        // Step 1: Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver-win64\\chromedriver.exe");

        // Step 2: Open Chrome browser
        System.out.println("Fire up chrome browser.");
        WebDriver driver = new ChromeDriver();

        System.out.println("Driver info: " + driver);

        sleep(2);

        // Load webpage (ONLY ONCE)
        driver.get(url);

        // First name
        WebElement firstname = driver.findElement(By.id("firstname"));
        firstname.sendKeys("Ahsan");

        // Last name
        WebElement lastname = driver.findElement(By.id("lastname"));
        lastname.sendKeys("Rana");
        sleep(1);

        // Phone number
        WebElement phone = driver.findElement(By.id("phoneNumber"));
        phone.sendKeys("0412345678");
        sleep(1);

        // Email
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("test123@gmail.com");
        sleep(1);

        // Password (INTENTIONALLY WRONG)
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("abc"); // weak password
        sleep(1);

        // Confirm password
        WebElement confirmPassword = driver.findElement(By.id("confirmPassword"));
        confirmPassword.sendKeys("abc");
        sleep(1);

        // Click Create Account
        WebElement createBtn = driver.findElement(By.xpath("//button[contains(text(),'Create account')]"));
        createBtn.click();
        sleep(3);

        // Take screenshot (FIXED with try-catch)
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            src.renameTo(new File("officeworks.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Keep browser open for observation
        sleep(10);

        // Close browser
        driver.close();
    }
    public static void parabank_registration_page(String url) {

        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        System.out.println("Opening Parabank registration page...");
        driver.get(url);

        sleep(2);

        // First Name
        driver.findElement(By.id("customer.firstName")).sendKeys("Shubham");
        sleep(1);

        // Last Name
        driver.findElement(By.id("customer.lastName")).sendKeys("Rana");
        sleep(1);

        // Address
        driver.findElement(By.id("customer.address.street")).sendKeys("Melbourne Street");
        sleep(1);

        // City
        driver.findElement(By.id("customer.address.city")).sendKeys("Melbourne");
        sleep(1);

        // State
        driver.findElement(By.id("customer.address.state")).sendKeys("VIC");
        sleep(1);

        // Zip Code
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("3000");
        sleep(1);

        // Phone Number
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("0412345678");
        sleep(1);

        // SSN
        driver.findElement(By.id("customer.ssn")).sendKeys("123456");
        sleep(1);

        // Username
        driver.findElement(By.id("customer.username")).sendKeys("testuser1234");
        sleep(1);

        // Password
        driver.findElement(By.id("customer.password")).sendKeys("test123");
        sleep(1);

        // Confirm Password
        //Wrong Password to create error
        driver.findElement(By.id("repeatedPassword")).sendKeys("test13");
        sleep(1);

        sleep(1);

        // Click Register button
        driver.findElement(By.xpath("//input[@value='Register']")).click();

        sleep(3);

        // Take Screenshot
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            src.renameTo(new File("parabank2.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Keep browser open
        sleep(10);

        driver.close();
    }
}