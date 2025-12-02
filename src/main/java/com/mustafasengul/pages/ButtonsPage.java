
package com.mustafasengul.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class ButtonsPage {
    public SelenideElement buttonsMenu = $x("//span[text()='Buttons']");
    public SelenideElement clickMeButton = $("#dynamicClickButton");
    public SelenideElement message = $("#dynamicClickMessage");

    public void goToButtonsMenu() {
        buttonsMenu.click();
    }

    public void clickDynamicButton() {
        clickMeButton.click();
    }

    public String getMessageText() {
        return message.getText();
    }
}
