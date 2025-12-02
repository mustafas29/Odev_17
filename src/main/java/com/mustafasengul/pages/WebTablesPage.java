package com.mustafasengul.pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class WebTablesPage {
    public SelenideElement addButton = $("#addNewRecordButton");
    public SelenideElement firstNameInput = $("#firstName");
    public SelenideElement lastNameInput = $("#lastName");
    public SelenideElement emailInput = $("#userEmail");
    public SelenideElement ageInput = $("#age");
    public SelenideElement salaryInput = $("#salary");
    public SelenideElement departmentInput = $("#department");
    public SelenideElement submitButton = $("#submit");
    public SelenideElement editButton = $("#edit-record-1");

    public void clickAddButton() {
        // Sayfa yüklendikten sonra butonun görünür olmasını bekle
        addButton.shouldBe(visible).click();
    }

    public void fillForm(String firstName, String lastName) {
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        emailInput.setValue("ali.veli@example.com");
        ageInput.setValue("30");
        salaryInput.setValue("50000");
        departmentInput.setValue("IT");
        submitButton.click();
        // Modal'ın kapanmasını bekle
        $(".modal-content").should(disappear);
    }

    public void editRecord(String newFirstName) {
        // Edit butonunun görünür olmasını bekle
        editButton.shouldBe(visible);
        // Reklam iframe'i nedeniyle JavaScript click kullan
        editButton.scrollIntoView(true);
        executeJavaScript("arguments[0].click();", editButton);
        // Modal'ın açılmasını bekle
        $(".modal-content").shouldBe(visible);
        firstNameInput.clear();
        firstNameInput.setValue(newFirstName);
        submitButton.click();
        // Modal'ın kapanmasını bekle
        $(".modal-content").should(disappear);
    }
}

