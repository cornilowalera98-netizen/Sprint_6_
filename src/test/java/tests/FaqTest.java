package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FaqTest {

    WebDriver driver;
    HomePage homePage;

    // Создаю нужный браузер
    private WebDriver createDriver(String browser) {
        if (browser.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            return new FirefoxDriver();
        }
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }

    // Закрываю браузер после каждого теста
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Проверяю вопросы в Chrome и Firefox
    @ParameterizedTest(name = "{0}, вопрос №{1}")
    @CsvSource({
            "chrome, 0, 'Сутки — 400 рублей. Оплата курьеру — наличными или картой.'",
            "chrome, 1, 'Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.'",
            "chrome, 2, 'Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.'",
            "chrome, 3, 'Только начиная с завтрашнего дня. Но скоро станем расторопнее.'",
            "chrome, 4, 'Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.'",
            "chrome, 5, 'Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.'",
            "chrome, 6, 'Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.'",
            "chrome, 7, 'Да, обязательно. Всем самокатов! И Москве, и Московской области.'",
            "firefox, 0, 'Сутки — 400 рублей. Оплата курьеру — наличными или картой.'",
            "firefox, 1, 'Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.'",
            "firefox, 2, 'Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.'",
            "firefox, 3, 'Только начиная с завтрашнего дня. Но скоро станем расторопнее.'",
            "firefox, 4, 'Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.'",
            "firefox, 5, 'Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.'",
            "firefox, 6, 'Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.'",
            "firefox, 7, 'Да, обязательно. Всем самокатов! И Москве, и Московской области.'"
    })
    public void checkAnswerText(String browser, int index, String expectedAnswer) {
        driver = createDriver(browser);
        driver.manage().window().maximize();

        homePage = new HomePage(driver);
        homePage.open();
        homePage.closeCookieBanner();

        String actualAnswer = homePage.getAnswerText(index);
        assertEquals(expectedAnswer, actualAnswer, "Ответ не совпадает для вопроса №" + index + " в браузере " + browser);
    }
}
