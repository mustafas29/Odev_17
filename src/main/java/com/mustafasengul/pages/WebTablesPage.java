package com.mustafasengul.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class WebTablesPage {
    public SelenideElement addButton = $("#addNewRecordButton");
    public SelenideElement firstNameInput = $("#firstName");
    public SelenideElement lastNameInput = $("#lastName");
    public SelenideElement submitButton = $("#submit");
    public SelenideElement editButton = $("span[title='Edit']");

    public void clickAddButton() {
        addButton.click();
    }

    public void fillForm(String firstName, String lastName) {
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        submitButton.click();
    }

    public void editRecord(String newFirstName) {
        editButton.click();
        firstNameInput.clear();
        firstNameInput.setValue(newFirstName);
        submitButton.click();
    }
}
