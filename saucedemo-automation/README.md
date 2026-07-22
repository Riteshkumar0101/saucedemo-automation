# SauceDemo Automation Framework

End-to-end Selenium WebDriver + TestNG automation framework for the [SauceDemo](https://www.saucedemo.com/) e-commerce demo application, built using the Page Object Model (POM).

## Tech Stack
- Java
- Selenium WebDriver 4
- TestNG
- Maven
- Page Object Model (POM) design pattern

## Test Coverage
- **Login** — valid login, invalid login (error validation)
- **Checkout** — add to cart, view cart, fill checkout details, complete order

## Project Structure
```
src/main/java/com/ritesh/saucedemo/
 ├── pages/       # Page Object classes (LoginPage, ProductsPage, CartPage, CheckoutPage)
 └── utils/       # DriverFactory (WebDriver setup)

src/test/java/com/ritesh/saucedemo/tests/
 ├── BaseTest.java     # Shared setup/teardown
 ├── LoginTest.java
 └── CheckoutTest.java
```

## How to Run
```bash
mvn test
```

Requires Java 17+, Maven, and Google Chrome installed. Selenium 4 auto-manages the ChromeDriver binary — no manual driver setup needed.

## Author
Ritesh Kumar
