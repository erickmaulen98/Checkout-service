# Retail Checkout Service API 

Hola! este proyecto implementa un backend de un servicio checkout para retail. Su objetivo principal es procesar un carrito de compras, aplicar reglas de negocio dinámicas (promociones) y calcular el desglose final.

El diseño prioriza la **extensibilidad** y el **desacoplamiento**, permitiendo agregar nuevas reglas de descuento sin modificar la lógica central del servicio.

## 🚀 Características Principales

* **API RESTful:** Endpoint claro para el procesamiento del checkout.
* **Cálculos Precisos:** Uso estricto de `BigDecimal` para manejo monetario.
* **Simulación de Datos:** Repositorio en memoria precargado para facilitar pruebas inmediatas.
* **Reglas implementadas:**
    * Cálculo de subtotal por producto.
    * Descuento del 10% por pago con tarjeta de DÉBITO.
    * Descuento por volumen (simulado).

---

## 🏗 Arquitectura y Decisiones de Diseño

Como parte del desafío técnico, se tomaron las siguientes decisiones de diseño para garantizar la calidad y mantenibilidad del software:

### 1. Patrón Strategy para Promociones
Para cumplir con el requerimiento de "diseño orientado a extensibilidad", se evitó el uso de estructuras condicionales rígidas (`if-else` o `switch`) para aplicar descuentos.

* **Solución:** Se creó una interfaz `PromotionStrategy`.
* **Beneficio:** Spring Boot inyecta automáticamente todas las implementaciones de esta interfaz en el `CheckoutService`. Para agregar una nueva promoción (ej. "Black Friday"), solo se necesita crear una nueva clase que implemente la interfaz, sin tocar ni una línea de código del servicio existente.

### 2. Manejo de Moneda (`BigDecimal`)
Se descartó el uso de `double` o `float` para representar precios.
* **Razón:** Los tipos de punto flotante tienen problemas de precisión inherentes (IEEE 754) que son inaceptables en sistemas financieros. `BigDecimal` garantiza precisión exacta en los centavos.

### 3. Arquitectura en Capas
* **API Layer (Controller):** Solo se encarga de la validación básica de entrada y la respuesta HTTP.
* **Domain Layer (Service & Model):** Contiene la lógica de negocio pura y las reglas del dominio.
* **Infrastructure Layer:** Simula la persistencia de datos (Catálogo de productos).

---

## 🛠 Stack Tecnológico

* **Java 17** 
* **Spring Boot 4**
* **Maven** 

---

## ⚙️ Cómo ejecutar el proyecto

No se requiere configuración de base de datos externa. El proyecto utiliza un repositorio en memoria.

### Prerrequisitos
* JDK 11 o superior instalado.


### Pasos
1.  Clonar el repositorio:
    ```bash
    git clone <url-del-repo>
    cd checkout-service
    ```

2.  Ejecutar la aplicación usando el wrapper de Maven:
    ```bash
    ./mvnw spring-boot:run
    ```
    *(En Windows usar `mvnw.cmd spring-boot:run`)*

3.  El servicio estará disponible en: `http://localhost:8080`

---

## 📡 Probando la API

Puedes probar el endpoint usando `curl`, Postman o cualquier cliente HTTP.

### Datos Precargados (Mock)
El sistema reconoce los siguientes SKUs para pruebas:
* `p-001`: Smartphone ($500.00)
* `p-010`: Funda Protectora ($20.00)
* `p-003`: Cargador Rápido ($50.00)

### Ejemplo de Request (CURL)

Copia y pega este comando en tu terminal para simular el caso de uso del desafío:

```bash
curl -X POST http://localhost:8080/api/checkout \
-H "Content-Type: application/json" \
-d '{
  "cartId": "cart-1001",
  "items": [
    {"sku": "p-001", "quantity": 1},
    {"sku": "p-010", "quantity": 2},
    {"sku": "p-003", "quantity": 1}
  ],
  "paymentMethod": "DEBIT"

}