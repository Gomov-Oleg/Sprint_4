package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {
    private WebDriver driver;

// Локаторы
    // кнопка "Да все привыкли"
    private By buttonCoockies = By.id("rcc-confirm-button");

    // кнопка "Заказать" вверху страницы
    private By topOrderButton = By.xpath(".//button[@class='Button_Button__ra12g']");

    // кнопка "Заказать" внизу страницы
    private By bottomOrderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    // Раздел "Вопросы о важном" - крайний вопрос
    private By eighthQuestion = By.id("accordion__heading-7");

    // Раздел "Вопросы о важном" - Общий класс для всех вопросов
    private By questionsButtons = By.className("accordion__heading");

    // Раздел "Вопросы о важном" - Общий класс для всех ответов
    private By answersButtons = By.className("accordion__panel");

    // URL сайта
    private String URL = "https://qa-scooter.praktikum-services.ru/";

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

// Методы
    // Открыть сайт
    public void openPage() {
        driver.get(URL);
    }

    // Возвращает True или False, в зависимости от того, появилась ли на экране кнопка Coockies с текстом "Да все привыкли"
    public boolean isDisplayedCoockies(){
        return driver.findElement(buttonCoockies).isDisplayed();
    }

    // Нажать на кнопку "Да все привыкли"
    public void clickCookieButton() {
        driver.findElement(buttonCoockies).click();
    }

    // Пролистать страницу до последнего вопроса в разделе "Вопросы о важном"
    public void scrollEndPage() {
        WebElement element = driver.findElement(eighthQuestion);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    // Пролистать страницу до кнопки "Заказать" внизу страницы
    public void scrollBottomOrderButton() {
        WebElement element = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    // Нажать на кнопку с вопросом (в параметре передаётся индекс для вопроса: 0 - 1-й вопрос, 1 - 2-й вопрос и т.д.)
    public void clickQuestionButton(int index) {
        driver.findElements(questionsButtons).get(index).click();
    }

    // Получить текст ответа на вопрос (в параметре передаётся индекс для ответа: 0 - ответ на 1-й вопрос, 1 - ответ на 2-й вопрос и т.д.)
    public String answerButton(int index) {
        return driver.findElements(answersButtons).get(index).getText();
            }

    // Нажать на кнопку "Заказать" вверху страницы
    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    // Нажать на кнопку "Заказать" внизу страницы
    public void clickBottomOrderButton() {
        driver.findElement(bottomOrderButton).click();
    }
}
