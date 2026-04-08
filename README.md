# Documentación: Pruebas Unitarias y Depuración (Entornos de Desarrollo)

Este repositorio contiene la entrega de la tarea de pruebas unitarias utilizando el framework JUnit 5 y las herramientas de depuración de Visual Studio Code.

## 1. Configuración del Entorno y Proyecto
Para iniciar el proyecto, se configuró el archivo `pom.xml` especificando el uso de **Java 21** y añadiendo las dependencias de **JUnit 5 (Jupiter)**.

**Imagen 1:** Configuración del archivo `pom.xml` con las dependencias del proyecto.
![Configuración del Proyecto](./1111.png)

---

## 2. Implementación de la Lógica de Negocio
Se ha desarrollado la clase `CalculadoraRiesgo.java`, la cual clasifica a los usuarios según su edad e incluye gestión de errores.

**Imagen 2:** Código fuente de la lógica principal.
![Lógica de Negocio](./2222.png)

---

## 3. Suite de Pruebas Unitarias (JUnit 5)
Se han implementado 4 casos de prueba para cubrir todas las ramas del código, logrando un resultado satisfactorio en todos ellos.

**Imagen 3:** Detalle de los tests implementados y ejecución exitosa.
![Tests Unitarios](./3333.png)

---

## 4. Proceso de Depuración (Debug)
Se ha utilizado el debugger de VS Code con *breakpoints* para inspeccionar el valor de las variables y asegurar que el flujo lógico sea el correcto.

**Imagen 4:** Evidencia de una sesión de depuración activa.
![Sesión de Debug](./4444.png)

---

## Tecnologías Utilizadas
* **Lenguaje:** Java 21
* **Gestor de dependencias:** Maven
* **Librería de pruebas:** JUnit 5.10.0
* **IDE:** Visual Studio Code