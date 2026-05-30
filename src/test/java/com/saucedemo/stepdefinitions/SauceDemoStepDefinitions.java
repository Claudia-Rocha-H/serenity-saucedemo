package com.saucedemo.stepdefinitions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.openqa.selenium.WebDriver;

import com.saucedemo.questions.CartItemCount;
import com.saucedemo.questions.CheckoutValidationQuestion;
import com.saucedemo.questions.EmptyCartQuestion;
import com.saucedemo.questions.LoginErrorQuestion;
import com.saucedemo.questions.OrderConfirmationQuestion;
import com.saucedemo.tasks.AddProducts;
import com.saucedemo.tasks.CompletePurchase;
import com.saucedemo.tasks.FillCheckoutForm;
import com.saucedemo.tasks.Login;
import com.saucedemo.tasks.OpenCart;
import com.saucedemo.tasks.OpenSauceDemo;
import com.saucedemo.tasks.ProceedToCheckout;
import com.saucedemo.tasks.RemoveProduct;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class SauceDemoStepDefinitions {

    Actor juan = Actor.named("Juan");

    @Managed(driver = "chrome", uniqueSession = true)
    WebDriver driver;

    @Before
    public void setup() {
        driver.manage().window().maximize();
        juan.can(BrowseTheWeb.with(driver));
    }

    @Given("que el usuario abre SauceDemo")
    public void openSauceDemo() {
        juan.attemptsTo(
                OpenSauceDemo.now()
        );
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

        @When("inicia sesión con usuario {string} y contraseña {string}")
        public void loginWithParams(String usuario, String password) {
        juan.attemptsTo(
            Login.withCredentials(usuario, password)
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

    @When("espera {int} segundos para observación")
    public void waitForObservation(int seconds) {
        juan.attemptsTo(
                com.saucedemo.interactions.Pause.forSeconds(seconds)
        );
    }

    @When("elimina un producto")
    public void removeProduct() {

        juan.attemptsTo(
                RemoveProduct.fromCart()
        );
    }

    @When("procede al checkout")
    public void proceedToCheckout() {
        juan.attemptsTo(
                ProceedToCheckout.now()
        );
    }

    @When("completa el formulario de envío con datos válidos")
    public void fillCheckoutValid() {
        juan.attemptsTo(
                FillCheckoutForm.withValidData()
        );
    }

    @When("completa el formulario de envío con datos inválidos")
    public void fillCheckoutInvalid() {
        juan.attemptsTo(
                FillCheckoutForm.withInvalidData()
        );
    }

    @When("completa la compra")
    public void completePurchase() {
        juan.attemptsTo(
                CompletePurchase.now()
        );
    }

    @Then("debería ver {int} producto(s) en el carrito")
        public void validateProducts(int quantity) {

            int actualQuantity =
                    CartItemCount.value().answeredBy(juan);

            assertEquals(quantity, actualQuantity);
        }

    @Then("debería ver un mensaje de error {string}")
    public void validateErrorMessage(String expected) {

        String actual = LoginErrorQuestion.text().answeredBy(juan);

        assertTrue(actual.contains(expected));
    }

    @Then("debería ver un error de validación del pago o del formulario")
    public void validateCheckoutValidationError() {

        String actual = CheckoutValidationQuestion
                .errorMessage()
                .answeredBy(juan);

        assertTrue(actual.contains("Error"));
    }

        @Then("debería ver la confirmación de la orden y un número de pedido")
        public void validateOrderConfirmation() {

            assertTrue(
                    OrderConfirmationQuestion.displayed()
                            .answeredBy(juan)
            );
        }

        @Then("debería ver un mensaje indicando que el carrito está vacío o que no puede proceder")
        public void validateEmptyCartMessage() {

            assertTrue(
                    EmptyCartQuestion.isEmpty()
                            .answeredBy(juan)
            );
        }
}