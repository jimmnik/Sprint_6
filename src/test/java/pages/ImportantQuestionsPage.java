package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import enums.OrderButton;

import java.time.Duration;

import static constants.TestConstants.WAIT_TIMEOUT;

public class ImportantQuestionsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;


    //Кнопка принятия куки
    private static final By COOKIE_BUTTON = By.id("rcc-confirm-button");
    // Кнопка "Заказать" сверху
    private static final By ORDER_TOP_BUTTON = By.xpath("//div[@class='Header_Nav__AGCXC']//button[@class='Button_Button__ra12g']");
    // Кнопка "Заказать" снизу
    private static final By ORDER_BOTTOM_BUTTON = By.xpath("//div[@class='Home_FinishButton__1_cWm']");
    // Локатор находит все вопросы для проверки количества вопросов на странице
    private static final By QUESTION_COUNT = By.xpath("//div[@data-accordion-component='AccordionItem']");

    public String getAnswerText(String questionText) {
        By question = By.xpath(".//div[text()='" + questionText + "']");
        WebElement questionElement = driver.findElement(question);

        scrollToElement(questionElement);
        wait.until(
                ExpectedConditions.elementToBeClickable(question)
        ).click();

        wait.until(ExpectedConditions.attributeToBe(
                question,
                "aria-expanded",
                "true"
        ));
        String idAnswer = questionElement.getAttribute("aria-controls");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id(idAnswer))
        );

        return driver.findElement(By.id(idAnswer)).getText();
    }

    public void closeCookiesBanner(){
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        COOKIE_BUTTON
                )
        ).click();
    }

        public long getQuestionsCount(){
        return driver.findElements(QUESTION_COUNT).size();
    }

    public void clickToOrderButton(OrderButton button) {
        if (button == OrderButton.BOTTOM){
            WebElement orderBottomButton = driver.findElement(ORDER_BOTTOM_BUTTON);
            scrollToElement(orderBottomButton);
            wait.until(
                    ExpectedConditions.visibilityOf(orderBottomButton)
            ).click();
        } else {
            driver.findElement(ORDER_TOP_BUTTON).click();
        }
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView();", element);
    }

    public ImportantQuestionsPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
    }
}
