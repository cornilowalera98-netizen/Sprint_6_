package tests;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.HomePage;
import pages.OrderFormPage;


import java.util.stream.Stream;


import static org.junit.jupiter.api.Assertions.assertTrue;


public class OrderTest {


    WebDriver driver;
    HomePage homePage;
    OrderFormPage orderPage;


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


    // Данные для тестов: браузер + кнопка + цвет = 8 комбинаций
    private static Stream<Arguments> orderData() {
        return Stream.of(
                // Chrome — 4 теста
                Arguments.of("chrome", "header", "black"),
                Arguments.of("chrome", "header", "grey"),
                Arguments.of("chrome", "main", "black"),
                Arguments.of("chrome", "main", "grey"),
                // Firefox — 4 теста
                Arguments.of("firefox", "header", "black"),
                Arguments.of("firefox", "header", "grey"),
                Arguments.of("firefox", "main", "black"),
                Arguments.of("firefox", "main", "grey")
        );
    }


    // Один тест запускается 8 раз с разными данными
    @ParameterizedTest(name = "{0}: кнопка {1}, цвет {2}")
    @MethodSource("orderData")
    public void checkOrderCanBePlaced(String browser, String button, String color) {
        // Создаю нужный браузер
        driver = createDriver(browser);
        driver.manage().window().maximize();


        homePage = new HomePage(driver);
        orderPage = new OrderFormPage(driver);


        // Открываю страницу и закрываю баннер с куки
        homePage.open();
        homePage.closeCookieBanner();


        // Выбираю точку входа
        if (button.equals("header")) {
            homePage.clickOrderButtonHeader();
        } else {
            homePage.clickOrderButtonMain();
        }


        // Заполняю форму заказа
        fillOrderForm(color, browser);


        // Проверяю, что заказ оформился
        assertTrue(
                orderPage.checkOrderDone(),
                "Заказ не оформился в " + browser + " при клике на кнопку " + button
        );
    }


    // Заполняю всю форму заказа
    private void fillOrderForm(String color, String browser) {
        // Шаг 1 — личные данные
        orderPage.enterName("Валерия");
        orderPage.enterSurname("Корнилова");
        orderPage.enterAddress("ул. Кузнецкий мост, 13");
        orderPage.selectMetro("Кузнецкий мост");
        orderPage.enterPhone("89196904913");
        orderPage.clickNext();


        // Шаг 2 — аренда
        orderPage.enterDate("13.09.2026");
        orderPage.selectRentalPeriod("двое суток");


        // Выбираю цвет самоката
        if (color.equals("black")) {
            orderPage.selectColorBlack();
        } else {
            orderPage.selectColorGrey();
        }


        orderPage.enterComment("Позвоните заранее");


        // Шаг 3 — нажимаю кнопку "Заказать"
        orderPage.clickOrder();


        // Шаг 4 — проверяю, что появилось модальное окно подтверждения
        assertTrue(
                orderPage.isOrderModalVisible(),
                "Модальное окно подтверждения заказа не появилось в " + browser
        );


        // Шаг 5 — подтверждаю заказ
        orderPage.clickYes();
    }
}
