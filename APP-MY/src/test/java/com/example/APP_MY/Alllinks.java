package com.example.APP_MY;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alllinks {
	
	
	    public static void main(String[] args) throws IOException, InterruptedException {
	        // Set path to ChromeDriver
	        System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // 1️⃣ Open website
	        driver.get("https://www.giaindia.in"); // <-- Replace with your website

	        // 2️⃣ (Optional) Perform login if needed
	        /*
	        driver.findElement(By.name("email")).sendKeys("admin@evolutionco.com");
	        driver.findElement(By.name("password")).sendKeys("Admin@123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        Thread.sleep(3000); // wait for login
	        */

	        // 3️⃣ Get all <a> tags
	        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
	        System.out.println("Total links found: " + allLinks.size());

	        // 4️⃣ Create Excel workbook and sheet
	        Workbook workbook = new XSSFWorkbook();
	        Sheet sheet = workbook.createSheet("Website Links");

	        // Header Row
	        Row header = sheet.createRow(0);
	        header.createCell(0).setCellValue("Link Text");
	        header.createCell(1).setCellValue("URL");

	        // 5️⃣ Write each link to Excel
	        int rowNum = 1;
	        for (WebElement link : allLinks) {
	            String linkText = link.getText().trim();
	            String linkHref = link.getAttribute("href");

	            if (linkHref != null && !linkHref.isEmpty()) {
	                Row row = sheet.createRow(rowNum++);
	                row.createCell(0).setCellValue(linkText);
	                row.createCell(1).setCellValue(linkHref);
	            }
	        }

	        // 6️⃣ Save Excel file
	        String filePath = "/home/evolutionco/Downloads/Website_Links.xlsx"; // Change path if needed
	        FileOutputStream fileOut = new FileOutputStream(filePath);
	        workbook.write(fileOut);
	        fileOut.close();
	        workbook.close();

	        System.out.println("✅ Links saved to Excel: " + filePath);

	        // 7️⃣ Close browser
	        driver.quit();
	    }
	}



