package com.demo.DemoQA;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
public class FormHomeTest extends BaseTest{
	 @Test(priority = 1)
	    public void verifyURL() {
		 System.out.println("Check the page URL");
	        String url = driver.getCurrentUrl();
	        System.out.println("Current URL is: " + url);
	        slow();
	        Assert.assertTrue(url.contains("demoqa.com/text-box"), "Incorrect URL: " + url);
	        System.out.println("URL contains demoqa.com/text-box");
	 }
}
