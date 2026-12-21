import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PaymentModal {

    WebDriver driver;
    WebDriverWait wait;

    public PaymentModal(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By iframe = By.cssSelector("iframe.payment-widget-iframe");
    By totalAmount = By.cssSelector(".pay-description__cost span");
    By descriptionText = By.cssSelector(".pay-description__text span");
    By cardNumberLabel = By.xpath("//label[contains(text(), 'Номер карты')]");
    By expirationLabel = By.xpath("//label[contains(text(), 'Срок действия')]");
    By cvcLabel = By.xpath("//label[contains(text(), 'CVC')]");
    By holderLabel = By.xpath("//label[contains(text(), 'Имя и фамилия на карте')]");
    By cardBrands = By.cssSelector(".cards-brands img");
    By payButton = By.cssSelector("button[type='submit']");

    public void switchToModal() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe));
    }

    public void switchToDefault() {
        driver.switchTo().defaultContent();
    }

    public String getTotalAmount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmount)).getText();
    }

    public String getDescriptionText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionText)).getText();
    }

    public String getCardNumberLabel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cardNumberLabel)).getText();
    }

    public String getExpirationLabel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(expirationLabel)).getText();
    }

    public String getCvcLabel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cvcLabel)).getText();
    }

    public String getHolderLabel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(holderLabel)).getText();
    }

    public int getCardBrandsCount() {
        List<WebElement> brands = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cardBrands));
        return brands.size();
    }

    public String getPayButtonText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(payButton)).getText();
    }
}