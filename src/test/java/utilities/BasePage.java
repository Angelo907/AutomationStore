package utilities;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver){
        this.driver = driver;
    }
    protected WebElement find(By locator){
        return driver.findElement(locator);
    }
    protected List<WebElement> findAll(By locator){
        return driver.findElements(locator);
    }
    protected void waitForVisibility(By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    protected void waitForClickable(By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
    protected void type(By locator, String texto) {
        waitForVisibility(locator);
        find(locator).clear();
        find(locator).sendKeys(texto);
    }

    protected void click(By locator) {
        waitForClickable(locator);
        find(locator).click();
    }
    protected void hover(By locator) {
        Actions actions = new Actions(driver);
        actions.moveToElement(find(locator)).perform();
    }
    protected boolean isDisplayed(By locator) {
        try {
            waitForVisibility(locator);
            return find(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    protected By getLocatorByXPath(String xPath) {
        return By.xpath(xPath);
    }

    protected boolean isEnabled(By locator) {
        try {
            return find(locator).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
    protected String getText(By locator) {
        waitForVisibility(locator);
        return find(locator).getText().trim();
    }
    protected void validateElement(By locator) {

        Assertions.assertAll(
                () -> Assertions.assertTrue(isDisplayed(locator),
                        "Elemento no visible"),

                () -> Assertions.assertTrue(isEnabled(locator),
                        "Elemento no habilitado")
        );
    }
    public abstract void verifyPage();
}
