Feature: Click Button Test
  Scenario: Kullanıcı Click Me butonuna tıklar ve mesajı görür
    Given Kullanıcı "https://demoqa.com/elements" sayfasına gider
    When "Buttons" seçeneğini tıklar
    And "Click Me" butonuna tıklar
    Then Mesajın "You have done a dynamic click" olduğunu doğrular
