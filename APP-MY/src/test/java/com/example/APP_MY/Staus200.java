package com.example.APP_MY;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Staus200 {
	
	    public static void main(String[] args) throws IOException, InterruptedException {
	        // 1️⃣ Set path to ChromeDriver
	        System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // 2️⃣ Read Excel file containing URLs
	        String excelPath = "/home/evolutionco/Downloads/Website_Links.xlsx";  // Update your file path
	        FileInputStream file = new FileInputStream(new String(excelPath));
	        XSSFWorkbook workbook = new XSSFWorkbook(file);
	        Sheet sheet = workbook.getSheetAt(0);

	        // Create new Excel to save results
	        XSSFWorkbook resultWorkbook = new XSSFWorkbook();
	        Sheet resultSheet = resultWorkbook.createSheet("Link Verification Results");

	        // Header
	        Row header = resultSheet.createRow(0);
	        header.createCell(0).setCellValue("Link Text");
	        header.createCell(1).setCellValue("URL");
	        header.createCell(2).setCellValue("HTTP Status");
	        header.createCell(3).setCellValue("Clickable");
	        header.createCell(4).setCellValue("Message");

	        int rowNum = 1;

	        // 3️⃣ Loop through Excel rows
	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row row = sheet.getRow(i);
	            if (row == null) continue;

	            String linkText = getCellValue(row.getCell(0));
	            String url = getCellValue(row.getCell(1));

	            if (url == null || !url.startsWith("http")) continue;

	            // Default values
	            int statusCode = -1;
	            String clickable = "No";
	            String message = "";

	            try {
	                // 4️⃣ Check HTTP response code
	                statusCode = getResponseCode(url);

	                // 5️⃣ Check clickability using Selenium
	                driver.get(url);
	                Thread.sleep(2000); // wait for page load

	                // Check if page title or body loaded
	                if (driver.getTitle() != null && !driver.getTitle().isEmpty()) {
	                    clickable = "Yes";
	                } else {
	                    clickable = "No";
	                    message = "Page opened but title is empty";
	                }

	                // 6️⃣ Log non-200 codes
	                if (statusCode != 200) {
	                    message = "❌ Invalid status code: " + statusCode;
	                }

	            } catch (Exception e) {
	                message = "⚠️ Exception: " + e.getMessage();
	            }

	            // 7️⃣ Write results to new Excel
	            Row resultRow = resultSheet.createRow(rowNum++);
	            resultRow.createCell(0).setCellValue(linkText);
	            resultRow.createCell(1).setCellValue(url);
	            resultRow.createCell(2).setCellValue(statusCode);
	            resultRow.createCell(3).setCellValue(clickable);
	            resultRow.createCell(4).setCellValue(message);

	            System.out.println(linkText + " → " + url + " → " + statusCode + " → " + clickable + " → " + message);
	        }

	        // 8️⃣ Save results to new Excel
	        String resultPath = "/home/evolutionco/Downloads/Link_Verification_Results.xlsx";
	        FileOutputStream out = new FileOutputStream(resultPath);
	        resultWorkbook.write(out);
	        out.close();
	        resultWorkbook.close();
	        workbook.close();
	        driver.quit();

	        System.out.println("\n✅ Verification complete! Results saved at: " + resultPath);
	    }

	    // Helper: get cell value safely
	    private static String getCellValue(Cell cell) {
	        if (cell == null) return null;
	        if (cell.getCellType() == CellType.STRING) return cell.getStringCellValue();
	        if (cell.getCellType() == CellType.NUMERIC) return String.valueOf(cell.getNumericCellValue());
	        return null;
	    }

	    // Helper: get HTTP status code
	    private static int getResponseCode(String linkUrl) {
	        try {
	            HttpURLConnection connection = (HttpURLConnection) new URL(linkUrl).openConnection();
	            connection.setRequestMethod("HEAD");
	            connection.setConnectTimeout(5000);
	            connection.setReadTimeout(5000);
	            connection.connect();
	            return connection.getResponseCode();
	        } catch (Exception e) {
	            return -1; // failed
	        }
	    }
	}


