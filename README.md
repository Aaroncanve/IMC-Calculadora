# Calculadora de IMC (Spring Boot)

Este proyecto es una aplicación web desarrollada en **Java Spring Boot** que permite calcular el **Índice de Masa Corporal (IMC)** de los usuarios.  
Incluye un sistema de **registro e inicio de sesión**, validaciones de datos y persistencia en una base de datos H2.

---

## Funcionalidades principales

- Registro de nuevos usuarios con validaciones:
  - Edad mínima: **15 años**
  - Estatura válida: entre **1.0 m y 2.5 m**
- Inicio de sesión obligatorio para acceder a la calculadora.
- Cálculo del IMC a partir de la masa corporal ingresada.
- Almacenamiento del historial de cálculos por usuario.
- Visualización de resultados en pantalla con categoría:
  - Bajo peso, Normal, Sobrepeso, Obesidad.
- Sesiones activas gestionadas con `HttpSession`.

---

## Tecnologías utilizadas

- **Java 21**
- **Spring Boot 3.x**
- **Thymeleaf**
- **H2 Database (en memoria)**
- **Spring MVC**
- **Spring Security (autenticación básica)**
- **HTML5 / CSS3**
