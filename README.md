
# Sistema de Gestión de Clientes y Direcciones

## Descripción del Proyecto

Este proyecto es un **sistema de gestión de clientes y direcciones**, desarrollado con **Spring Boot**, **Java**, **Spring Data JPA** y **PostgreSQL**, con el objetivo de almacenar, editar y eliminar información de clientes y sus direcciones asociadas.

El proyecto incluye:

* **API REST** para la gestión de clientes y direcciones.
* **Pruebas unitarias** y de integración usando **JUnit 5** y **Mockito**.
* Validación de datos, manejo de errores y arquitectura basada en **servicios e interfaces**.

---

## Tecnologías Utilizadas

* **Java 17**
* **Spring Boot 3.x**
* **Spring Data JPA**
* **PostgreSQL**
* **JUnit 5 + Mockito** (para pruebas unitarias)
* **Lombok** (para reducir boilerplate)
* **Maven** (gestión de dependencias y compilación)

---

## Estructura del Proyecto

```
src/
 ├─ main/
 │   ├─ java/com/eldinosaur/sbclientes/
 │   │   ├─ Controllers/        # Controladores REST
 │   │   ├─ Models/             # Entidades JPA
 │   │   ├─ DTO/                # Data Transfer Objects
 │   │   ├─ Services/           # Interfaces y sus implementaciones
 │   │   └─ Repository/         # Interfaces de acceso a datos
 │   └─ resources/
 │       └─ application.properties  # Configuración del proyecto
 └─ test/
     ├─ java/com/eldinosaur/sbclientes/
         ├─ Controllers/        # Pruebas unitarias de controllers
         └─ Services/           # Pruebas unitarias de servicios
```

---

## Endpoints Principales

### Clientes

| Método | Endpoint                            | Descripción                                          |
| ------ | ----------------------------------- | ---------------------------------------------------- |
| GET    | /clientes/obtenerclientes/{termino} | Obtiene clientes cuyo nombre coincide con el término |
| POST   | /clientes/nuevocliente              | Crea un nuevo cliente con su dirección matriz        |
| PUT    | /clientes/editarcliente             | Edita un cliente existente                           |
| DELETE | /clientes/eliminarcliente/{ID}      | Elimina un cliente por su ID                         |

### Direcciones

| Método | Endpoint                                   | Descripción                                    |
| ------ | ------------------------------------------ | ---------------------------------------------- |
| GET    | /direcciones/listardirecciones/{idCliente} | Obtiene todas las direcciones de un cliente    |
| POST   | /direcciones/agregardireccion/{idCliente}  | Agrega una dirección adicional para un cliente |

---

## Ejecución del Proyecto

### 1. Configuración de Base de Datos

* Restaurar la base de datos alojada en el directorio `databasebackup`.
* Configurar usuario y contraseña en `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/SpringTest
spring.datasource.username=usuario
spring.datasource.password=contraseña
```

### 2. Compilación y Ejecución

Con Maven:

```bash
mvn clean install
mvn spring-boot:run
```

* La aplicación arrancará en `http://localhost:8080`.

### 3. Pruebas Unitarias

Ejecutar todas las pruebas:

```bash
mvn test
```

Ejecutar pruebas de un servicio específico:

```bash
mvn -Dtest=ClienteServiceTest test
```

* Las pruebas incluyen **todos los casos principales**, tanto positivos como negativos (clientes existentes, no encontrados, eliminación, etc.).

---

## Buenas Prácticas Implementadas

* Separación de **interfaces y servicios** para facilitar testeo y mantenimiento.
* Uso de **DTOs** para evitar exponer entidades directamente.
* Pruebas unitarias con **Mockito** para simular repositorios y validar lógica de negocio.
* Manejo de errores con **RuntimeException** y mensajes claros.
* Arquitectura modular que permite escalabilidad futura.

---

## Autor

* **Anahi Naranjo** – Ingeniera de Software 

---

