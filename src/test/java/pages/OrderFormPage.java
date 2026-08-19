package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;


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
    private By colorBlack = By.xpath("//label[text()='чёрный жемчуг']");
    private By colorGrey = By.xpath("//label[text()='серая безысходность']");
    private By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");


    // ЛОКАТОРЫ ВСПЛЫВАЮЩИХ ОКОН


    private By yesButton = By.xpath("//div[contains(@class, 'Order_Modal')]//button[text()='Да']");
    private By modalHeader = By.xpath("//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Хотите оформить заказ')]");
    private By orderDoneText = By.xpath(
            "//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");


    // Конструктор
    public OrderFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    // МЕТОДЫ ШАГА 1


    public void enterName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }


    public void enterSurname(String surname) {
        driver.findElement(surnameInput).sendKeys(surname);
    }


    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }


    // Выбрать станцию метро
    public void selectMetro(String station) {
        WebElement metroField = wait.until(ExpectedConditions.elementToBeClickable(metroInput));
        metroField.click();
        metroField.sendKeys(station);


        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }


        metroField.sendKeys(Keys.ARROW_DOWN);
        metroField.sendKeys(Keys.ENTER);


        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
    }


    // Ввести номер телефона
    public void enterPhone(String phone) {
        WebElement phoneField = wait.until(ExpectedConditions.elementToBeClickable(phoneInput));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", phoneField);
        phoneField.clear();
        phoneField.sendKeys(phone);
    }


    // Нажать кнопку «Далее»
    public void clickNext() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }


    // МЕТОДЫ ШАГА 2


    // Ввести дату
    public void enterDate(String date) {
        WebElement field = driver.findElement(dateInput);
        field.click();
        field.sendKeys(date);
        field.sendKeys(Keys.ENTER);
    }


    // Выбрать срок аренды
    public void selectRentalPeriod(String period) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodDropdown));
        dropdown.click();


        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }


        By periodOption = By.xpath("//*[text()='" + period + "']");
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(periodOption));


        try {
            option.click();
        } catch (Exception e) {
            new Actions(driver).moveToElement(option).click().perform();
        }


        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
        }
    }


    // Выбрать чёрный цвет
    public void selectColorBlack() {
        WebElement checkbox = driver.findElement(colorBlack);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }


    // Выбрать серый цвет
    public void selectColorGrey() {
        WebElement checkbox = driver.findElement(colorGrey);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }


    // Ввести комментарий для курьера
    public void enterComment(String comment) {
        driver.findElement(commentInput).sendKeys(comment);
    }


    // Нажать кнопку «Заказать»
    public void clickOrder() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(orderButton));


        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);


        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
        }


        try {
            btn.click();
        } catch (Exception e) {
            try {
                new Actions(driver).moveToElement(btn).click().perform();
            } catch (Exception e2) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
            }
        }
    }


    // МЕТОДЫ ВСПЛЫВАЮЩИХ ОКОН


    // Проверить, что появилось модальное окно подтверждения заказа
    public boolean isOrderModalVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(modalHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    // Подтвердить заказ (кнопка «Да»)
    public void clickYes() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(yesButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }


    // Проверить, что появилось окно «Заказ оформлен»
    public boolean checkOrderDone() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(orderDoneText)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}