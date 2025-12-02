package com.stepDefinitions;

import io.cucumber.java.en.Given;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import com.codeborne.selenide.Configuration;

public class CommonSteps {

    @Given("Kullanıcı {string} sayfasına gider")
    public void goToPage(String url) {
        // Timeout'u artır
        Configuration.timeout = 20000;
        Configuration.pageLoadTimeout = 60000;
        open(url);
        // Sayfa yüklendikten sonra beklemek için bir element kontrolü yap
        if (url.contains("webtables")) {
            // WebTables sayfası için buton görünene kadar bekle
            $("#addNewRecordButton").shouldBe(visible);
        } else if (url.contains("elements")) {
            // Elements sayfası için sayfa yüklenene kadar bekle (genel kontrol)
            $("body").shouldBe(visible);
            // Kısa bir bekleme ekle (sayfa tam yüklensin)
            sleep(1000);
        }
    }
}

