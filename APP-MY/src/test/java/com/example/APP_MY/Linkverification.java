package com.example.APP_MY;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkverification {
	
		
	

	public static void main(String[] args) throws Exception {

        // 1️⃣ Launch Browser
        System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 2️⃣ Open Website
        String baseUrl = "https://www.legrand.co.in";  // Change to your site
        driver.get(baseUrl);

        Thread.sleep(3000); // wait for page to load

        // 3️⃣ Get all links from the website
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        Set<String> urls = new LinkedHashSet<>();

        for (WebElement link : allLinks) {
            String href = link.getAttribute("href");
            if (href != null && href.startsWith("http")) {
                urls.add(href);
            }
        }

        driver.quit();
        System.out.println("🔗 Total unique links found: " + urls.size());

        // 4️⃣ Write all links into Excel file
        String excelPath = "/home/evolutionco/Downloads/Extracted_Links.xlsx";
        File file = new File(excelPath);
        Workbook workbook;
        Sheet sheet;

        if (file.exists()) {
            FileInputStream fis = new FileInputStream(file);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheetAt(0);
        } else {
            workbook = new XSSFWorkbook();
            sheet = workbook.createSheet("Links");
        }

        // Create header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("URL");
        header.createCell(1).setCellValue("Status");

        int rowIndex = 1;
        for (String url : urls) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(url);
        }

        // Save URLs first
        try (FileOutputStream fos = new FileOutputStream(excelPath)) {
            workbook.write(fos);
        }

        System.out.println("✅ All links exported to Excel: " + excelPath);

        // 5️⃣ Verify each link’s HTTP status code and write result
        for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
            Row row = sheet.getRow(i);
            Cell urlCell = row.getCell(0);
            if (urlCell == null) continue;

            String url = urlCell.getStringCellValue().trim();
            if (url.isEmpty()) continue;

            String status = verifyLink(url);
            row.createCell(1).setCellValue(status);
            System.out.println(url + " --> " + status);
        }

        // 6️⃣ Save results back to Excel
        try (FileOutputStream fos = new FileOutputStream(excelPath)) {
            workbook.write(fos);
            workbook.close();
        }

        System.out.println("\n✅ Link verification complete! Results saved to Excel.");
    }

    // 7️⃣ Verify each link
    private static String verifyLink(String linkUrl) {
        try {
            URL url = new URL(linkUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            connection.setRequestMethod("GET");
            connection.connect();

            int responseCode = connection.getResponseCode();
            String responseMessage = connection.getResponseMessage();

            if (responseCode >= 200 && responseCode < 404) {
                return "✅ " + responseCode + " " + responseMessage;
            } else {
                return "❌ " + responseCode + " " + responseMessage;
            }
        } catch (Exception e) {
            return "⚠️ Error: " + e.getMessage();
        }
    }
	        
	    }
	




