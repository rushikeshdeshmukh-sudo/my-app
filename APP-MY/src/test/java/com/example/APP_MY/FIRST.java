package com.example.APP_MY;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FIRST {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

        WebDriver driver = new ChromeDriver();
        driver.get("https://devops.evolutionco.in/nextgen/edit-staff/1053");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement emailField = driver.findElement(By.xpath("//input[@name='email']"));
        emailField.sendKeys("admin@evolutionco.com");

        // Enter password
        WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));
        passwordField.sendKeys("123456789");

        // Click Sign In
        WebElement signInButton = driver.findElement(By.xpath("//input[@type='submit']"));
        signInButton.click();


        
            // Open the URL
            driver.get("https://devops.evolutionco.in/nextgen/university/branch");

            // Wait a bit if needed (can be replaced with WebDriverWait)
            Thread.sleep(2000);
	}

}
