package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;


    // URL главной страницы
    private static final String URL = "https://qa-scooter.education-services.ru/";

    // Локатор баннера с куки
    private By cookieBanner = By.cssSelector("div[class*='App_CookieConsent']");

    // ЛОКАТОРЫ ДЛЯ ЭЛЕМЕНТОВ ГЛАВНОЙ СТРАНИЦЫ
    // Кнопка «Заказать» в хэдере сайта
    private By orderButtonHeader = By.xpath("//div[contains(@class, 'Header_Nav')]//button[text()='Заказать']");

    // Кнопка «Заказать» в середине сайта
    private By orderButtonMain = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    // Заголовок раздела "Вопросы о важном"
    private By faqTitle = By.xpath("//div[contains(@class, 'Home_SubHeader')]");

    // Все кнопки вопросов аккордиона (универсальный локатор, без текста)
    private By faqButtons = By.cssSelector("[data-accordion-component='AccordionItemButton']");

    // Все панели с ответами аккордиона (универсальный локатор, без текста)
    private By answerPanels = By.cssSelector("[data-accordion-component='AccordionItemPanel']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Открываю главную страницу
    public void open() {
        driver.get(URL);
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

    // Раскрыть вопрос по его порядковому номеру (0 — первый вопрос)
    public void clickQuestion(int index) {
        // Нахожу все кнопки вопросов на странице
        List<WebElement> questions = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(faqButtons));
        // Беру нужную кнопку по индексу
        WebElement question = questions.get(index);
        // Скроллю к ней и кликаю
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", question);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", question);
    }

    // Раскрыть вопрос и получить полный текст ответа
    public String getAnswerText(int index) {
        // Нахожу все кнопки вопросов и кликаю по нужной
        List<WebElement> questions = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(faqButtons));
        WebElement questionButton = questions.get(index);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", questionButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", questionButton);

        // Нахожу все панели ответов в DOM (они есть, даже если скрыты)
        List<WebElement> panels = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(answerPanels));

        // Беру нужную панель по тому же индексу
        WebElement targetPanel = panels.get(index);

        // Жду, пока эта панель станет видимой (аккордеон раскрылся)
        wait.until(ExpectedConditions.visibilityOf(targetPanel));

        // Возвращаю текст из тега <p> внутри этой панели
        return targetPanel.findElement(By.tagName("p")).getText().trim();
    }

    // Убрать баннер с куки
    public void closeCookieBanner() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement banner = shortWait.until(ExpectedConditions.presenceOfElementLocated(cookieBanner));
            ((JavascriptExecutor) driver).executeScript("arguments[0].remove();", banner);
        } catch (Exception e) {
        }
    }
}
