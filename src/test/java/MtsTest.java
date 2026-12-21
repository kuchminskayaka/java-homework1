import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Attachment;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class MtsTest {

    WebDriver driver;
    PaymentBlock paymentBlock;
    PaymentModal paymentModal;

    @BeforeClass
    public void openBrowser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://mts.by");
        paymentBlock = new PaymentBlock(driver);
        paymentModal = new PaymentModal(driver);

        try {
            driver.findElement(By.xpath("//button[contains(text(), 'ПРИНЯТЬ') or contains(text(), 'Принять')]")).click();
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Окно cookie не появилось");
        }
    }

    @Test(priority = 1)
    public void checkBlockTitle() {
        String title = paymentBlock.getTitle();
        System.out.println("Заголовок блока: " + title);
        Assert.assertTrue(title.toLowerCase().contains("онлайн пополнение"), "Заголовок не найден");
        System.out.println("✅ Название блока проверено");
    }

    @Test(priority = 2)
    public void checkLogos() {
        Assert.assertTrue(paymentBlock.isLogoDisplayed(paymentBlock.getLogoVisa()));
        Assert.assertTrue(paymentBlock.isLogoDisplayed(paymentBlock.getLogoMasterCard()));
        Assert.assertTrue(paymentBlock.isLogoDisplayed(paymentBlock.getLogoBelkart()));
        Assert.assertTrue(paymentBlock.isLogoDisplayed(paymentBlock.getLogoKrok()));
        System.out.println("✅ Логотипы платёжных систем проверены");
    }

    @Test(priority = 3)
    public void checkPlaceholdersForAllServices() {
        paymentBlock.selectService("Услуги связи");
        Assert.assertEquals(paymentBlock.getConnectionPhonePlaceholder(), "Номер телефона");

        paymentBlock.selectService("Домашний интернет");
        Assert.assertEquals(paymentBlock.getInternetPhonePlaceholder(), "Номер абонента");

        paymentBlock.selectService("Рассрочка");
        Assert.assertEquals(paymentBlock.getInstalmentPlaceholder(), "Номер счета на 44");

        paymentBlock.selectService("Задолженность");
        Assert.assertEquals(paymentBlock.getArrearsPlaceholder(), "Номер счета на 2073");

        System.out.println("✅ Плейсхолдеры всех вариантов проверены");
    }

    @Test(priority = 4)
    public void checkConnectionPayment() throws InterruptedException {
        try {
            driver.findElement(By.xpath("//button[contains(text(), 'ПРИНЯТЬ') or contains(text(), 'Принять')]")).click();
            Thread.sleep(500);
        } catch (Exception e) {}

        paymentBlock.selectService("Услуги связи");
        Thread.sleep(500);
        paymentBlock.fillConnectionPhone("297777777");
        Thread.sleep(500);
        paymentBlock.fillConnectionSum("10");
        Thread.sleep(1000);

        WebElement cardBtn = driver.findElement(By.cssSelector("button[data-method='card']"));
        cardBtn.click();

        try {
            paymentModal.switchToModal();
        } catch (Exception e) {
            System.out.println("Первая попытка не удалась, пробуем ещё раз...");
            cardBtn.click();
            paymentModal.switchToModal();
        }

        Assert.assertTrue(paymentModal.getTotalAmount().contains("10.00 BYN"), "Сумма не отображается");
        Assert.assertTrue(paymentModal.getDescriptionText().contains("375297777777"), "Номер не отображается");

        Assert.assertTrue(paymentModal.getCardNumberLabel().contains("Номер карты"));
        Assert.assertTrue(paymentModal.getExpirationLabel().contains("Срок действия"));
        Assert.assertTrue(paymentModal.getCvcLabel().contains("CVC"));
        Assert.assertTrue(paymentModal.getHolderLabel().contains("Имя и фамилия на карте"));

        Assert.assertTrue(paymentModal.getCardBrandsCount() > 0, "Иконки платёжных систем не найдены");
        Assert.assertTrue(paymentModal.getPayButtonText().contains("10.00 BYN"), "Кнопка оплаты не содержит сумму");

        takeScreenshot();

        paymentModal.switchToDefault();

        System.out.println("✅ Окно оплаты проверено");
    }

    @Attachment(value = "Скриншот окна оплаты", type = "image/png")
    public byte[] takeScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @AfterClass
    public void closeBrowser() {
        if (driver != null) driver.quit();
    }
}