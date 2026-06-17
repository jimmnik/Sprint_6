import constants.TestConstants;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import pages.ImportantQuestionsPage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;
import pages.OrderPage;
import enums.OrderButton;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class OrderTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome"); // chrome or firefox
        driver = WebDriverFactory.createDriver(browser);
        driver.manage().window().maximize();
        driver.get(TestConstants.BASE_URL);
    }

    @ParameterizedTest(name = "Проверка регистрации заказа с кнопки {0}")
    @MethodSource("orderFormData")
    public void shouldCreateOrder(OrderButton button, String firstName, String lastName, String deliveryAddress, String metroStation, String phoneNumber,
                                  String date, String rentalPeriod, String color, String comment, String expected) {
        // Arrange
        ImportantQuestionsPage page = new ImportantQuestionsPage(driver);
        OrderPage orderPage = new OrderPage(driver);
        // Act
        page.closeCookiesBanner();
        page.clickToOrderButton(button);
        orderPage.orderFormFilling(firstName, lastName, deliveryAddress, metroStation, phoneNumber);
        orderPage.clickNextButton();
        orderPage.orderAboutRent(date, rentalPeriod, color, comment);
        String actual = orderPage.orderCompletion();
        // Assert
        assertTrue(actual.contains(expected), "Сообщение об успешном заказе не найдено");
    }


    @AfterEach
    public void teardown() {
        // Закрытие браузера
        driver.quit();
    }

    private static Stream<Arguments> orderFormData() {
        return Stream.of(
                Arguments.of(OrderButton.BOTTOM, "Иван", "Иванов", "ул. Советская 1", "Преображенская площадь", "+79999999999", "10.06.2026", "сутки", "чёрный жемчуг", "Заполненный комментарий для курьера", "Заказ оформлен"),
                Arguments.of(OrderButton.TOP, "Петр", "Петров", "ул. Социалистическая 1", "Сокольники", "+7888888888", "11.06.2026", "двое суток", "серая безысходность", "Комментарий для курьера заполненный", "Заказ оформлен")
        );
    }
}