package com.example.APP_MY;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.openqa.selenium.WebDriver;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GIAReadExcelAndVerify {
	public static List<String> getUrlsFromExcel(String filePath) {
	    List<String> urlList = new ArrayList<>();

	    try {
	        FileInputStream fis = new FileInputStream(filePath);
	        XSSFWorkbook workbook = new XSSFWorkbook(fis);
	        XSSFSheet sheet = workbook.getSheetAt(0);

	        Iterator<Row> rowIterator = sheet.iterator();

	        while (rowIterator.hasNext()) {
	            Row row = rowIterator.next();

	            // URL in 2nd column (Column B)
	            Cell cell = row.getCell(1);

	            if (cell != null) {
	                urlList.add(cell.getStringCellValue().trim());
	            }
	        }

	        workbook.close();
	        fis.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return urlList;
	}

	public static void main(String[] args) throws Exception {

	    String filePath = "/home/evolutionco/Downloads/Website_Links.xlsx";

	    List<String> urls = getUrlsFromExcel(filePath);
	    System.out.println("URLs Loaded: " + urls.size());

	    WebDriver driver = new ChromeDriver();

	    for (String url : urls) {
	        System.out.println("Checking: " + url);

	        try {
	            driver.get(url);
	            Thread.sleep(2000);

	            // Check only header text, NOT inside URL
	            WebElement headerText = driver.findElement(
	                By.xpath("//*[contains(text(),'GIA India Laboratory Private Limited')]")
	            );

	            if (headerText.isDisplayed()) {
	                System.out.println("PASS: Header text found on → " + url);
	            }

	        } catch (Exception e) {
	            System.out.println("FAIL: Header text NOT found on → " + url);
	        }
	    }
	    }
            }
        

