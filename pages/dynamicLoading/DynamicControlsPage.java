package pages.dynamicLoading;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicControlsPage {
    WebDriver driver;
    WebDriverWait wait;
    By titleOfPage = By.cssSelector(".example > h4");
    String expectedTitleOfPage = "Dynamic Controls";
    By checkbox = By.cssSelector("#checkbox-example input[type='checkbox']");
    By removeAddButton = By.cssSelector("#checkbox-example button");
    By inputField = By.cssSelector("#input-example input");
    By enableDisableButton = By.cssSelector("#input-example button");
    By message = By.id("message");
    String expectedRemovedMessage = "It's gone!";
    String expectedAddedMessage = "It's back!";
    String expectedEnabledMessage = "It's enabled!";
    String expectedDisabledMessage = "It's disabled!";
    WebElement removedCheckbox;

    public DynamicControlsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String getActualTitleOfPage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(titleOfPage)).getText();
    }

    public String getExpectedTitleOfPage(){
        return expectedTitleOfPage;
    }

    public void clickOnCheckbox(){
        wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
    }

    public boolean isCheckboxSelected(){
        return driver.findElement(checkbox).isSelected();
    }

    public void clickOnRemoveButton(){
        removedCheckbox = driver.findElement(checkbox);
        wait.until(ExpectedConditions.elementToBeClickable(removeAddButton)).click();
    }

    public void clickOnAddButton(){
        wait.until(ExpectedConditions.elementToBeClickable(removeAddButton)).click();
    }

    public boolean isCheckboxRemoved(){
        return wait.until(ExpectedConditions.stalenessOf(removedCheckbox));
    }

    public boolean isCheckboxAdded(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkbox)).isDisplayed();
    }

    public void clickOnEnableButton(){
        wait.until(ExpectedConditions.elementToBeClickable(enableDisableButton)).click();
    }

    public void clickOnDisableButton(){
        wait.until(ExpectedConditions.elementToBeClickable(enableDisableButton)).click();
    }

    public boolean isInputEnabled(){
        return wait.until(ExpectedConditions.elementToBeClickable(inputField)).isEnabled();
    }

    public boolean isInputDisabled(){
        return wait.until(ExpectedConditions.not(ExpectedConditions.elementToBeClickable(inputField)));
    }

    public void enterText(String text){
        wait.until(ExpectedConditions.elementToBeClickable(inputField)).sendKeys(text);
    }

    public String getInputValue(){
        return driver.findElement(inputField).getAttribute("value");
    }

    public String getActualMessage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(message)).getText();
    }

    public String getExpectedRemovedMessage(){
        return expectedRemovedMessage;
    }

    public String getExpectedAddedMessage(){
        return expectedAddedMessage;
    }

    public String getExpectedEnabledMessage(){
        return expectedEnabledMessage;
    }

    public String getExpectedDisabledMessage(){
        return expectedDisabledMessage;
    }
}
