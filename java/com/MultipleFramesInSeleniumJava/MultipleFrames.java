package com.MultipleFramesInSeleniumJava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Utility.Helper;

public class MultipleFrames {

    WebDriver driver;

    @Test
    public void Frames() throws Exception {

        driver = Helper.startBrowser("GC");

        driver.get("file:///Users/akhila/Desktop/IFrames/IFrames.html");
        Thread.sleep(10000);

        int totalnoofframes =
                driver.findElements(By.tagName("iframe")).size();

        System.out.println("Number of frames : " + totalnoofframes);

        driver.switchTo().frame("easycalculation");

        driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");

        driver.findElement(By.id("log_email"))
                .sendKeys("9100160493");

        driver.findElement(By.id("log_password"))
                .sendKeys("Reshma@9193");

        driver.findElement(By.xpath("//input[@name='log_submit']"))
                .click();

        String title = driver.getTitle();
        System.out.println(title);

        driver.switchTo().defaultContent();

        driver.get("file:///Users/akhila/Desktop/IFrames/IFrames.html");
        Thread.sleep(5000);

        driver.findElement(By.xpath("/html/body/a")).click();

        driver.get("https://www.selenium.dev/");

        Thread.sleep(5000);

        String title1 = driver.getTitle();
        System.out.println(title1);
        driver.get("file:///Users/akhila/Desktop/IFrames/IFrames.html");
        driver.switchTo().frame("My Store");

        driver.get("https://practicetestautomation.com/practice-test-login/");

        driver.findElement(By.id("username"))
                .sendKeys("student");

        driver.findElement(By.id("password"))
                .sendKeys("Password123");

        driver.findElement(By.xpath("//button[@id='submit']"))
                .click();

        String title3 = driver.getTitle();
        System.out.println(title3);
    }
}