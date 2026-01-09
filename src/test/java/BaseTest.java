import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import page.MainPage;
import page.OrderPage;
import steps.OrderPageSteps;

import java.util.concurrent.TimeUnit;

public class BaseTest {
    WebDriver driver;
    MainPage mainPage;
    OrderPage orderPage;
    OrderPageSteps orderPageSteps;
    // Открыть браузер
    @Before
    public void startUp() {
        String browser = System.getProperty("browser", "chrome"); //"chrome" - значение по умолчанию
        if (browser.equals("chrome")) {
            startBrowserChrome();
        } else if (browser.equals("firefox")) {
            startBrowserFirefox();
        }
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        orderPageSteps = new OrderPageSteps(driver);
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS); // Добавляем неявное ожидание
        driver.manage().window().maximize(); // Открыть окно браузера на весь экран
    }
    public void startBrowserFirefox() {
        driver = new FirefoxDriver();
        WebDriverManager.firefoxdriver().setup();
    }
    public void startBrowserChrome() {
        driver = new ChromeDriver();
        WebDriverManager.chromedriver().setup();
        }

    // Закрыть браузер
    @After
    public void tearDown(){
        driver.quit();
    }
}
