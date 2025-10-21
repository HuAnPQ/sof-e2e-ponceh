@compra
Feature: Compra de productos en Opencart Abstracta

  Background:
    Given el actor 'Daniel' abre la página de Opencart Abstracta

  @happyPath
  Scenario Outline: Compra exitosa de dos productos
    When agrega los productos "<producto1>" y "<producto2>" al carrito
    And visualiza el carrito
    And completa la compra como invitado con datos personales y de envío
    Then debe ver el mensaje de confirmación 'Your order has been placed!'
    Examples:
      | producto1                | producto2    |
      | HTC Touch HD             | iPod Classic |
      | Sony VAIO                | MacBook Pro  |
      | iPhone                   | MacBook      |
      | Samsung SyncMaster 941BW | iMac         |
      | Palm Treo Pro            | MacBook Air  |
      | iPod Touch               | HP LP3065    |
      | Samsung Galaxy Tab 10.1  | iPod Shuffle |
      | iPod Nano                | HP LP3065    |
      | iPod Touch               | Nikon D300   |
