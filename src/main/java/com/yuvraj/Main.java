package com.yuvraj;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://giftypoint.com/");

        Thread.sleep(2000);
        WebElement element = driver.findElement(By.xpath("/html/body/nav[1]/div[2]/div/div[1]/div/ul/li/button"));
        element.click();
        Thread.sleep(1000);
        element.click();
        driver.findElement(By.xpath("/html/body/nav[1]/div[2]/div/div[2]/div[3]/div[1]/svg")).click();
        Thread.sleep(1000);
        driver.quit();
    }
}

