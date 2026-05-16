package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Scenario3 {

    public static void main(String[] args) throws InterruptedException {

        // Open browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open website
        driver.get("https://www.testmuai.com/selenium-playground/");

        Thread.sleep(3000);

        // Click Input Form Submit
        driver.findElement(By.linkText("Input Form Submit")).click();

        Thread.sleep(3000);

        // Click Submit without entering data
        driver.findElement(By.xpath("//button[contains(text(),'Submit')]"))
                .click();

        Thread.sleep(2000);

        // Find Name field validation message
        WebElement nameField =
                driver.findElement(By.name("name"));

        String validationMessage =
                nameField.getAttribute("validationMessage");

        System.out.println(validationMessage);

        // Fill form details
        driver.findElement(By.name("name"))
                .sendKeys("Akshata");

        driver.findElement(By.id("inputEmail4"))
                .sendKeys("akshata@gmail.com");

        driver.findElement(By.name("password"))
                .sendKeys("Password123");

        driver.findElement(By.name("company"))
                .sendKeys("ABC Company");

        driver.findElement(By.name("website"))
                .sendKeys("https://example.com");

        // Select country
        WebElement country =
                driver.findElement(By.name("country"));

        Select select = new Select(country);

        select.selectByVisibleText("United States");

        // Fill remaining fields
        driver.findElement(By.name("city"))
                .sendKeys("New York");

        driver.findElement(By.id("inputAddress1"))
                .sendKeys("Street 1");

        driver.findElement(By.id("inputAddress2"))
                .sendKeys("Street 2");

        driver.findElement(By.id("inputState"))
                .sendKeys("NY");

        driver.findElement(By.id("inputZip"))
                .sendKeys("10001");

        Thread.sleep(3000);

        // Click Submit
        driver.findElement(By.xpath("//button[contains(text(),'Submit')]"))
                .click();

        Thread.sleep(5000);

        // Get success message
        String successMessage =
                driver.findElement(By.className("success-msg"))
                        .getText();

        // Validate success message
        if(successMessage.contains(
                "Thanks for contacting us")) {

            System.out.println("Form Submitted Successfully");

        } else {

            System.out.println("Form Submission Failed");
        }

        Thread.sleep(5000);

        // Close browser
        driver.quit();
    }
}