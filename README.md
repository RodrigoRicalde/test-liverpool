# Liverpool QA Automation

Proyecto de automatización QA para validar el flujo de compra en Liverpool usando Selenium + Java + TestNG.

## Objetivo

Automatizar el flujo solicitado en el examen técnico:

1. Navegar productos:

    * Zapatos de hombre

        * Botas
        * Mocasines
    * Perfumes
    * Electrónicos

        * Computadora Lenovo
        * Pantalla Sony
        * Xbox

2. Agregar productos a la bolsita

3. Ir a “Comprar ahora”

---

## Tecnologías utilizadas

* Java 17
* Selenium WebDriver
* TestNG
* Maven
* WebDriverManager
* Page Object Model (POM)

---

## Arquitectura

El proyecto implementa Page Object Model (POM) para desacoplar:

* lógica de navegación
* localizadores
* acciones
* pruebas

Estructura:

```txt
src
├── main
│   └── java
│       ├── base
│       ├── pages
│       └── utils
│
└── test
    └── java
        └── tests
```

---

## Casos funcionales

### Login exitoso

Validar autenticación de usuario.

### Agregar productos

Se automatiza la búsqueda/navegación y agregado de:

* Botas hombre
* Mocasines hombre
* Perfume
* Computadora Lenovo
* Pantalla Sony
* Xbox

### Checkout

Validación del flujo hacia “Comprar ahora”.

---

## Casos negativos

### Producto inexistente

Validación de mensaje cuando no existen resultados.

### Checkout sin login

Validación de acceso restringido.

---

## Edge Cases

### Producto agotado

Validación de inventario dinámico.

### Carrito vacío

Validación del flujo sin productos.

---

## Riesgos identificados

1. DOM dinámico
2. Selectores inestables
3. Productos agotados
4. Popups aleatorios
5. Cambios de inventario
6. Tiempos de carga
7. Dependencia del ambiente de QA/producción

---

## Ejecución

Clonar repositorio:

```bash
git clone <https://github.com/RodrigoRicalde/test-liverpool.git>
```

Instalar dependencias:

```bash
mvn clean install
```

Ejecutar pruebas:

```bash
mvn clean test
```

---

## Evidencia

Se incluye video explicando:

* arquitectura
* casos funcionales

