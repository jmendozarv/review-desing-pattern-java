🔹 Resumen teórico: Patrón de Creación Abstract Factory

El Abstract Factory es un patrón de diseño creacional cuyo objetivo es proveer una interfaz para crear familias de objetos relacionados o dependientes, sin especificar sus clases concretas.

🧠 Idea clave

En lugar de crear objetos directamente con new, delegamos la creación a una fábrica abstracta, que garantiza que los objetos creados sean compatibles entre sí.

📦 ¿Qué problema resuelve?

Evita acoplar el código a clases concretas.

Permite cambiar familias completas de objetos sin modificar el código cliente.

Garantiza consistencia entre objetos relacionados.

🧩 Componentes principales

AbstractFactory
Declara los métodos para crear cada tipo de producto.

ConcreteFactory
Implementa la fábrica y crea una familia específica de productos.

AbstractProduct
Define interfaces comunes para los productos.

ConcreteProduct
Implementaciones concretas de cada producto.

Cliente
Usa solo interfaces, nunca clases concretas.

✅ Ventajas

Bajo acoplamiento

Fácil de extender con nuevas familias

Cumple el principio Open/Closed

❌ Desventajas

Aumenta la complejidad

Agregar un nuevo tipo de producto es costoso (hay que modificar todas las fábricas)