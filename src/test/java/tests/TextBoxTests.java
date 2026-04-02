package tests;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static testdata.TestData.*;

public class TextBoxTests extends TestBase { //extends TestBase - чтобы класс видел TestBase

//    String userName;
//    String userEmail;
//    String userErrorEmail;
//    String currentAddress;
//    String permanentAddress;
//
//    @BeforeEach
//    public void setup(){
//        userName = "Artyom76";
//        userEmail = "Artyom76@gmail.com";
//        userErrorEmail = "Artyom76gmail.com";
//        currentAddress = "Yaroslavl'";
//        permanentAddress = "Danilov";
//    }

    @Test
    void succesfulFillFormTest(){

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

        open("/text-box");

        $("[id=userName]").setValue(userName);
        $("[id=userEmail]").setValue(userEmail);

        $("[id=submit]").click();

        $("[id=output] [id=name]").shouldHave(text("Artyom"));
        $("[id=output] [id=email]").shouldHave(text("Artyom76@gmail.com"));
    }
    @Test
    void firstNegativeTest(){

        open("/text-box");

        $("[id=userName]").setValue(userName);
        $("[id=userEmail]").setValue(userErrorEmail); // Невалидный email
        $("[id=currentAddress]").setValue(currentAddress);
        $("[id=permanentAddress]").setValue(permanentAddress);

        $("[id=submit]").click();
        $("#userEmail").shouldHave(Condition.cssClass("field-error")); // проверяю что есть ошибка
    }

}
