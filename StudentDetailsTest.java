package com.demo.DemoQA;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class StudentDetailsTest extends BaseTest {
	@Test(priority = 1)
    public void enterNameAndEmail() {
		System.out.println("Enter first name, last name and email");
        WebElement firstName = driver.findElement(By.id("firstName"));
        WebElement lastName = driver.findElement(By.id("lastName"));
        WebElement email = driver.findElement(By.id("userEmail"));

        firstName.sendKeys("Rahul");
        System.out.println("Entered first name: Rahul");
        slow();
        lastName.sendKeys("Sharma");
        System.out.println("Entered last name: Sharma");
        slow();
        email.sendKeys("rahul.sharma@example.com");
        System.out.println("Entered email: rahul.sharma@example.com");
        slow();
        
        Assert.assertEquals(firstName.getAttribute("value"), "Rahul");
        Assert.assertEquals(lastName.getAttribute("value"), "Sharma");
        Assert.assertEquals(email.getAttribute("value"), "rahul.sharma@example.com");
        System.out.println("All three fields show the typed values");
	}

    @Test(priority = 2)
    public void selectGenderAndMobile() {
        WebElement maleLabel = driver.findElement(By.xpath("//label[text()='Male']"));
        scrollTo(maleLabel);
        slow();
        maleLabel.click();
        System.out.println("Selected gender: Male");
        slow();

        WebElement mobile = driver.findElement(By.id("userNumber"));
        mobile.sendKeys("9876543210");
        System.out.println("Entered mobile number: 9876543210");
        slow();

        Assert.assertEquals(mobile.getAttribute("value"), "9876543210");
        System.out.println("Mobile field shows 9876543210");
    }

    @Test(priority = 3)
    public void selectHobbyAndAddress() {
    	System.out.println("Select hobby and enter address");
        WebElement sportsLabel = driver.findElement(By.xpath("//label[text()='Sports']"));
        scrollTo(sportsLabel);
        slow();
        sportsLabel.click();
        System.out.println("Selected hobby: Sports");
        slow();
        
        WebElement address = driver.findElement(By.id("currentAddress"));
        address.sendKeys("Civil Lines, Nagpur");
        System.out.println("Entered address: Civil Lines, Nagpur");
        slow();

        Assert.assertEquals(address.getAttribute("value"), "Civil Lines, Nagpur");
        System.out.println("Address field shows the typed address");
    }
}
