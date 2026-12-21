import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PaymentBlock {

    WebDriver driver;

    public PaymentBlock(WebDriver driver) {
        this.driver = driver;
    }

    By blockTitle = By.xpath("//*[contains(text(), 'Онлайн пополнение')]");
    By selectPay = By.id("pay");
    By connectionPhone = By.id("connection-phone");
    By connectionSum = By.id("connection-sum");
    By internetPhone = By.id("internet-phone");
    By instalmentScore = By.id("score-instalment");
    By arrearsScore = By.id("score-arrears");
    By logoVisa = By.cssSelector(".pay__partners img[alt='Visa']");
    By logoMasterCard = By.cssSelector(".pay__partners img[alt='MasterCard']");
    By logoBelkart = By.cssSelector(".pay__partners img[alt='Белкарт']");
    By logoKrok = By.cssSelector(".pay__partners img[alt='КРОК']");
    By cardButton = By.cssSelector("button[data-method='card']");

    public String getTitle() {
        return driver.findElement(blockTitle).getText();
    }

    public void selectService(String value) {
        new Select(driver.findElement(selectPay)).selectByValue(value);
    }

    public String getConnectionPhonePlaceholder() {
        return driver.findElement(connectionPhone).getAttribute("placeholder");
    }

    public String getInternetPhonePlaceholder() {
        return driver.findElement(internetPhone).getAttribute("placeholder");
    }

    public String getInstalmentPlaceholder() {
        return driver.findElement(instalmentScore).getAttribute("placeholder");
    }

    public String getArrearsPlaceholder() {
        return driver.findElement(arrearsScore).getAttribute("placeholder");
    }

    public boolean isLogoDisplayed(By logo) {
        return driver.findElement(logo).isDisplayed();
    }

    public By getLogoVisa() { return logoVisa; }
    public By getLogoMasterCard() { return logoMasterCard; }
    public By getLogoBelkart() { return logoBelkart; }
    public By getLogoKrok() { return logoKrok; }

    public void fillConnectionPhone(String phone) {
        driver.findElement(connectionPhone).sendKeys(phone);
    }

    public void fillConnectionSum(String sum) {
        driver.findElement(connectionSum).sendKeys(sum);
    }

    public void clickCardButton() {
        driver.findElement(cardButton).click();
    }
}