# Sports.ru Playwright Tests (Java)

Набор простых автотестов на **Java + Playwright + JUnit 5**, созданный для проверки публичного функционала сайта [sports.ru](https://www.sports.ru/).  

---

## Используемые технологии

* Java 17
* Playwright
* JUnit 5
* Maven

---

## Особенности

* Поддержка трёх браузеров:
    * **Chromium** → Chrome/Edge
    * **Firefox** → Firefox
    * **WebKit** → Safari
* Кроссбраузерность задаётся через переменную окружения **BROWSER** (по умолчанию — `chromium`).
* Используется **BrowserContext** для изоляции тестов, один браузер на весь проект (Singleton).

---

## Команды запуска

### Через терминал / консоль (Maven)

* **Запуск тестов на Chromium** → mvn test -DBROWSER=chromium

* **Запуск тестов на Firefox** → mvn test -DBROWSER=firefox

* **Запуск тестов на WebKit (Safari)** → mvn test -DBROWSER=webkit


Если переменная `BROWSER` не указана, по умолчанию используется `chromium`.

