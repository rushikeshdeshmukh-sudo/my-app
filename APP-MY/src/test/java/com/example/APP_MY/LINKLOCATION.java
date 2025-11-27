package com.example.APP_MY;

import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LINKLOCATION {
	public static void main(String[] args) throws Exception {
	System.setProperty("webdriver.chrome.driver", "/home/evolutionco/Music/chromedriver-linux64/chromedriver");

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();

    String baseUrl = "https://www.legrand.co.in/";
    driver.get(baseUrl);
    Thread.sleep(3000);

    Workbook workbook = new XSSFWorkbook();
    Sheet sheet = workbook.createSheet("Link Report");

    // Header Row
    Row header = sheet.createRow(0);
    header.createCell(0).setCellValue("Page URL");
    header.createCell(1).setCellValue("Link Text");
    header.createCell(2).setCellValue("Target URL");
    header.createCell(3).setCellValue("HTTP Status");
    header.createCell(4).setCellValue("XPath / Section");
    header.createCell(5).setCellValue("Location (X,Y)");

    int rowIndex = 1;
    List<WebElement> links = driver.findElements(By.tagName("a"));

    System.out.println("🔗 Total links found: " + links.size());

    for (WebElement link : links) {
        String href = link.getAttribute("href");
        String linkText = link.getText().trim().replaceAll("\\s+", " ");
        if (href == null || href.isEmpty()) continue;

        // Get element location
        Point point = link.getLocation();
        String coordinates = "(" + point.getX() + "," + point.getY() + ")";

        // Try getting XPath or tag info
        String xpath = getXPath(driver, link);

        // Verify link
        String status = verifyLink(href);

        // Write to Excel
        Row row = sheet.createRow(rowIndex++);
        row.createCell(0).setCellValue(driver.getCurrentUrl());
        row.createCell(1).setCellValue(linkText);
        row.createCell(2).setCellValue(href);
        row.createCell(3).setCellValue(status);
        row.createCell(4).setCellValue(xpath);
        row.createCell(5).setCellValue(coordinates);

        if (status.startsWith("❌")) {
            System.err.println("❌ Broken: " + href + " at " + xpath);
        } else {
            System.out.println("✅ OK: " + href);
        }
    }

    String reportPath = "/home/evolutionco/Downloads/Link_Location_Report.xlsx";
    try (FileOutputStream fos = new FileOutputStream(reportPath)) {
        workbook.write(fos);
    }

    workbook.close();
    driver.quit();

    System.out.println("\n📊 Report saved at: " + reportPath);
}

// Helper: Verify HTTP link status
private static String verifyLink(String linkUrl) {
    try {
        URL url = new URL(linkUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        conn.setRequestMethod("GET");
        conn.connect();

        int code = conn.getResponseCode();
        String msg = conn.getResponseMessage();
        conn.disconnect();

        if (code >= 200 && code < 400)
            return "✅ " + code + " " + msg;
        else
            return "❌ " + code + " " + msg;
    } catch (Exception e) {
        return "⚠️ Error: " + e.getMessage();
    }
}

// Helper: Generate XPath for a WebElement
private static String getXPath(WebDriver driver, WebElement element) {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    return (String) js.executeScript(
            "function getPath(el){" +
                    "if (el.tagName=='HTML') return '/HTML';" +
                    "if (el===document.body) return '/HTML/BODY';" +
                    "var ix=0;" +
                    "var siblings=el.parentNode.childNodes;" +
                    "for (var i=0;i<siblings.length;i++){" +
                    " var sibling=siblings[i];" +
                    " if (sibling===el) return getPath(el.parentNode)+'/'+el.tagName+'['+(ix+1)+']';" +
                    " if (sibling.nodeType===1 && sibling.tagName===el.tagName) ix++;" +
                    "}" +
                    "}" +
                    "return getPath(arguments[0]).toLowerCase();", element);
}
}

