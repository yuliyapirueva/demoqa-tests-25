package demoqa;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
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
    void testPracticeForm(){
        open("/automation-practice-form");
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
       // $("#subjectsContainer").as("Предмет")
              //  .setValue("His");
        //выбрать из выпадающего списка//
        $("#hobbies-checkbox-3+Label").as("Хобби")
                .click();
        $("#uploadPicture").as("Файл")
                .click();
        //добавить загрузку файла//
        $("#currentAddress").as("Адрес")
                .setValue("Penza");




    }




}

