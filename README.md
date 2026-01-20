Robot Game API - Aplicación Spring Boot

*Un juego de simulación de robot completo con backend Spring Boot y frontend interactivo*


## 📋 Descripción

Robot Game API es una aplicación web full-stack que simula un robot moviéndose en una cuadrícula con obstáculos. El proyecto demuestra un backend completo con Spring Boot, API REST, integración con MySQL y un frontend interactivo con JavaScript vanilla.

## ✨ Características

### 🖥️ **Backend (Spring Boot)**
- ✅ **API RESTful** con controladores Spring MVC
- ✅ **Persistencia de datos** usando MySQL y Spring Data JPA/Hibernate
- ✅ **Arquitectura en capas** (Controller → Service → Repository → Model)
- ✅ **Patrón Command** para la lógica de movimiento del robot
- ✅ **Pruebas unitarias** con JUnit y Mockito
- ✅ **Configuración CORS** para comunicación frontend-backend
- ✅ **Actualizaciones en tiempo real** con persistencia en base de datos

### 🎨 **Frontend (JavaScript Vanilla)**
- ✅ **Interfaz de juego interactiva** con diseño responsive
- ✅ **Movimiento del robot en tiempo real** con rotación direccional
- ✅ **Visualización dinámica de obstáculos** en la cuadrícula
- ✅ **Panel de control intuitivo** con botones visuales
- ✅ **Comunicación asíncrona** usando Fetch API
- ✅ **Sin recarga de página** para las interacciones del juego

### 🎮 **Lógica del Juego**
- ✅ **Movimiento en 4 direcciones** (NORTE, ESTE, SUR, OESTE)
- ✅ **Comandos de rotación** (Izquierda/Derecha)
- ✅ **Comandos de movimiento** (Adelante/Atrás) con validación de límites
- ✅ **Detección de colisión** con obstáculos
- ✅ **Persistencia de sesión** - posición del robot guardada entre sesiones

## 🚀 Instalación Rápida

### Requisitos Previos
- **Java 21** o superior
- **MySQL 8.0** o superior
- **Maven 3.8** o superior

### Pasos de Instalación

1. **Clonar el repositorio**
```bash
git clone https://github.com/laimeyamil7-afk/robot-game-api.git
cd robot-game-api

2. Configurar la base de datos

sql
CREATE DATABASE robot_game_db;
-- La aplicación creará las tablas automáticamente usando JPA

3. Configurar la aplicación

bash
# Copiar y configurar el archivo de propiedades
cp src/main/resources/application.properties.example src/main/resources/application.properties

# Editar con tus credenciales de base de datos:
# spring.datasource.url=jdbc:mysql://localhost:3306/robot_game_db
# spring.datasource.username=tu_usuario
# spring.datasource.password=tu_contraseña

4.Compilar y ejecutar

bash
# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run

# La aplicación estará disponible en: http://localhost:8080
Jugar

Abrir http://localhost:8080 en tu navegador

Usar los botones del panel de control para mover el robot

¡Observar el robot moverse en tiempo real!

-----------------------------------------------------------------------------
-----------------------------------------------------------------------------

Endpoints de la API
Endpoints Disponibles

Método	Endpoint	                   Descripción	Ejemplo de Request Body
GET	/api/robot/	                     Obtener posición actual del robot	-
POST	/api/robot/command/	           Enviar comandos al robot	{"commands": ["F","L","R","B"]}
GET	/api/obstacle/	                 Obtener todos los obstáculos	-

Respuesta de Posición del Robot
json
{
  "id": 1,
  "x": 5,
  "y": 4,
  "direction": "SOUTH"
}
Respuesta de Obstáculos
json
[
  {"id": 1, "x": 3, "y": 5},
  {"id": 2, "x": 7, "y": 7},
  {"id": 3, "x": 2, "y": 8}
]

-----------------------------------------------------------------------------
-----------------------------------------------------------------------------

Arquitectura del Proyecto

robot-game-api/
├── 📁 src/main/java/com/laime/yamil/robot_game_api/
│   ├── 📁 controllers/     # Endpoints REST (RobotController, ObstacleController)
│   ├── 📁 models/         # Entidades JPA (Robot, Obstacle, Direction enum)
│   ├── 📁 repository/     # Repositorios Spring Data JPA
│   ├── 📁 service/        # Lógica de negocio con implementaciones
│   └── 📁 dto/           # Objetos de Transferencia de Datos
├── 📁 src/main/resources/
│   ├── 📁 static/         # Frontend (HTML, CSS, JS, imágenes)
│   │   ├── index.html     # Interfaz principal del juego
│   │   ├── style.css      # Estilos del juego
│   │   ├── script.js      # Lógica del juego y comunicación API
│   │   └── images/        # Assets del juego
│   └── application.properties.example
└── 📄 pom.xml            # Configuración Maven

-----------------------------------------------------------------------------
-----------------------------------------------------------------------------

Tecnologías Utilizadas
Backend
Java 21 - Características modernas de Java

Spring Boot 4 - Framework de desarrollo rápido

Spring Data JPA - Abstracción de base de datos ORM

MySQL 8.0 - Sistema de gestión de base de datos relacional

Maven - Gestión de dependencias y build automation

JUnit 5 - Framework para pruebas unitarias

Mockito - Framework para mocking en tests

Frontend
HTML5 - Marcado semántico

CSS3 - Estilos modernos con flexbox

JavaScript Vanilla (ES6+) - Sin frameworks, JavaScript puro

Fetch API - Peticiones HTTP modernas

Diseño Responsive - Funciona en diferentes tamaños de pantalla

-----------------------------------------------------------------------------
-----------------------------------------------------------------------------

Mejoras Futuras
Características Planeadas
Autenticación de usuarios con Spring Security

Modo multijugador en tiempo real con WebSocket

API REST para gestión de obstáculos (agregar/eliminar/actualizar)

Niveles de juego con dificultad creciente

Sistema de puntuación y tabla de líderes

Panel de administración para gestión del juego

-----------------------------------------------------------------------------
-----------------------------------------------------------------------------

Autor
Yamil Laime - Desarrollador Java

GitHub: @laimeyamil7-afk

LinkedIn: [Yamil Laime](https://www.linkedin.com/in/yamil-laime-8218892b4/)

Email: adelmar-vpc@hotmail.com
