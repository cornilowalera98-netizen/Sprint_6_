package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;


public class HomePage {


    private WebDriver driver;
    private WebDriverWait wait;


    // URL главной страницы
    private static final String URL = "https://qa-scooter.education-services.ru/";

    // Локатор баннера с куки
    private By cookieBanner = By.cssSelector("div[class*='App_CookieConsent']");

    // Открыть главную страницу
    public void open() {
        driver.get(URL);
    }

    // ЛОКАТОРЫ ДЛЯ ЭЛЕМЕНТОВ ГЛАВНОЙ СТРАНИЦЫ

    // Кнопка «Заказать» в хэдере сайта
    private By orderButtonHeader = By.xpath("//div[contains(@class, 'Header_Nav')]//button[text()='Заказать']");

    // Кнопка «Заказать» в середине сайта
    private By orderButtonMain = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    // Заголовок раздела "Вопросы о важном"
    private By faqTitle = By.xpath("//div[contains(@class, 'Home_SubHeader')]");

    // Весь контейнер «Вопросы о важном»
    private By faqSection = By.xpath("//div[contains(@class, 'Home_FourPart')]");

    // Все вопросы аккордиона
    private By[] faqQuestions = {
            By.xpath("//*[text()='Сколько это стоит? И как оплатить?']"),
            By.xpath("//*[text()='Хочу сразу несколько самокатов! Так можно?']"),
            By.xpath("//*[text()='Как рассчитывается время аренды?']"),
            By.xpath("//*[text()='Можно ли заказать самокат прямо на сегодня?']"),
            By.xpath("//*[text()='Можно ли продлить заказ или вернуть самокат раньше?']"),
            By.xpath("//*[text()='Вы привозите зарядку вместе с самокатом?']"),
            By.xpath("//*[text()='Можно ли отменить заказ?']"),
            By.xpath("//*[text()='Я жизу за МКАДом, привезёте?']")
    };

    // Все ответы аккордиона
    private By[] answerTexts = {
            By.xpath("//*[contains(text(),'Сутки — 400 рублей')]"),
            By.xpath("//*[contains(text(),'один заказ — один самокат')]"),
            By.xpath("//*[contains(text(),'Отсчёт времени аренды начинается')]"),
            By.xpath("//*[contains(text(),'Только начиная с завтрашнего дня')]"),
            By.xpath("//*[contains(text(),'Пока что нет')]"),
            By.xpath("//*[contains(text(),'Самокат приезжает к вам с полной зарядкой')]"),
            By.xpath("//*[contains(text(),'Да, пока самокат не привезли')]"),
            By.xpath("//*[contains(text(),'Всем самокатов')]")
    };

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ВЗАИМОДЕЙСТВИЕ С КНОПКАМИ ЗАКАЗА

    // Клик по верхней кнопке «Заказать» (в хэдере)
    public void clickOrderButtonHeader() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(orderButtonHeader));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    // Клик по нижней кнопке «Заказать» (в середине страницы)
    public void clickOrderButtonMain() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(orderButtonMain));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    // ВЗАИМОДЕЙСТВИЕ С "ВОПРОСАМИ О ВАЖНОМ"

    // Получить текст заголовка раздела
    public String getFaqTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(faqTitle)).getText();
    }

    // Раскрыть вопросы о важном (0 — первый вопрос)
    public void clickQuestion(int index) {
        WebElement question = wait.until(ExpectedConditions.elementToBeClickable(faqQuestions[index]));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", question);
    }

    // Проверить, виден ли ответ на вопрос
    public boolean checkAnswer(int index) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(answerTexts[index])).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Убрать баннер с куки
    public void closeCookieBanner() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement banner = shortWait.until(
                    ExpectedConditions.presenceOfElementLocated(cookieBanner)
            );
            ((JavascriptExecutor) driver).executeScript("arguments[0].remove();", banner);
        } catch (Exception e) {
        }
    }
}
