package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario2 {

    public static void main(String[] args) throws InterruptedException {

        // Open browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open website
        driver.get("https://www.testmuai.com/selenium-playground/");

        Thread.sleep(3000);

        // Click Drag & Drop Sliders
        driver.findElement(By.linkText("Drag & Drop Sliders")).click();

        Thread.sleep(3000);

        // Locate slider with default value 15
        WebElement slider =
                driver.findElement(By.xpath("(//input[@type='range'])[3]"));

        // Move slider using keyboard
        for (int i = 0; i < 80; i++) {
            slider.sendKeys(Keys.ARROW_RIGHT);
        }

        Thread.sleep(3000);

        // Get displayed value
        String value =
                driver.findElement(By.id("rangeSuccess")).getText();

        // Validate value
        if (value.equals("95")) {
            System.out.println("Slider Validation Passed");
        } else {
            System.out.println("Slider Validation Failed");
            System.out.println("Current Value: " + value);
        }

        Thread.sleep(5000);

        // Close browser
        driver.quit();
    }
}