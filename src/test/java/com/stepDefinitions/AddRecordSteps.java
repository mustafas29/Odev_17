package com.stepDefinitions;

import com.mustafasengul.pages.WebTablesPage;
import io.cucumber.java.en.*;
import static com.codeborne.selenide.Selenide.*;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;

public class AddRecordSteps {
    WebTablesPage webTablesPage = new WebTablesPage();

    @When("ADD butonuna tıklar")
    public void clickAddButton() {
        webTablesPage.clickAddButton();
    }

    @And("Yeni kayıt bilgilerini girer")
    public void fillNewRecord() {
        webTablesPage.fillForm("Ali", "Veli");
    }

    @And("Kaydı düzenler")
    public void editRecord() {
        webTablesPage.editRecord("Mehmet");
    }

    @Then("Kaydın değiştiğini doğrular")
    public void verifyRecordChanged() {
        assertThat($("div.rt-tbody").getText(), containsString("Mehmet"));
    }
}

