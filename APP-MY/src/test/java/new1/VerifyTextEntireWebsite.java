package new1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTextEntireWebsite {

	
	

	 public static void main(String[] args) throws Exception {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        String baseUrl = "https://iastaging.legrand.co.in";

	        // Queue to store all links (duplicates allowed)
	        Queue<String> toVisit = new LinkedList<>();

	        // Start from homepage
	        toVisit.add(baseUrl + "/");

	        // Store ALL products including duplicates
	        List<String> allProducts = new ArrayList<>();

	        // Limit crawling to avoid endless loop (optional)
	        int maxPages = 300;  // increase if needed
	        int visitedCount = 0;

	        while (!toVisit.isEmpty() && visitedCount < maxPages) {
	            String url = toVisit.poll();
	            visitedCount++;

	            try {
	                driver.get(url);
	                Thread.sleep(2000);
	                System.out.println("🔍 Visiting: " + url);

	                // ================================
	                // 1️⃣ Extract product names (with duplicates)
	                // ================================
	                List<WebElement> products = driver.findElements(
	                        By.xpath("//*[self::h2 or self::h3 or self::h4][contains(text(),'pro') or contains(text(),'Pro') or contains(text(),'PRO')]")
	                );

	                for (WebElement p : products) {
	                    String name = p.getText().trim();
	                    if (!name.isEmpty()) {
	                        allProducts.add(name);
	                        System.out.println("➡ PRODUCT FOUND: " + name);
	                    }
	                }

	                // ================================
	                // 2️⃣ Collect internal links (ALLOW DUPLICATES)
	                // ================================
	                List<WebElement> anchors = driver.findElements(By.tagName("a"));
	                for (WebElement a : anchors) {
	                    String link = a.getAttribute("href");

	                    if (link == null) continue;
	                    if (!link.startsWith(baseUrl)) continue;   // only internal

	                    toVisit.add(link); // ✔ add duplicates
	                }

	            } catch (Exception e) {
	                System.out.println("⚠ Error loading: " + url);
	            }
	        }

	        driver.quit();

	        // ================================
	        // 📌 Final Output (Duplicates Included)
	        // ================================
	        System.out.println("\n===============================");
	        System.out.println("TOTAL PRODUCTS (WITH DUPLICATES): " + allProducts.size());
	        System.out.println("===============================");

	        for (String p : allProducts) {
	            System.out.println(p);
	        }
	    }
	
	
	}


