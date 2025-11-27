package new1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.LinkedList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class VerifyAllProductsOnSite {
	  public static void main(String[] args) throws Exception {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        String baseUrl = "https://iastaging.legrand.co.in";

	        // Queue for crawling pages
	        Queue<String> toVisit = new LinkedList<>();

	        // Sets to avoid duplicates
	        Set<String> visitedPages = new HashSet<>();
	        Set<String> uniqueProductLinks = new HashSet<>();

	        // Start from homepage
	        toVisit.add(baseUrl + "/");

	        int maxPages = 800;
	        int visitedCount = 0;

	        System.out.println("======= STARTING WEBSITE SCAN =======");

	        while (!toVisit.isEmpty() && visitedCount < maxPages) {

	            String url = toVisit.poll();

	            // Skip if page already visited
	            if (visitedPages.contains(url)) continue;
	            visitedPages.add(url);

	            visitedCount++;

	            try {
	                System.out.println("\n🔍 Visiting: " + url);

	                driver.get(url);
	                Thread.sleep(1500);

	                // 1️⃣ Collect PRODUCT links
	                List<WebElement> products = driver.findElements(
	                        By.xpath("//a[contains(@href,'product') or contains(@href,'Product')]")
	                );

	                for (WebElement p : products) {
	                    String link = p.getAttribute("href");
	                    if (link != null && link.startsWith(baseUrl)) {
	                        if (uniqueProductLinks.add(link)) { // only adds if not duplicate
	                            System.out.println("➡ Product Found: " + link);
	                        }
	                    }
	                }

	                // 2️⃣ Collect INTERNAL links to continue crawling
	                List<WebElement> anchors = driver.findElements(By.tagName("a"));

	                for (WebElement a : anchors) {
	                    String link = a.getAttribute("href");
	                    if (link == null) continue;
	                    if (!link.startsWith(baseUrl)) continue;
	                    if (link.contains("mailto:") || link.contains("tel:")) continue;

	                    if (!visitedPages.contains(link)) {
	                        toVisit.add(link);
	                    }
	                }

	            } catch (Exception e) {
	                System.out.println("⚠ Error loading: " + url);
	            }
	        }

	        // --------------------------------------
	        // 3️⃣ VERIFY each PRODUCT PAGE
	        // --------------------------------------
	        System.out.println("\n============= VERIFYING ALL PRODUCTS =============");

	        for (String productUrl : uniqueProductLinks) {

	            try {
	                System.out.println("\n🛒 Checking Product: " + productUrl);
	                driver.get(productUrl);

	                Thread.sleep(1200);

	                String source = driver.getPageSource().toUpperCase();

	                if (source.contains("OPTRIPRO")) {
	                    System.out.println("❌ WRONG TEXT FOUND (OPTRIPRO) ❌");
	                } else if (source.contains("OPTIPRO")) {
	                    System.out.println("✔ Correct text (OPTIPRO) found.");
	                } else {
	                    System.out.println("⚠ Neither OPTRIPRO nor OPTIPRO found.");
	                }

	            } catch (Exception e) {
	                System.out.println("⚠ Error checking product: " + productUrl);
	            }
	        }

	        driver.quit();

	        System.out.println("\n=============== SCAN COMPLETED ===============");
	        System.out.println("👉 Total Unique Product Pages: " + uniqueProductLinks.size());
	        System.out.println("👉 Total Unique Pages Scanned: " + visitedPages.size());
	    }
	}




