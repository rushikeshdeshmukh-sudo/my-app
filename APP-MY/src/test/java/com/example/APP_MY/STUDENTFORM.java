package com.example.APP_MY;

import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class STUDENTFORM {
	

	    
	   
	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 🔹 Step 1: Login to NXGN
        driver.get("https://stg-dbit.nxgnconnect.com/student-admission");

        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("admin@evolutionco.com");
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("123456789");
        driver.findElement(By.xpath("//input[@type='submit']")).click();

        // 🔹 Step 2: Navigate to Education Detail tab
        driver.get("https://stg-dbit.nxgnconnect.com/student-admission");
        WebElement educationTab = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'Education Detail')]")));
        educationTab.click();

        // 🔹 Step 3: Define valid upload file formats (no size limit)
        String basePath = Paths.get("testFiles").toAbsolutePath().toString() + "/";
        String[] validFiles = {
            "sample.pdf",
            "sample.jpg",
            "sample.png",
            "sample.jpeg"
        };

        // 🔹 Step 4: Find all file upload input elements on the Education Detail tab
        java.util.List<WebElement> fileInputs = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//input[@type='file']")));

        System.out.println("Found total upload fields: " + fileInputs.size());

        // 🔹 Step 5: Upload valid files one by one
        int index = 0;
        for (WebElement upload : fileInputs) {
            String filePath = basePath + validFiles[index % validFiles.length];
            upload.sendKeys(filePath);
            System.out.println("📁 Uploaded file: " + filePath);
            index++;
            Thread.sleep(800); // small delay for stability
        }

        // 🔹 Step 6: Optional – Try invalid file (if you want to test validation)
        WebElement invalidUpload = fileInputs.get(0);
        invalidUpload.sendKeys(basePath + "invalid.exe");
        System.out.println("❌ Tested invalid file upload");

        System.out.println("✅ All Education Detail file uploads done successfully!");
	}}

