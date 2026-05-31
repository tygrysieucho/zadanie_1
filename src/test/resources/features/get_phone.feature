Feature: Wybranie telefonu z listy ofert

  Scenario Outline: Wybranie telefonu z listy ofert
    Given Otworz przegladarke
    And Przejdz na strone "https://www.t-mobile.pl"
    When Z gornej belki wybierz Sklep
    And Kliknij "Bez abonamentu" z sekcji "Smartfony"
    And Kliknij element z listy o nazwie "<nazwa_urzadzenia>"
    Then Kliknij "Dodaj do koszyka"
    When Przejdz na strone glowna T-Mobile
    And Kliknij Koszyk
    Then Koszyk zawiera urzadzenie "<nazwa_urzadzenia>"

    Examples:
      | nazwa_urzadzenia            |
      | Xiaomi Redmi Note 15 Pro 5G |