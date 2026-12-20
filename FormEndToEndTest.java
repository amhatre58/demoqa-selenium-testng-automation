package com.demo.DemoQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormEndToEndTest extends BaseTest{
	@Test
    public void completeStudentRegistrationFlow() {
        System.out.println("Complete student registration");
        driver.findElement(By.id("firstName")).sendKeys("Ananya");
        System.out.println("Entered first name: Ananya");
        slow();
        driver.findElement(By.id("lastName")).sendKeys("Deshmukh");
        System.out.println("Entered last name: Deshmukh");
        slow();
        driver.findElement(By.id("userEmail")).sendKeys("ananya.d@example.com");
        System.out.println("Entered email: ananya.d@example.com");
        slow();

        WebElement femaleLabel = driver.findElement(By.xpath("//label[text()='Female']"));
        scrollTo(femaleLabel);
        slow();
        femaleLabel.click();
        System.out.println("Selected gender: Female");
        slow();

        driver.findElement(By.id("userNumber")).sendKeys("9123456789");
        System.out.println("Entered mobile number: 9123456789");
        slow();

        WebElement readingLabel = driver.findElement(By.xpath("//label[text()='Reading']"));
        scrollTo(readingLabel);
        slow();
        readingLabel.click();
        System.out.println("Selected hobby: Reading");
        slow();

        driver.findElement(By.id("currentAddress")).sendKeys("Dharampeth, Nagpur");
        System.out.println("Entered address: Dharampeth, Nagpur");
        slow();

        WebElement submitBtn = driver.findElement(By.id("submit"));
        scrollTo(submitBtn);
        slow();
        System.out.println("Clicking the Submit button...");
        submitBtn.click();
        System.out.println("Submit button clicked");
        slow();

        WebElement modalTitle = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg"))
        );
        System.out.println("Confirmation modal title: " + modalTitle.getText());
        Assert.assertEquals(modalTitle.getText(), "Thanks for submitting the form");

        String modalBody = driver.findElement(By.cssSelector(".table-responsive")).getText();
        Assert.assertTrue(modalBody.contains("Ananya Deshmukh"));
        Assert.assertTrue(modalBody.contains("ananya.d@example.com"));
        Assert.assertTrue(modalBody.contains("9123456789"));
        System.out.println("Modal shows name, email and mobile");
    }
}
