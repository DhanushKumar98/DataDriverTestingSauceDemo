package com.base;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

	protected static WebDriver getDriver() {
		return tlDriver.get();
	}

	public static File file;

	protected static void launchBrowser(String browserName) {
		try {
			WebDriver driver = null;

			if (browserName.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
			}
			tlDriver.set(driver);
		} catch (Exception e) {
			e.printStackTrace();
		}
		getDriver().manage().window().maximize();
	}

	protected static void launchUrl(String url) {
		try {
			getDriver().get(url);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void quitBrowser() {
		getDriver().quit();
		tlDriver.remove();
	}

	protected static void implicitWait(int sec) {
		try {
			getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURS DURING IMPLICT WAIT");
		}
	}

	protected static void explicitWaitForVisibilityOfElement(WebElement element, int sec) {
		try {
			WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(sec));
			wait.until(ExpectedConditions.visibilityOf(element));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURS DURING EXPLICIT WAIT");
		}
	}

	protected static void explicitWaitForClickableOfElement(WebElement element, int sec) {
		try {
			WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(sec));
			wait.until(ExpectedConditions.elementToBeClickable(element));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURS DURING EXPLICIT WAIT CLICK");
		}
	}

	protected static void seleniumClick(WebElement element) {
		try {
			explicitWaitForClickableOfElement(element, 10);
			element.click();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURS DURING CLICK");
		}
	}

	protected static void sendkeys(WebElement element, String text) {
		try {
			explicitWaitForVisibilityOfElement(element, 10);
			element.click();
			implicitWait(3000);
			element.clear();
			implicitWait(3000);
			element.sendKeys(text);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURS DURING SENDKEYS");
		}
	}

}
