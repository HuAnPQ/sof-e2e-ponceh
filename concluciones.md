# ✍️ Conclusiones del Ciclo de Pruebas E2E - Compra de Productos

## 📅 Resumen de Ejecución

Este ciclo de pruebas E2E se centró en la validación del flujo completo de compra de productos utilizando 9 escenarios
Outline, cubriendo diversas combinaciones de datos y productos.

| Métrica                            | Valor          |
|:-----------------------------------|:---------------|
| **Total de Escenarios Ejecutados** | 9              |
| **Escenarios Exitosos (Pass)**     | 9              |
| **Porcentaje de Éxito**            | 100.0%         |
| **Tiempo Total de Ejecución**      | 62.62 segundos |

## 🔍 Hallazgos de Pruebas

Se identificaron desviaciones críticas y mayores del comportamiento esperado que requieren atención inmediata por parte
del equipo de desarrollo.

### 🔴 Bugs Críticos

| ID      | Impacto    | Descripción del Hallazgo                                                                                                                                                                                                                                                                     |
|:--------|------------|:---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| BUG-001 | Bloqueante | Flujo de Compra Inválida: El sistema permite completar el proceso de compra y generar una orden incluso cuando se muestra un mensaje de advertencia indicando que el producto está "agotado" o "no disponible en stock". Esto impacta la gestión de inventario y la experiencia del usuario. |
| BUG-002 | Bloqueante | Fallo al Agregar Producto Específico: El producto "Apple Cinema 30"" no puede ser añadido al carrito de compras bajo ninguna circunstancia, lo que interrumpe la conversión para dicho artículo.                                                                                             |

### 🔴 Hallazgos Mayores

| ID      | Impacto   | Descripción del Hallazgo                                                                                                                                                                                                                                                                                                                                         |
|:--------|-----------|:-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| BUG-003 | Funcional | Validación de Opciones Obligatorias: Para productos específicos (ej. Canon EOS 5D y Product 8), el sistema permite hacer clic en el botón de "Agregar al Carrito" sin haber completado los campos de opciones adicionales (como color, talla o tipo de lente). Se requiere una validación obligatoria para estos campos antes de permitir la adición al carrito. |

## 💻 Conclusiones y Fortalezas de la Automatización

### Fortalezas del Framework

1. Reutilización y Eficiencia: Se implementó una automatización robusta que permite validar múltiples compras de productos en un mismo escenario (Outline), optimizando el tiempo de ejecución.

2. Configuración por Ambiente: La gestión de datos personales (dirección, nombre, etc.) utilizados para la compra se realiza a través del archivo serenity.conf. Esta arquitectura desacoplada facilita enormemente el cambio de ambiente o de set de datos sin modificar el código de los tests, promoviendo la resiliencia del framework.

3. Rendimiento: El tiempo promedio de ejecución por escenario ($46.20$ segundos) es altamente eficiente para un flujo E2E que incluye la navegación completa hasta el checkout.

### Recomendaciones QA para el Próximo Ciclo

* Priorización de BUG-001 y BUG-002: Estos bugs deben ser corregidos con máxima prioridad, ya que afectan directamente la integridad de los datos de inventario y la capacidad de compra de productos clave.

* Expansión de Datos de Prueba: Incorporar un dataset más amplio de productos con y sin opciones requeridas para el Outline, asegurando que el data-driven testing cubra todos los casos borde de los campos adicionales.

* Monitoreo del Tiempo de Ejecución: Si bien el tiempo es excelente actualmente, se debe seguir monitoreando. Si el tiempo promedio supera los $10$ segundos por escenario, se debe considerar la paralelización o el uso de hooks para optimizar la preparación del ambiente.

## Screenshots

Escenario Outline
---

![img.png](img.png)

Resumen de resultados:
---

![img_1.png](img_1.png)
