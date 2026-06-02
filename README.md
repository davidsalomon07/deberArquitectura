# API REST de Estudiantes

## Información del estudiante

* Nombre: David Salomón
* Materia: Arquitectura Empresarial
* Profesor: Jorge Eduardo Saavedra Vaca

---

## Descripción

Este proyecto consiste en una API REST desarrollada con Spring Boot y Kotlin para la gestión de estudiantes.

La aplicación permite:

* Crear estudiantes.
* Listar todos los estudiantes registrados.

Se implementó una arquitectura por capas utilizando:

* Controller
* Service
* Repository

La información se almacena en una base de datos H2 utilizando Spring Data JPA.

---

## Tecnologías utilizadas

* Kotlin
* Spring Boot
* Spring Data JPA
* H2 Database
* Gradle
* Postman

---

## Estructura del proyecto

```text
src/main/kotlin/com/example/demo
├── controller
│   └── StudentController.kt
├── service
│   └── StudentService.kt
├── repository
│   └── StudentRepository.kt
├── entity
│   └── Student.kt
├── dto
│   ├── StudentRequest.kt
│   └── StudentResponse.kt
└── DemoApplication.kt
```

---

## Endpoints

### Crear estudiante

**POST** `/students`

Body:

```json
{
  "name": "David Salomón",
  "email": "ldsalomon@puce.edu.ec"
}
```

Respuesta:

```json
{
  "id": 1,
  "name": "David Salomón",
  "email": "ldsalomon@puce.edu.ec"
}
```

---

### Listar estudiantes

**GET** `/students`

Respuesta:

```json
[
  {
    "id": 1,
    "name": "David Salomón",
    "email": "ldsalomon@puce.edu.ec"
  }
]
```

---

## Configuración de H2

Consola H2:

http://localhost:8080/h2-console

Configuración:

* JDBC URL: jdbc:h2:mem:studentdb
* Usuario: davidsalomon
* Contraseña: (vacía)

---

## Evidencias de pruebas

### Prueba 1 - Crear estudiante

<img width="1037" height="686" alt="image" src="https://github.com/user-attachments/assets/a4275374-e162-4d63-9929-2b312a8c9631" />

### Prueba 2 - Listar estudiantes

<img width="1040" height="732" alt="image" src="https://github.com/user-attachments/assets/cd9b0182-adc1-4482-a0be-602a27f1127f" />

### Prueba 3 - Verificación en H2

<img width="763" height="380" alt="image" src="https://github.com/user-attachments/assets/88663ebb-23b4-4222-b6d8-f91c04f75af9" />

```sql
SELECT * FROM STUDENTS;
```

mostrando los registros almacenados.

---

## Colección Postman

La colección utilizada para las pruebas se encuentra en:

```text
postman/StudentAPI.postman_collection.json
```
