Feature: Gestión de compras en SauceDemo

  Como usuario de SauceDemo
  Quiero interactuar con el carrito de compras
  Para validar el flujo E2E de la aplicación


  Scenario: Usuario agrega y elimina productos del carrito correctamente

    Given que el usuario abre SauceDemo

    When inicia sesión con credenciales válidas

    And agrega productos al carrito

    And abre el carrito de compras

    Then debería ver 2 productos en el carrito

    When elimina un producto

    Then debería ver 1 producto en el carrito


  Scenario: Usuario intenta iniciar sesión con contraseña incorrecta

    Given que el usuario abre SauceDemo

    When inicia sesión con credenciales inválidas

    Then debería ver un mensaje de error


  Scenario: Usuario abre el carrito vacío

    Given que el usuario abre SauceDemo

    When inicia sesión con credenciales válidas

    And abre el carrito de compras

    Then debería ver 0 productos en el carrito


  Scenario: Usuario agrega múltiples productos al carrito

    Given que el usuario abre SauceDemo

    When inicia sesión con credenciales válidas

    And agrega productos al carrito

    And abre el carrito de compras

    Then debería ver 2 productos en el carrito


  Scenario: Usuario elimina un producto del carrito

    Given que el usuario abre SauceDemo

    When inicia sesión con credenciales válidas

    And agrega productos al carrito

    And abre el carrito de compras

    When elimina un producto

    Then debería ver 1 producto en el carrito