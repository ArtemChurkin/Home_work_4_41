package tests;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Test;


import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 *
 */
public class TextBoxTests extends TestBase {    //extends TestBase - чтобы класс видел TestBase



    @Test
    void succesfulFillFormTest(){
        String userName = "Artyom76";
        String userEmail = "Artyom76@gmail.com";
        String currentAddress = "Yaroslavl'";
        String permanentAddress = "Danilov";

        open("/text-box");

        $("[id=userName]").setValue(userName);
        $("[id=userEmail]").setValue(userEmail); // Вводим значения
        $("[id=currentAddress]").setValue(currentAddress);
        $("[id=permanentAddress]").setValue(permanentAddress);

        $("[id=submit]").click(); // клик на кнопку Submit

        $("[id=output] [id=name]").shouldHave(text("Artyom76"));    // поиск элемента внутри второго элемента с id
        $("[id=output] [id=email]").shouldHave(text("Artyom76@gmail.com")); // Проверяем значения
        $("[id=output] [id=currentAddress]").shouldHave(text("Yaroslavl'"));
        $("[id=output] [id=permanentAddress]").shouldHave(text("Danilov"));
    }
    @Test
    void onlyRequiredFieldSuccesfulTest2() {
        String userName = "Artyom76";
        String userEmail = "Artyom76@gmail.com";
        String currentAddress = "Yaroslavl'";
        String permanentAddress = "Danilov";

        open("/text-box");

        $("[id=userName]").setValue(userName);
        $("[id=userEmail]").setValue(userEmail);

        $("[id=submit]").click();

        $("[id=output] [id=name]").shouldHave(text("Artyom"));
        $("[id=output] [id=email]").shouldHave(text("Artyom76@gmail.com"));
    }
    @Test
    void firstNegativeTest(){
        String userName = "Artyom76";
        String userEmail = "Artyom76gmail.com";
        String currentAddress = "Yaroslavl'";
        String permanentAddress = "Danilov";

        open("/text-box");

        $("[id=userName]").setValue(userName);
        $("[id=userEmail]").setValue(userEmail); // Невалидный email
        $("[id=currentAddress]").setValue(currentAddress);
        $("[id=permanentAddress]").setValue(permanentAddress);

        $("[id=submit]").click();
        $("#userEmail").shouldHave(Condition.cssClass("field-error")); // проверяю что есть ошибка ..
    }

}
