package demoqa;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.File;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class TextBoxTest {
    @BeforeAll
    static void beforeAll() {
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadTimeout = 60000;
        Configuration.baseUrl = "https://demoqa.com";
    }

    @Test
    void fillFormTest() {
        String userName = "Belochka Lesnova";
        open("/text-box");
        $(".text-center").shouldHave(text("Text Box"));

        $("#userName").setValue(userName);
        $("#userEmail").setValue("LesVbel@mail.ru");
        $("#currentAddress").setValue("Penza");
        $("#permanentAddress").setValue("Chumayvo");
        $("#submit").click();
        $("#output").shouldBe(visible);
        $("#output")
                .$("#name")
                .shouldHave((text(userName)));
        $("#output")
                .$("#email")
                .shouldHave((text("LesVbel@mail.ru")));
        $("#output")
                .$("#currentAddress")
                .shouldHave((text("Penza")));
        $("#output")
                .$("#permanentAddress")
                .shouldHave((text("Chumayvo")));
    }

    @Test
    void testPracticeForm() {
        open("https://demoqa.com/automation-practice-form");
        $(".text-center").as("Название формы")
                .shouldHave(text("Practice Form"));
        $("#firstName").as("Имя")
                .setValue("Polina");
        $("#lastName").as("Фамилия")
                .setValue("Koneva");
        $("#userEmail").as("Почта")
                .setValue("KPol@mil.ru");
        $("#gender-radio-2+ Label").as("Пол")
                .click();
        $("#userNumber").as("Номер телефона")
                .setValue("8457679458");
        $("#subjectsInput").as("Предмет")
                .setValue("His");
        $(".subjects-auto-complete__menu").as("Выпадающий список")
                .$(byText("History"))
                .click();
        $("#hobbies-checkbox-3+Label").as("Хобби")
                .click();
        $("#uploadPicture")
                .uploadFile(new File("src/test/resources/1.png"));
        $("#currentAddress").as("Адрес")
                .setValue("Penza");


        SelenideElement stateAndCityContainer = $("#stateCity-wrapper").as("Контейнер State and City");
        stateAndCityContainer.
                $("#react-select-3-input").as("Поле Штат")
                .setValue("haryana");
        stateAndCityContainer
                .$x(".//*[contains(@id, 'option')]/..").as("Выпадающий список штатов")
                .$(byText("Haryana"))
                .click();
        stateAndCityContainer
                .$("#react-select-4-input").as("Поле город")
                .setValue("karnal");
        stateAndCityContainer
                .$x(".//*[contains(@id, 'option')]/..").as("Выпадающий список городов")
                .$(byText("Karnal"))
                .click();
        $("#submit")
                .click();
        $(".modal-content")
                .shouldHave(text("Thanks for submitting the form"));
        $(".table-striped")
                .shouldHave(text("Polina Koneva"));
        $(".table-striped")
                .shouldHave(text("KPol@mil.ru"));
        $(".table-striped")
                .shouldHave(text("Female"));
        $(".table-striped")
                .shouldHave(text("8457679458"));
        $(".table-striped")
                .shouldHave(text("History"));
        $(".table-striped")
                .shouldHave(text("Penza"));
        $("#closeLargeModal")
                .click();
        $(".text-center").as("Название формы")
                .shouldHave(text("Practice Form"));


    }


}

