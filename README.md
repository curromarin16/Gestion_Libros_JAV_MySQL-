# bd_jpa_01_Francisco_Marin

Aplicación Java (JPA + Swing) para gestión de autores, libros y categorías.

## Requisitos

- Java 11
- Maven 3.8+
- MySQL 8.x en ejecución

## Importante (base de datos)

Este proyecto **necesita MySQL** para arrancar correctamente.

La configuración actual está en:

- `bd_jpa_ej_01/src/main/resources/META-INF/persistence.xml`

Valores por defecto:

- URL: `jdbc:mysql://localhost:3306/bd_jpa_ej_01`
- Usuario: `root`
- Password: `manager`

> `javax.persistence.schema-generation.database.action=create` crea el esquema/tablas de entidades, pero debes tener el servidor MySQL activo y la base disponible con credenciales válidas.

## Preparación rápida

1. Crear la base de datos en MySQL:

```sql
CREATE DATABASE bd_jpa_ej_01;
```

2. Revisar/ajustar usuario y contraseña en `persistence.xml`.

## Ejecución

Desde la carpeta `bd_jpa_ej_01`:

```bash
mvn clean package
java -jar target/bd_jpa_ej_01-1.0-SNAPSHOT.jar
```

## Estructura

- Código fuente principal: `bd_jpa_ej_01/src/main/java`
- Configuración JPA: `bd_jpa_ej_01/src/main/resources/META-INF/persistence.xml`
