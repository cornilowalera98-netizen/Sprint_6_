package tests;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.HomePage;


import static org.junit.jupiter.api.Assertions.assertTrue;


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
            "chrome, 0", "chrome, 1", "chrome, 2", "chrome, 3",
            "chrome, 4", "chrome, 5", "chrome, 6", "chrome, 7",
            "firefox, 0", "firefox, 1", "firefox, 2", "firefox, 3",
            "firefox, 4", "firefox, 5", "firefox, 6", "firefox, 7"
    })
    public void checkQuestion(String browser, int index) {
        driver = createDriver(browser);
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
        homePage.open();
        homePage.closeCookieBanner();


        homePage.clickQuestion(index);
        assertTrue(homePage.checkAnswer(index));
    }
}
