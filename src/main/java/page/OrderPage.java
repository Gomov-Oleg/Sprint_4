package page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderPage {
    private WebDriver driver;

// Раздел заказа самоката "Для кого самокат"
    // Поле ввода имени
    private By nameInputField = By.xpath(".//input[@placeholder='* Имя']");

    // Поле ввода фамилии
    private By lastNameInputField = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле ввода адреса
    private By addressInputField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле ввода станции метро
    private By metroStationInputField = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле ввода номера телефона
    private By phoneNumberInputField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее"
    private By nextButtonOrder = By.xpath(".//*[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Далее']");

// Раздел заказа самоката "Про аренду"
    // Поле ввода даты начала аренды
    private By startDateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Поле выбора срока аренды
    private By leaseTermSelectionField = By.xpath(".//*[text()='* Срок аренды']");

    // Локатор "двое суток" поля выбора срока аренды
    private By twoDaysButton = By.xpath(".//*[text()='двое суток']");

    // Локатор "пятеро суток" поля выбора срока аренды
    private By fiveDaysButton = By.xpath(".//*[text()='пятеро суток']");

    // Чекбокс цвет самоката "чёрный жемчуг"
    private By blackPearlCheckbox = By.id("black");

    // Чекбокс цвет самоката "серая безысходность"
    private By grayHopelessnessCheckbox = By.id("grey");

    // Поле ввода комментария для курьера
    private By commentInputField = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать"
    private By orderButtonOrder = By.xpath(".//*[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");

// Раздел заказа самоката "Хотите оформить заказ?"
    // Кнопка "Да"
    private By yesButtonOrder = By.xpath(".//*[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Да']");

// Всплывающее окно с сообщением об успешном создании заказа
    private By windowSuccessfulOrder =  By.xpath(".//*[@class='Order_ModalHeader__3FDaJ' and text()='Заказ оформлен']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

// Методы
    // Ввести имя пользователя
    public void enterName(String name) {
        driver.findElement(nameInputField).sendKeys(name);
    }

    // Ввести фамилию пользователя
    public void enterLastName(String lastName) {
        driver.findElement(lastNameInputField).sendKeys(lastName);
    }

    // Ввести адрес пользователя
    public void enterAddress(String address) {
        driver.findElement(addressInputField).sendKeys(address);
    }

    // Ввести станцию метро
    public void enterMetroStation(String metroStation) {
        driver.findElement(metroStationInputField).sendKeys(metroStation + Keys.DOWN + Keys.ENTER);
    }

    // Ввести номер телефона пользователя
    public void enterPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberInputField).sendKeys(phoneNumber);
    }

    // Нажать кнопку "Далее"
    public void clickNextButtonOrder() {
        driver.findElement(nextButtonOrder).click();
    }

    // Ввести дату начала аренды
    public void enterStartDate(String date) {
        driver.findElement(startDateField).sendKeys(date + Keys.ENTER);
    }

    // Выбрать срок аренды (2 дня)
    public void chooseTwoDaysRental(){
        driver.findElement(leaseTermSelectionField).click();
        driver.findElement(twoDaysButton).click();
    }

    // Выбрать срок аренды (5 дней)
    public void chooseFiveDaysRental(){
        driver.findElement(leaseTermSelectionField).click();
        driver.findElement(fiveDaysButton).click();
    }
    // Выбрать цвет самоката (чёрный жемчуг)
    public void chooseBlackPearl(){
        driver.findElement(blackPearlCheckbox).click();
    }

    // Выбрать цвет самоката (серая безысходность)
    public void chooseGrayHopelessness(){
        driver.findElement(grayHopelessnessCheckbox).click();
    }

    // Ввести комментарий для курьера
    public void enterComment(String comment){
        driver.findElement(commentInputField).sendKeys(comment);
    }

    // Нажать на кнопку "Заказать"
    public void clickOrderButton(){
        driver.findElement(orderButtonOrder).click();
    }

    // Нажать на кнопку "Да"
    public void clickYesButton(){
        driver.findElement(yesButtonOrder).click();
    }

    // Проверить, что появилось всплывающее окно с сообщением об успешном создании заказа
    public WebElement getSuccessfulOrder(){
        WebElement successfulOrder = driver.findElement(windowSuccessfulOrder);
        return successfulOrder;
    }
}




