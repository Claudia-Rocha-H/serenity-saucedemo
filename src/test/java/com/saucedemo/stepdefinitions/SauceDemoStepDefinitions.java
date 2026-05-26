package com.saucedemo.stepdefinitions;

import com.saucedemo.questions.CartItemCount;
import com.saucedemo.questions.LoginErrorQuestion;

import com.saucedemo.tasks.AddProducts;
import com.saucedemo.tasks.Login;
import com.saucedemo.tasks.OpenCart;
import com.saucedemo.tasks.RemoveProduct;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Map;

public class SauceDemoStepDefinitions {

    Actor juan = Actor.named("Juan");

    WebDriver driver;

    @Before
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");

        options.addArguments("--incognito");

        options.addArguments("--disable-notifications");

        options.addArguments("--disable-save-password-bubble");

        options.addArguments("--disable-features=PasswordCheck");

        options.setExperimentalOption(
                "prefs",
                Map.of(
                        "credentials_enable_service", false,
                        "profile.password_manager_enabled", false
                )
        );

        driver = new ChromeDriver(options);

        juan.can(BrowseTheWeb.with(driver));
    }

    @Given("que el usuario abre SauceDemo")
    public void openSauceDemo() {

        driver.get("https://www.saucedemo.com/");
    }

    @When("inicia sesión con credenciales válidas")
    public void validLogin() {

        juan.attemptsTo(

                Login.withCredentials(
                        "standard_user",
                        "secret_sauce"
                )
        );
    }

    @When("inicia sesión con credenciales inválidas")
    public void invalidLogin() {

        juan.attemptsTo(

                Login.withCredentials(
                        "standard_user",
                        "clave_incorrecta"
                )
        );
    }

    @When("agrega productos al carrito")
    public void addProducts() {

        juan.attemptsTo(
                AddProducts.toCart()
        );
    }

    @When("abre el carrito de compras")
    public void openCart() {

        juan.attemptsTo(
                OpenCart.now()
        );
    }

    @When("elimina un producto")
    public void removeProduct() {

        juan.attemptsTo(
                RemoveProduct.fromCart()
        );
    }

    @Then("debería ver {int} producto(s) en el carrito")
        public void validateProducts(int quantity) {

            int actualQuantity =
                    CartItemCount.value().answeredBy(juan);

            assertEquals(quantity, actualQuantity);
        }

    @Then("debería ver un mensaje de error")
    public void validateErrorMessage() {

        assertTrue(
                LoginErrorQuestion.displayed()
                        .answeredBy(juan)
        );
    }
}