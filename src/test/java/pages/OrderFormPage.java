package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderFormPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ЛОКАТОРЫ ШАГА 1 (личные данные)
    private By nameInput = By.xpath("//input[@placeholder='* Имя']");
    private By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    private By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroInput = By.xpath("//input[@placeholder='* Станция метро']");
    private By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath("//button[text()='Далее']");

    // ЛОКАТОРЫ ШАГА 2 (аренда)
    private By dateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private By rentalPeriodDropdown = By.className("Dropdown-root");
    private By colorBlack = By.xpath("//div[contains(@class, 'Order_Checkboxes')]//label[contains(., 'чёрный жемчуг')]");
    private By colorGrey = By.xpath("//div[contains(@class, 'Order_Checkboxes')]//label[contains(., 'серая безысходность')]");

    private By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");

    // ЛОКАТОРЫ ВСПЛЫВАЮЩИХ ОКОН
    private By yesButton = By.xpath("//div[contains(@class, 'Order_Modal')]//button[text()='Да']");
    private By modalHeader = By.xpath("//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Хотите оформить заказ')]");
    private By orderDoneText = By.xpath("//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    public OrderFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // МЕТОДЫ ШАГА 1
    public void enterName(String name) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        field.clear();
        field.sendKeys(name);
    }

    public void enterSurname(String surname) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(surnameInput));
        field.clear();
        field.sendKeys(surname);
    }

    public void enterAddress(String address) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput));
        field.clear();
        field.sendKeys(address);
    }

    public void selectMetro(String station) {
        WebElement metroField = wait.until(ExpectedConditions.elementToBeClickable(metroInput));
        metroField.click();
        metroField.clear();
        metroField.sendKeys(station);

        // Ждем появления выпадающего списка
        By optionLocator = By.cssSelector(".select-search__option");
        wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));

        // Находим нужную опцию и кликаем обычным кликом (это надежно активирует React-события)
        List<WebElement> options = driver.findElements(optionLocator);
        for (WebElement option : options) {
            if (option.getText().toLowerCase().contains(station.toLowerCase())) {
                wait.until(ExpectedConditions.elementToBeClickable(option)).click();
                return;
            }
        }
        throw new RuntimeException("Станция метро '" + station + "' не найдена в выпадающем списке");
    }

    public void enterPhone(String phone) {
        WebElement phoneField = wait.until(ExpectedConditions.elementToBeClickable(phoneInput));
        phoneField.click();
        phoneField.clear();
        phoneField.sendKeys(phone);
    }

    public void clickNext() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        btn.click();
    }

    // МЕТОДЫ ШАГА 2
    public void enterDate(String date) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(dateInput));
        field.clear();
        field.sendKeys(date);
        field.sendKeys(Keys.ENTER);
    }

    public void selectRentalPeriod(String period) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodDropdown));
        dropdown.click();

        By periodOption = By.xpath("//div[contains(@class, 'Dropdown-option') and text()='" + period + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(periodOption));
        option.click();
    }

    public void selectColorBlack() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(colorBlack));
        checkbox.click();
    }

    public void selectColorGrey() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(colorGrey));
        checkbox.click();
    }

    public void enterComment(String comment) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(commentInput));
        field.clear();
        field.sendKeys(comment);
    }

    public void clickOrder() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(orderButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        btn.click();
    }

    // МЕТОДЫ ВСПЛЫВАЮЩИХ ОКОН
    public boolean isOrderModalVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modalHeader)).isDisplayed();
    }

    public void clickYes() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(yesButton));
        btn.click();
    }

    public boolean checkOrderDone() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderDoneText)).isDisplayed();
    }
}
