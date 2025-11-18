package com.juaracoding.swaglabs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import net.bytebuddy.description.annotation.AnnotationList.Empty;

import org.testng.Assert;

public class LoginTest4 {
    private WebDriver driver;

    @BeforeTest
    public void setUp() {
        // Inisialisasi WebDriver di sini
        // Contoh: driver = new ChromeDriver();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

    }

    /*
     * @Test
     * 
     * @Parameters({ "username", "password" })
     * public void loginSucceedWithValidCredential(String username, String password)
     * throws InterruptedException {
     * // Contoh:
     * Thread.sleep(3000);
     * driver.findElement(By.id("user-name")).sendKeys(username);
     * Thread.sleep(3000);
     * driver.findElement(By.id("password")).sendKeys(password);
     * Thread.sleep(3000);
     * driver.findElement(By.id("login-button")).click();
     * 
     * String[] path = driver.getCurrentUrl().split("/");
     * String expected = "/inventory.html";
     * String actual = "/" + path[path.length - 1];
     * 
     * Assert.assertEquals(expected, actual);
     * 
     * }
     */

    /* TC-LOGIN-004 */
    @Test(priority = 1)
    @Parameters({ "EmptyUsername", "EmptyPassword" })
    public void loginWithEmptyUsernameandPass(String EmptyUsername, String EmptyPassword) throws InterruptedException {
        Thread.sleep(3000);
        driver.findElement(By.id("user-name")).sendKeys(EmptyUsername);
        Thread.sleep(3000);
        driver.findElement(By.id("password")).sendKeys(EmptyPassword);
        Thread.sleep(3000);
        driver.findElement(By.id("login-button")).click();
    }

    /* TC-LOGIN-005 */
    @Test(priority = 2)
    @Parameters({ "Username", "EmptyPassword" })
    public void loginWithUsernameNotPassword(String Username, String EmptyPassword) throws InterruptedException {
        Thread.sleep(3000);
        driver.findElement(By.id("user-name")).sendKeys(Username);
        Thread.sleep(3000);
        driver.findElement(By.id("password")).sendKeys(EmptyPassword);
        Thread.sleep(3000);
        driver.findElement(By.id("login-button")).click();
    }
}
