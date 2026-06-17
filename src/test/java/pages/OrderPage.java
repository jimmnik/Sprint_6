package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static constants.TestConstants.WAIT_TIMEOUT;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    //Поле
    private static final By FIRST_NAME_INPUT = By.xpath("//input[@placeholder = '* Имя']");
    //Поле Фамилия
    private static final By LAST_NAME_INPUT = By.xpath("//input[@placeholder = '* Фамилия']");
    //Поле Адрес
    private static final By ADDRESS_INPUT = By.xpath("//input[@placeholder = '* Адрес: куда привезти заказ']");
    //Поле Телефон
    private static final By PHONE_INPUT = By.xpath("//input[@placeholder = '* Телефон: на него позвонит курьер']");
    //Поле Станция метро
    private static final By METRO_INPUT = By.xpath("//input[@placeholder = '* Станция метро']");
    // Кнопка Далее
    private static final By NEXT_BUTTON = By.xpath("//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM']");
    // Поле Даты
    private static final By DATE_INPUT = By.xpath("//input[@placeholder = '* Когда привезти самокат']");
    // Кнопка для открытия выпадающего списка длительности аренды
    private static final By RENTAL_PERIOD_INPUT = By.xpath("//span[@class = 'Dropdown-arrow']");
    // Выпадающий список длительности аренды
    private static final By DROP_DOWN_MENU = By.xpath("//div[@class ='Dropdown-menu']");
    // Поле для комментария
    private static final By COMMENT_INPUT = By.xpath("//input[@placeholder = 'Комментарий для курьера']");
    // Кнопка Заказать на странице "Про аренду"
    private static final By ORDER_BUTTON = By.xpath("//div[@class='Order_Buttons__1xGrp']//button[contains(text(), 'Заказать')]");
    // Модальное окно подтверждения заказа
    private static final By MODAL_WINDOW = By.xpath("//div[@class = 'Order_Modal__YZ-d3']");
    // Кнопка Да
    private static final By YES_BUTTON = By.xpath("//div[@class='Order_Modal__YZ-d3']//button[text()='Да']");

    public OrderPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
    }

    public void orderAboutRent(String date, String rentalPeriod, String color, String commentText) {
        driver.findElement(DATE_INPUT).sendKeys(date);
        driver.findElement(RENTAL_PERIOD_INPUT).click();
        wait.until(ExpectedConditions.attributeToBe(
                DROP_DOWN_MENU,
                "aria-expanded",
                "true"
        ));
        driver.findElement(By.xpath("//div[text()='" + rentalPeriod + "']")).click();
        driver.findElement(By.xpath("//label[text() = '" + color + "']")).click();
        driver.findElement(COMMENT_INPUT).sendKeys(commentText);
        driver.findElement(ORDER_BUTTON).click();
    }

    public String orderCompletion(){
        driver.findElement(YES_BUTTON).click();
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(MODAL_WINDOW)
        );
        return driver.findElement(MODAL_WINDOW).getText();
    }


    public void clickNextButton(){
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        NEXT_BUTTON
                )
        ).click();
    }

    public void metroStation(String metroStation) {
        driver.findElement(METRO_INPUT).click();
        driver.findElement(METRO_INPUT).sendKeys(metroStation);
        driver.findElement(
                By.xpath("//div[text()='" + metroStation + "']")
        ).click();
    }

    public void orderFormFilling(String firstName, String lastName, String deliveryAddress, String metroStation, String phoneNumber) {
        driver.findElement(FIRST_NAME_INPUT).sendKeys(firstName);
        driver.findElement(LAST_NAME_INPUT).sendKeys(lastName);
        driver.findElement(ADDRESS_INPUT).sendKeys(deliveryAddress);
        metroStation(metroStation);
        driver.findElement(PHONE_INPUT).sendKeys(phoneNumber);
    }

}
