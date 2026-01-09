import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class OrderTest extends BaseTest {

// Тест, проверяющий заказ самоката через кнопку "Заказать" вверху страницы
@Test
    public void orderScooterTopOrderButton () {
    // Открыть сайт
    mainPage.openPage();
    // Проверить видимость кнопки куки
    if (mainPage.isDisplayedCoockies()) {
        // Нажать кнопку куки
        mainPage.clickCookieButton();
    }
    // Нажать на кнопку "Заказать" вверху страницы
    mainPage.clickTopOrderButton();
    // Шаг, который заполняет все поля раздела заказа самоката "Для кого самокат" и нажимает кнопку "Далее"
    orderPageSteps.fillUserDetailsOrder("Филипп", "Николаев", "Измайловский проезд, 5А", "Партизанская", "+79000000101", orderPage);
    // Ввести дату начала аренды
    orderPage.enterStartDate("05.01.2026");
    // Выбрать срок аренды (2 дня)
    orderPage.chooseTwoDaysRental();
    // Выбрать цвет самоката (чёрный жемчуг)
    orderPage.chooseBlackPearl();
    // Ввести комментарий для курьера
    orderPage.enterComment("Жду с нетерпением");
    // Нажать на кнопку "Заказать"
    orderPage.clickOrderButton();
    // Нажать на кнопку "Да"
    orderPage.clickYesButton();
    // Проверить, что появилось всплывающее окно с сообщением об успешном создании заказа
    assertTrue("Сообщение об успешном заказе не отображается", orderPage.getSuccessfulOrder().isDisplayed());
    }

// Тест, проверяющий заказ самоката через кнопку "Заказать" внизу страницы
@Test
public void orderScooterBottomOrderButton () {
    // Открыть сайт
    mainPage.openPage();
    // Проверить видимость кнопки куки
    if (mainPage.isDisplayedCoockies()) {
        // Нажать кнопку куки
        mainPage.clickCookieButton();
    }
    // Пролистать страницу до кнопки "Заказать" внизу страницы
    mainPage.scrollBottomOrderButton();
    // Нажать на кнопку "Заказать" внизу страницы
    mainPage.clickBottomOrderButton();
    // Шаг, который заполняет все поля раздела заказа самоката "Для кого самокат" и нажимает кнопку "Далее"
    orderPageSteps.fillUserDetailsOrder("Ярослав", "Кошкин", "Ленина, 58", "Библиотека имени Ленина", "+79992784567", orderPage);
    // Ввести дату начала аренды
    orderPage.enterStartDate("03.01.2026");
    // Выбрать срок аренды (5 дней)
    orderPage.chooseFiveDaysRental();
    // Выбрать цвет самоката (серая безысходность)
    orderPage.chooseGrayHopelessness();
    // Ввести комментарий для курьера
    orderPage.enterComment("Очень жду");
    // Нажать на кнопку "Заказать"
    orderPage.clickOrderButton();
    // Нажать на кнопку "Да"
    orderPage.clickYesButton();
    // Проверить, что появилось всплывающее окно с сообщением об успешном создании заказа
    assertTrue("Сообщение об успешном заказе не отображается", orderPage.getSuccessfulOrder().isDisplayed());
    }
}
