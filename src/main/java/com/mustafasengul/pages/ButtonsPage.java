
package com.mustafasengul.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class ButtonsPage {
    public SelenideElement buttonsMenu = $x("//span[@class='text' and text()='Buttons']");
    public SelenideElement clickMeButton = $x("//button[text()='Click Me']");
    public SelenideElement message = $("#dynamicClickMessage");

    public void goToButtonsMenu() {
        buttonsMenu.click();
    }

    public void clickDynamicButton() {
        // Reklam iframe'i nedeniyle JavaScript click kullan
        clickMeButton.scrollIntoView(true);
        executeJavaScript("arguments[0].click();", clickMeButton);
    }

    public String getMessageText() {
        return message.getText();
    }
}
