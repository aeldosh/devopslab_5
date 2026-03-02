package com.example;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdditionTest {

    @Test
    public void openGoogle() {

        // Launch Edge browser
       WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://www.google.com");

        // Print page title
        System.out.println("Title: " + driver.getTitle());

        // Close browser
        driver.quit();
    }
}