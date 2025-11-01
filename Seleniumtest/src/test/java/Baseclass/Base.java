package Baseclass;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;




public class Base {
    public static WebDriver driver;
    public static ExtentReports extent;
    public static ExtentTest test;


	// ------------------ BROWSER LAUNCH ------------------

	public static void browserLaunch() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	public static void edgebrowserLaunch() {
		WebDriverManager.edgedriver().setup();
		driver = new EdgeDriver();
		driver.manage().window().maximize();
	}

	public static void firefoxbrowserLaunch() {
		WebDriverManager.firefoxdriver().setup();
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
	}

	public static void loadUrl(String url) {
		driver.navigate().to(url);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}
    public static void getURL(String url) {
        driver.get(url);
    }
    public static void startReport(String reportName, String documentTitle, String browser, String environment, String testerName) {
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/" + reportName + ".html");

        reporter.config().setDocumentTitle(documentTitle);
        reporter.config().setReportName(reportName);
        reporter.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        // ✅ Add system/environment info
        extent.setSystemInfo("Browser", browser);
        extent.setSystemInfo("Environment", environment);
        extent.setSystemInfo("Tester", testerName);
    }
   

        public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) throws Exception {

            FileInputStream fis = new FileInputStream(filePath);
            Workbook wb = WorkbookFactory.create(fis);
            Sheet sheet = wb.getSheet(sheetName);
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(colNum);
            String data = cell.getStringCellValue();

            wb.close();
            fis.close();
            return data;
        }
    

    public static void endReport() 
        {
            extent.flush();
        }
    
    


    


	// ------------------ WAITS ------------------

    public static void implicitWait() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


	public static void visiblityWaitForDownload(String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));
		wait.until(ExpectedConditions.visibilityOf(getWebElementByXpath(xpath)));
	}

	public static void visiblityWait(String xpathh) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(getWebElementByXpath(xpathh)));
	}

	public static void waitForElementToBeClickable(String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
	}

	public static void waitForAlert() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
	}

	// ------------------ WINDOW HANDLES ------------------

	// ====== WINDOW & TAB HANDLING ======

	public static String mainWindow;

	// Store main (parent) tab                              
	public static void storeMainTab() {
	    mainWindow = driver.getWindowHandle();
	}

	// Switch to specific tab by index
	public static void switchToTab(int index) {
	    List<String> tabs = new ArrayList<>(driver.getWindowHandles());
	    driver.switchTo().window(tabs.get(index));
	}

	// Switch to last opened tab
	public static void switchToLastTab() {
	    List<String> tabs = new ArrayList<>(driver.getWindowHandles());
	    driver.switchTo().window(tabs.get(tabs.size() - 1));
	}

	// Switch back to main tab
	public static void switchToMainTab() {
	    driver.switchTo().window(mainWindow);
	}



	// ------------------ BASIC INFO ------------------

	public static String getUrl() {
		return driver.getCurrentUrl();
	}

	public static String getPageSource() {
		return driver.getPageSource();
	}

	public static String getTitle() {
		return driver.getTitle();
	}

	// ------------------ FIND ELEMENTS ------------------

	public static WebElement getWebElementById(String id) {
		return driver.findElement(By.id(id));
	}

	public static WebElement getWebElementByName(String name) {
		return driver.findElement(By.name(name));
	}

	public static WebElement getWebElementByClassName(String classname) {
		return driver.findElement(By.className(classname));
	}

	public static WebElement getWebElementByXpath(String xpath) {
		return driver.findElement(By.xpath(xpath));
	}

	public static WebElement getWebElementByCSS(String selector) {
		return driver.findElement(By.cssSelector(selector));
	}

	public static List<WebElement> getElementsByXpath(String xpath) {
		return driver.findElements(By.xpath(xpath));
	}

	// ------------------ DROPDOWN ------------------

	public static void selectByValue(WebElement ele, String value) {
		Select ss = new Select(ele);
		ss.selectByValue(value);
	}

	public static void selectByVisibleText(WebElement ele, String text) {
		Select ss = new Select(ele);
		ss.selectByVisibleText(text);
	}

	public static void selectByIndex(WebElement ele, int index) {
		Select ss = new Select(ele);
		ss.selectByIndex(index);
	}

	public static void printAllDropdownOptions(WebElement ele) {
		Select s = new Select(ele);
		for (WebElement option : s.getOptions()) {
			System.out.println(option.getText());
		}
	}

	// ------------------ ACTIONS (Mouse + Keyboard) ------------------

	public static void penDragAndDrop(WebElement from, int x, int y) {
		Actions ac = new Actions(driver);
		ac.dragAndDropBy(from, x, y).build().perform();
	}

	public static void moveToGivenPoint(WebElement from, int x, int y) {
		Actions action = new Actions(driver);
		action.clickAndHold(from);
		action.moveByOffset(x, y).build().perform();
		action.click();
	}

	public static void movetoAction(WebElement elem) {
		Actions ac = new Actions(driver);
		ac.moveToElement(elem).build().perform();
	}

	public static void doubleclickAction(WebElement eleme) {
		Actions ac = new Actions(driver);
		ac.doubleClick(eleme).build().perform();
	}

	public static void rightClickAction(WebElement element) {
		Actions ac = new Actions(driver);
		ac.contextClick(element).perform();
	}

	public static void pressEnter() {
		Actions a = new Actions(driver);
		a.sendKeys(Keys.ENTER).perform();
	}

	public static void pressTab() {
		Actions a = new Actions(driver);
		a.sendKeys(Keys.TAB).perform();
	}

	public static void pressEsc() {
		Actions a = new Actions(driver);
		a.sendKeys(Keys.ESCAPE).perform();
	}

	// ------------------ ALERT HANDLING ------------------

	public static void acceptAlert() {
		driver.switchTo().alert().accept();
	}

	public static void dismissAlert() {
		driver.switchTo().alert().dismiss();
	}

	public static String getAlertText() {
		return driver.switchTo().alert().getText();
	}

	public static void sendAlertText(String text) {
		driver.switchTo().alert().sendKeys(text);
	}

	// ------------------ FRAME HANDLING ------------------

	public static void switchToFrameByIndex(int index) {
		driver.switchTo().frame(index);
	}

	public static void switchToFrameByName(String name) {
		driver.switchTo().frame(name);
	}

	public static void switchToFrameByElement(WebElement element) {
		driver.switchTo().frame(element);
	}

	public static void switchToDefaultContent() {
		driver.switchTo().defaultContent();
	}

	// ------------------ JAVASCRIPT EXECUTOR ------------------

	public static void executeScripClick(WebElement exe) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", exe);
	}

	public static void executeScripScroll(WebElement scrl) {
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView(true);", scrl);
	}

	public static void executeScripScrollDown() {
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("window.scrollBy(0,500)");
	}

	public static void scrollToBottom() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	}

	public static void executeScripHighlighter(WebElement highlight) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].style.border='2px solid red'", highlight);
	}

	public static void executeScripHighlighterBgColor(WebElement highlightBg) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')",
				highlightBg);
	}

	// ------------------ SCREENSHOT ------------------

	public static void takeScreenshot(String fileName) {
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("./screenshots/" + fileName + ".png");
			FileUtils.copyFile(src, dest);
			System.out.println("Screenshot saved as: " + fileName + ".png");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ------------------ ELEMENT UTILITIES ------------------

	public static void clickElement(WebElement element) {
		element.click();
	}

	public static void enterText(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);
	}

	public static String getElementText(WebElement element) {
		return element.getText();
	}

	public static boolean isElementDisplayed(WebElement element) {
		return element.isDisplayed();
	}

	public static boolean isElementEnabled(WebElement element) {
		return element.isEnabled();
	}

	public static boolean isElementSelected(WebElement element) {
		return element.isSelected();
	}

	public static void clearText(WebElement element) {
		element.clear();
	}

	public static void printAllElementsText(String xpath) {
		List<WebElement> elements = driver.findElements(By.xpath(xpath));
		for (WebElement e : elements) {
			System.out.println(e.getText());
		}
	}

	// ------------------ NAVIGATION ------------------

	public static void navigateBack() {
		driver.navigate().back();
	}

	public static void navigateForward() {
		driver.navigate().forward();
	}

	public static void refreshPage() {
		driver.navigate().refresh();
	}

	public static void closeCurrentTab() {
		driver.close();
	}

	public static void quitBrowser() {
		driver.quit();
	}

	public static void printTitleAndUrl() {
		System.out.println("Title: " + driver.getTitle());
		System.out.println("URL: " + driver.getCurrentUrl());
	}
}
