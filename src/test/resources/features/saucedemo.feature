Feature: Gestión de compras en SauceDemo

  Como usuario de SauceDemo
  Quiero interactuar con el carrito de compras
  Para validar el flujo E2E de la aplicación


  Background:

    Given que el usuario abre SauceDemo


  @smoke @cart
  Scenario: Usuario agrega y elimina productos del carrito correctamente

    When inicia sesión con credenciales válidas

    And agrega productos al carrito

    And abre el carrito de compras

    And espera 2 segundos para observación

    Then debería ver 2 productos en el carrito

    When elimina un producto

    Then debería ver 1 producto en el carrito


  @login
  Scenario Outline: Usuario intenta iniciar sesión con credenciales inválidas

    When inicia sesión con usuario "<usuario>" y contraseña "<password>"

    Then debería ver un mensaje de error "<mensaje>"

    Examples:
      | usuario      | password   | mensaje                         |
      | standard_user| wrongpass  | Epic sadface: Username and password do not match any user in this service |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out. |
      | invalid_user | secret     | Epic sadface: Username and password do not match any user in this service |


  @cart
  Scenario: Usuario abre el carrito vacío

    When inicia sesión con credenciales válidas

    And abre el carrito de compras

    Then debería ver 0 productos en el carrito


  @cart
  Scenario: Usuario agrega múltiples productos al carrito

    When inicia sesión con credenciales válidas

    And agrega productos al carrito

    And abre el carrito de compras

    Then debería ver 2 productos en el carrito


  @checkout @smoke
  Scenario: Checkout exitoso - ruta feliz

    When inicia sesión con credenciales válidas

    And agrega productos al carrito

    And abre el carrito de compras

    And procede al checkout

    And completa el formulario de envío con datos válidos

    And completa la compra

    Then debería ver la confirmación de la orden y un número de pedido


  @checkout
  Scenario: Intentar checkout con carrito vacío

    When inicia sesión con credenciales válidas

    And abre el carrito de compras

    When procede al checkout

    Then debería ver un mensaje indicando que el carrito está vacío o que no puede proceder


  @checkout
  Scenario: Checkout con datos inválidos

    When inicia sesión con credenciales válidas

    And agrega productos al carrito

    And abre el carrito de compras

    And procede al checkout

    And completa el formulario de envío con datos inválidos

    Then debería ver un error de validación del pago o del formulario