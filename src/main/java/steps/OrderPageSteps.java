package steps;

import org.openqa.selenium.WebDriver;
import page.OrderPage;


public class OrderPageSteps {
    WebDriver driver;

    public OrderPageSteps(WebDriver driver) {
        this.driver = driver;
    }

    // Шаг, который заполняет все поля раздела заказа самоката "Для кого самокат" и нажимает кнопку "Далее"
    public void fillUserDetailsOrder(String name, String lastName, String address, String metroStation, String phoneNumber, OrderPage orderPage) {
        orderPage.enterName(name);
        orderPage.enterLastName(lastName);
        orderPage.enterAddress(address);
        orderPage.enterMetroStation(metroStation);
        orderPage.enterPhoneNumber(phoneNumber);
        orderPage.clickNextButtonOrder();
    }
}
