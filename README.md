# Spring Boot + JasperReports Service

Este proyecto es un microservicio desarrollado con **Spring Boot** diseñado para la generación de reportes profesionales en formato **PDF** utilizando el motor de **JasperReports**.

## 🚀 Características

- **Generación de PDF:** Carga plantillas `.jasper` y las exporta a PDF a través de una API REST.
- **Conectividad MySQL:** Configuración preparada para integración con bases de datos MySQL.
- **Validación de Conexión:** Incluye un componente de prueba automática para verificar la conectividad JDBC y JPA al iniciar.
- **Documentación Completa:** Todo el código fuente cuenta con Javadoc detallado para facilitar su mantenimiento.

## 🛠️ Tecnologías

- **Java 17**
- **Spring Boot 3.x**
- **JasperReports 6.20.0**
- **Spring Data JPA**
- **MySQL Connector/J**
- **Lombok**
- **Maven**

## 📋 Requisitos Previos

- JDK 17 o superior.
- Maven 3.6+.
- Base de datos MySQL (opcional para el reporte estático actual, necesaria para pruebas de conexión).

## ⚙️ Configuración

Ajusta las propiedades en `src/main/resources/application.properties`:

```properties
server.port=8081

# Configuración de Base de Datos
spring.datasource.url=jdbc:mysql://localhost:5439/jasper_report
spring.datasource.username=root
spring.datasource.password=sasa

# Activar/Desactivar test de conexión al inicio
app.db-test.enabled=true
```

## 🖥️ Uso de la API

### Generar Reporte
Genera y descarga el reporte PDF actual.

- **URL:** `GET /api/report`
- **Respuesta:** Archivo PDF (`application/pdf`)
- **Visualización:** Se abre directamente en el navegador (`inline`).

## 🛠️ Instalación y Ejecución

1. Clonar el repositorio.
2. Compilar el proyecto:
   ```bash
   mvn clean install
   ```
3. Ejecutar la aplicación:
   ```bash
   mvn spring-boot:run
   ```

## ✒️ Autor

- **Rodrigo Velasquez** - *Desarrollo Inicial*
- Asistencia técnica proporcionada por Claude Code.
