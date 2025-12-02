package com.stepDefinitions;

import com.mustafasengul.pages.ButtonsPage;
import io.cucumber.java.en.*;
import static com.codeborne.selenide.Selenide.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.equalTo;



public class ClickButtonSteps {
    ButtonsPage buttonsPage = new ButtonsPage();

    @When("{string} seçeneğini tıklar")
    public void clickMenu(String menu) {
        buttonsPage.goToButtonsMenu();
    }

    @And("{string} butonuna tıklar")
    public void clickButton(String button) {
        buttonsPage.clickDynamicButton();
    }

    @Then("Mesajın {string} olduğunu doğrular")
    public void verifyMessage(String expectedMessage) {
        assertThat(buttonsPage.getMessageText(), equalTo(expectedMessage));
    }
}

