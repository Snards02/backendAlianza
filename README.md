# Backend - Servicio REST de Clientes (Java + Spring Boot)

Este proyecto implementa una API REST para la gestión de clientes como parte de la prueba práctica de Alianza Fiduciaria. Permite listar, buscar, crear y exportar clientes, incluyendo funcionalidades opcionales como búsqueda avanzada y exportación a CSV.

## 🚀 Tecnologías
- Java 17+
- Spring Boot
- Maven
- SLF4J + Logback (logging)
- JUnit 5 (pruebas unitarias)

## 📦 Endpoints REST

| Método | Endpoint                             | Descripción                                                                |
|--------|--------------------------------------|----------------------------------------------------------------------------|
| GET    | `/api/clientes`                      | Lista todos los clientes                                                   |
| GET    | `/api/clientes/search?sharedKey=...` | Busca clientes por `sharedKey`                                             |
| POST   | `/api/clientes`                      | Crea un nuevo cliente                                                      |
| GET    | `/api/clientes/clientes/buscar-avanzado` | Búsqueda avanzada por email, teléfono y rango de fechas                |
| GET    | `/api/clientes/export`               | Exporta los clientes en formato CSV como archivo descargable               |

## Pruebas
    ```bash
    mvn test
## Cómo Ejecutar
    ```bash
    mvn spring-boot:run

La API estará disponible en:
http://localhost:8080/api/clientes

## Notas
- Los datos se almacenan en memoria para simplificar la prueba.
- Se implementa logging en cada operación para facilitar el soporte en producción.
- El endpoint de exportación genera un archivo CSV con los datos actuales.
- La búsqueda avanzada permite filtrar por email, teléfono y fechas (dateFrom, dateTo).


