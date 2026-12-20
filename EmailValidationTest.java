package com.demo.DemoQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class EmailValidationTest extends BaseTest{
	@DataProvider(name = "emailCases")
    public Object[][] emailCases() {
        return new Object[][] {
            { "rahulgmail.com", false }
        };
    }

    @Test(dataProvider = "emailCases")
    public void validateEmailFormatOnSubmit(String emailValue, boolean expectedValid) {
    	System.out.println("Submit form with email: " + emailValue);
        driver.findElement(By.id("firstName")).sendKeys("Test");
        System.out.println("Entered first name: Test");
        slow();
        driver.findElement(By.id("lastName")).sendKeys("User");
        System.out.println("Entered last name: User");
        slow();
        driver.findElement(By.id("userEmail")).sendKeys(emailValue);
        System.out.println("Entered email: " + emailValue);
        slow();
        
        WebElement gender = driver.findElement(By.xpath("//label[text()='Male']"));
        scrollTo(gender);
        slow();
        gender.click();
        System.out.println("Selected gender: Male");
        slow();

        driver.findElement(By.id("userNumber")).sendKeys("9876543210");
        System.out.println("Entered mobile number: 9876543210");
        slow();

        WebElement submit = driver.findElement(By.id("submit"));
        scrollTo(submit);
        System.out.println("Clicking the Submit button...");
        submit.click();
        System.out.println("Submit button clicked");

        boolean modalAppeared = !driver.findElements(By.id("example-modal-sizes-title-lg")).isEmpty();
        System.out.println("Confirmation modal appeared: " + modalAppeared);
        if (expectedValid) {
            Assert.assertTrue(modalAppeared, "Expected submission modal for valid email: " + emailValue);
            System.out.println("PASSED: Form submitted for valid email " + emailValue);
        } else {
            Assert.assertFalse(modalAppeared, "Modal should not open for invalid email: " + emailValue);
            System.out.println("PASSED: Form blocked for invalid email " + emailValue);
        }
    }
}
