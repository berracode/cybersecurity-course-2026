# Lab de ciberseguridad

Este repo contiene las actividades hechas en el curso de ciberseguridad 2026.
Se incluye:

- Login
- Validación de CSRF
- Prevención de SQL Injection en campos de login
- Captcha con cloudflare
- Hashing seguro e inseguro
- Command Injection

![img.png](docs/img.png)

## Requisitos

- Java 21

## Ejecutar proyecto

A continuación dejo dos formas de ejecutar el proyecto para apreciar todas las funcionalidades.

## Opción 1: Ejecución sin Docker

1. Ir a la raiz del proyecto
2. Ejecutar el proyecto
```bash
./gradlew bootRun
```

## Opción 2: Ejecución usando Docker

1. Construir imagen docker

```
docker build -t cybersecurity-course-2026 .
```

2. Ejecutar contenedor

```
docker run --name cybersecurity-api -p 38080:8080 cybersecurity-course-2026
```

## Ruta local

La API quedará disponible en:

```
http://localhost:38080
```

## Command Injection en Docker

Puede probar el command injection usando:

```
8.8.8.8; curl google.com
```

No todos los comandos están disponibles ya que es un contenedor que no posee todas las herramientas de un OS completo basado en linux.



