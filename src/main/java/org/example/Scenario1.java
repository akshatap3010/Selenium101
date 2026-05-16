package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario1 {

    public static void main(String[] args) throws InterruptedException {

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Open Selenium Playground
        driver.get("https://www.testmuai.com/selenium-playground/");

        Thread.sleep(3000);

        // Click Simple Form Demo
        driver.findElement(By.linkText("Simple Form Demo")).click();

        Thread.sleep(3000);

        // Validate URL
        String currentURL = driver.getCurrentUrl();

        if (currentURL.contains("simple-form-demo")) {
            System.out.println("URL Validation Passed");
        } else {
            System.out.println("URL Validation Failed");
        }

        // Create message variable
        String message = "Welcome to TestMu AI";

        // Enter message
        driver.findElement(By.id("user-message")).sendKeys(message);

        Thread.sleep(2000);

        // Click Get Checked Value button
        driver.findElement(By.id("showInput")).click();

        Thread.sleep(3000);

        // Capture displayed message
        String displayedMessage =
                driver.findElement(By.id("message")).getText();

        // Validate displayed message
        if (displayedMessage.equals(message)) {
            System.out.println("Message Validation Passed");
        } else {
            System.out.println("Message Validation Failed");
        }

        Thread.sleep(5000);

        // Close browser
        driver.quit();
    }
}