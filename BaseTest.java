package com.demo.DemoQA;

import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
public class BaseTest {
	 protected WebDriver driver;
	    protected WebDriverWait wait;

	    @BeforeMethod
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        System.out.println("Chrome browser launched and maximized");

	        driver.get("https://demoqa.com/automation-practice-form");
	        System.out.println("DemoQA Practice Form opened");
	    }

	    protected void scrollTo(WebElement element) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
	    }
	    protected void slow() {
	        try {
	            Thread.sleep(1500);   // 1500 ms = 1.5 seconds
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	            System.out.println("Browser closed");
	        }
	    }
}
