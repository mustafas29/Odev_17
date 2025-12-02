
Feature: Add Record Test
  Scenario: Kullanıcı yeni kayıt ekler ve düzenler
    Given Kullanıcı "https://demoqa.com/webtables" sayfasına gider
    When ADD butonuna tıklar
    And Yeni kayıt bilgilerini girer
    And Kaydı düzenler
    Then Kaydın değiştiğini doğrular
