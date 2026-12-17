# Selenium UI Tests for Demoblaze

End-to-end UI tests for the [Demoblaze](https://www.demoblaze.com) demo store, written in Java with Selenium WebDriver and TestNG and organized with the Page Object Model.

## What is tested

| Test | Scenario |
|---|---|
| `AddToCartTest` | Adds four products from three categories (phones, laptops, monitors), then checks that the cart has four rows and that the sum of the row prices equals the displayed total. Exports the cart to an Excel file (`cart.xlsx`). |
| `FormTest` | Adds a product, opens the cart, fills in the order form and checks for the purchase confirmation. |
| `DynamicContentTest` | Takes screenshots before and after switching category, to capture the dynamically loaded product list (`screens/`). |

## Project structure

```
src/
  base/    BaseTest: opens and closes the browser around every test
  pages/   Page objects: HomePage, CategoryPage, ProductPage, CartPage, CheckoutPage
  tests/   The TestNG test classes
```

Each page object keeps its own locators and actions, so the tests read as a list of user steps and a change in the site's markup is fixed in one place.

## Tech stack

- Java 17
- Selenium WebDriver 4 (the Chrome driver is resolved automatically by Selenium Manager)
- TestNG
- Apache POI, for the Excel export
- Maven

## Running the tests

You need JDK 17 or later, Maven and Google Chrome.

```bash
mvn test
```

To run a single test class:

```bash
mvn test -Dtest=AddToCartTest
```
