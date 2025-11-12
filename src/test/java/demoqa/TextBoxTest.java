package demoqa;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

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

}
