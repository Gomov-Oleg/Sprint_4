import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.assertEquals;

// Параметризованный тест, который передаёт индексы для строк с вопросами, ответами и сравнивает текст ответа
@RunWith(Parameterized.class)
public class ImportantQuestionsTest extends BaseTest {
    private final int indexQuestions; // Содержит индекс вопроса
    private final int indexAnswers; // Содержит индекс ответа
    private final String expected; // Ожидаемый текст

    public ImportantQuestionsTest(int indexQuestions, int indexAnswers, String expected) {
        this.indexQuestions = indexQuestions;
        this.indexAnswers = indexAnswers;
        this.expected = expected;
    }

    @Parameterized.Parameters (name = "indexQuestion: {0}")
    public static Object[][] getIndex() {
        return new Object[][] {
                {0, 0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                {1, 1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                {2, 2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
                {3, 3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
                {4, 4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},
                {5, 5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
                {6, 6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."},
                {7, 7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."},
        };
    }

    @Test
    public void checkAnswerQuestionMatches(){
    // Открыть сайт
        mainPage.openPage();
    // Проверить видимость кнопки куки
        if (mainPage.isDisplayedCoockies()) {
            // Нажать кнопку куки
            mainPage.clickCookieButton();
        }
    // Пролистать страницу до последнего вопроса
        mainPage.scrollEndPage();
    // Найти и кликнуть кнопку с вопросом
        mainPage.clickQuestionButton(indexQuestions);
    // Сравнить текст
        String actualAnswerText = mainPage.answerButton(indexAnswers);
        assertEquals("Текст ответа не соответствует ожидаемому тексту.", expected, actualAnswerText);
    }
}



