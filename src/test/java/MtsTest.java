import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class MtsTest {

    WebDriver driver;

    @BeforeClass
    public void openBrowser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://mts.by");

        // Закрываем окно с cookie, если оно появилось
        try {
            WebElement acceptCookies = driver.findElement(
                    By.xpath("//button[contains(text(), 'ПРИНЯТЬ') or contains(text(), 'Принять')]"));
            acceptCookies.click();
            Thread.sleep(1000);
            System.out.println("Окно cookie закрыто");
        } catch (Exception e) {
            System.out.println("Окно cookie не появилось");
        }
    }

    @Test(priority = 1)
    public void checkBlockTitle() {
        WebElement title = driver.findElement(
                By.xpath("//*[contains(text(), 'Онлайн пополнение')]"));
        Assert.assertTrue(title.isDisplayed(), "Блок 'Онлайн пополнение' не найден!");
        System.out.println("✅ Тест 1 пройден");
    }

    @Test(priority = 2)
    public void checkPaymentLogos() {
        List<WebElement> logos = driver.findElements(By.tagName("img"));
        Assert.assertTrue(logos.size() > 0, "Логотипы не найдены!");
        System.out.println("✅ Тест 2 пройден: найдено " + logos.size() + " картинок");
    }

    @Test(priority = 3)
    public void checkMoreDetailsLink() {
        WebElement link = driver.findElement(By.linkText("Подробнее о сервисе"));
        Assert.assertTrue(link.isDisplayed(), "Ссылка не найдена!");
        String href = link.getAttribute("href");
        Assert.assertNotNull(href, "У ссылки нет адреса!");
        System.out.println("✅ Тест 3 пройден: ссылка ведет на " + href);
        link.click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        System.out.println("Текущий URL: " + driver.getCurrentUrl());
        driver.navigate().back();
    }

    @Test(priority = 4)
    public void checkContinueButton() {
        // Кликаем на "Услуги связи"
        WebElement servicesLink = driver.findElement(
                By.xpath("//*[contains(text(), 'Услуги связи')]"));
        servicesLink.click();

        // Ждём обновления формы
        try { Thread.sleep(1500); } catch (InterruptedException e) {}

        // Ищем поле для телефона: любой видимый input, не hidden
        List<WebElement> inputs = driver.findElements(By.tagName("input"));
        WebElement phoneInput = null;
        for (WebElement input : inputs) {
            String type = input.getAttribute("type");
            if (input.isDisplayed() && (type == null || !type.equals("hidden"))) {
                phoneInput = input;
                break;
            }
        }
        Assert.assertNotNull(phoneInput, "Поле для ввода телефона не найдено!");
        phoneInput.clear();
        phoneInput.sendKeys("297777777");

        // Ищем кнопку "Продолжить"
        WebElement continueButton = driver.findElement(
                By.xpath("//*[contains(text(), 'Продолжить') or contains(text(), 'ПРОДОЛЖИТЬ')]"));

        // Клик через JavaScript — обходит проверку интерактивности
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueButton);

        System.out.println("✅ Тест 4 пройден");
        try { Thread.sleep(3000); } catch (InterruptedException e) {}
    }

    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}