Feature: Verificar el comportamiento correcto de los seguros

  @tag1
  Scenario Outline: Verificar la creación de un SeguroVida con beneficiario <valor>
    Given un seguro vida con numero "<numero>" y beneficiario "<beneficiario>"
    When obtengo el beneficiario del seguro vida
    Then el beneficiario deberia ser "<beneficiario>"

    Examples:
      | valor | numero  | beneficiario  |
      | val1  | SEG-001 | Ana Ramirez   |
      | val2  | SEG-002 | Luis Gomez    |
      | val3  | SEG-003 | Maria Torres  |

  @tag2
  Scenario Outline: Verificar la creación de un SeguroVehiculo con marca <valor>
    Given un seguro vehiculo con numero "<numero>" y marca "<marca>"
    When obtengo la marca del seguro vehiculo
    Then la marca deberia ser "<marca>"

    Examples:
      | valor | numero  | marca   |
      | val1  | SEG-010 | Toyota  |
      | val2  | SEG-011 | Mazda   |
      | val3  | SEG-012 | Renault |

  @tag3
  Scenario Outline: Verificar el estado de un seguro al bloquearlo
    Given un seguro vida con numero "<numero>" y beneficiario "Test"
    When bloqueo el seguro
    Then el estado del seguro deberia ser false

    Examples:
      | valor | numero  |
      | val1  | SEG-020 |
      | val2  | SEG-021 |
