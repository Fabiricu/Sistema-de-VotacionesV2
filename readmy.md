# Sistema de Gestión de Votaciones

API REST desarrollada con Spring Boot para gestionar partidos políticos, candidatos y votos.

## 🚀 Características

- Gestión completa de partidos políticos
- Gestión de candidatos asociados a partidos
- Registro y consulta de votos
- Estadísticas en tiempo real
- Base de datos H2 en memoria
- Tests unitarios con JUnit 5 y Mockito

## 🛠 Tecnologías

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database
- JUnit 5 & Mockito
- Maven

## 📚 API Endpoints

### Partidos Políticos
- `GET /api/partidos` - Listar partidos
- `POST /api/partidos` - Crear partido
- `GET /api/partidos/{id}` - Obtener partido por ID
- `DELETE /api/partidos/{id}` - Eliminar partido

### Candidatos
- `GET /api/candidatos` - Listar candidatos
- `POST /api/candidatos` - Crear candidato
- `GET /api/candidatos/partido/{partidoId}` - Candidatos por partido

### Votos
- `POST /api/votos` - Registrar voto
- `GET /api/votos/estadisticas` - Estadísticas de votación

## 🏃‍♂️ Ejecución

```bash
mvn spring-boot:run

## En la carpeta doc se aprecia el archivo postman, con algunos ejemplos para implementar los endpoints
## He implementado los test especificos, todos ellos sin errores y completos
## Dentro de la carpeta imagenes, podemos apreciar las capturas de pantalla en el uso de la herramienta Postman, 
para implementar los metodos POST y GET, mas basicos.

EJECUTAR Y COMPILAR EL PROYECTO:

Compilar y ejecutar:

RUN spring-boot:run

La aplicación estará disponible en:
API: http://localhost:8080/api
Swagger UI: http://localhost:8080/api/swagger-ui.html
H2 Console: http://localhost:8080/api/h2-console
 Endpoints Principales
Partidos Políticos
GET /partidos - Listar todos los partidos
POST /partidos - Crear un nuevo partido
GET /partidos/{id} - Obtener partido por ID
DELETE /partidos/{id} - Eliminar partido
Candidatos
GET /candidatos - Listar todos los candidatos
POST /candidatos - Crear un nuevo candidato
GET /candidatos/partido/{partidoId} - Candidatos por partido

Votos
POST /votos - Registrar un voto
GET /votos/estadisticas - Estadísticas de votación
GET /votos/candidato/{candidatoId}/count - Votos por candidato

Este es un log normal de Spring Boot que muestra que tu aplicación se inició correctamente. Te explico los puntos más importantes:
✅ Estado de la Aplicación:
✅ INICIO EXITOSO: La aplicación arrancó sin errores
⏱️ Tiempo de inicio: 8.152 segundos
🌐 Puerto: 8080
📊 Base de datos: H2 (en memoria)

1. Configuración Inicial
Se detectó el perfil "default" (no hay perfiles activos específicos)
Spring DevTools está activo (útil para desarrollo)

2. Base de Datos
H2 Database: Base de datos en memoria jdbc:h2:mem:testdb
HikariCP: Pool de conexiones configurado
Hibernate: ORM inicializado correctamente

3. Estructura de Tablas
Se crearon 3 tablas automáticamente:
partidos_politicos
candidatos
votos

4. Datos de Prueba
Al final del log se muestra: "Datos de prueba cargados exitosamente"
Se insertaron partidos políticos y candidatos automáticamente
Esto sugiere que tienes un @Component o @Service que carga datos iniciales
Accesos Disponibles:
API: http://localhost:8080/api
Consola H2: http://localhost:8080/api/h2-console
JDBC URL: jdbc:h2:mem:testdb
User: SA
Password: (vacío)
Avisos Normales:
El warning de H2Dialect es normal, no afecta el funcionamiento
El warning de spring.jpa.open-in-view es típico en aplicaciones Spring Boot

Endpoints que Podrías Implementar
Para Partidos Políticos:
GET    /api/partidos          # Listar todos los partidos
GET    /api/partidos/{id}     # Obtener partido por ID
POST   /api/partidos          # Crear nuevo partido

Para Candidatos:
GET    /api/candidatos         # Listar todos los candidatos  
GET    /api/candidatos/{id}    # Obtener candidato por ID
GET    /api/candidatos/partido/{partidoId}  # Candidatos por partido

Para Votación:
POST   /api/votar             # Registrar un voto
GET    /api/resultados        # Ver resultados
GET    /api/estadisticas      # Estadísticas de votación

Configuración Adicional Necesaria
# Server configuration
server.port=8080
server.servlet.context-path=/api

# H2 Database (para desarrollo)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Mostrar SQL en logs
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# CORS configuration (para frontend)
spring.web.cors.allowed-origins=http://localhost:3000

APLICACIÓN FUNCIONAL
✅ Spring Boot se inició correctamente
✅ Las tablas se crearon automáticamente
✅ Los datos de prueba se cargaron
✅ El servidor Tomcat está en puerto 8080
✅ Tienes el contexto path /api
 Endpoints que YA DEBEN ESTAR DISPONIBLES:
GET    http://localhost:8080/api/candidatos
GET    http://localhost:8080/api/partidos  
POST   http://localhost:8080/api/votar
GET    http://localhost:8080/api/resultados











Método
URL
Body
GET
http://localhost:8080/api/candidatos
-
GET
http://localhost:8080/api/partidos
-
GET
http://localhost:8080/api/resultados
-
POST
http://localhost:8080/api/votar
{"candidatoId": 1}

3. Probar Endpoints Básicos (GET)
Probar Lista de Candidatos:
1. Método: GET
2. URL: http://localhost:8080/api/candidatos
3. Headers: (dejar vacío por ahora)
4. Body: (vacío - no aplica para GET)



Configurar el POST para votar:
🚀 URLS DEFINITIVAS para probar:
text
✅ GET    http://localhost:8080/api/partidos
✅ GET    http://localhost:8080/api/partidos/1
✅ POST   http://localhost:8080/api/partidos
✅ GET    http://localhost:8080/api/partidos/buscar?nombre=Azul
✅ GET    http://localhost:8080/api/partidos/count
Ejemplo de POST para crear partido:
1. ENDPOINTS que probablemente tienes (basado en patrones comunes):
# Candidatos (muy probable)
GET    http://localhost:8080/api/candidatos
POST   http://localhost:8080/api/candidatos
GET    http://localhost:8080/api/candidatos/{id}

# Votos (muy probable)  
POST   http://localhost:8080/api/votos
POST   http://localhost:8080/api/votar
GET    http://localhost:8080/api/votos

# Resultados (probable)
GET    http://localhost:8080/api/resultados
GET    http://localhost:8080/api/estadisticas



ENDPOINTS POST para CandidatoController
1. CREAR CANDIDATO
ENDPOINTS POST para PartidoPoliticoController
3. CREAR PARTIDO POLÍTICO
Paso 2: Luego crear candidato usando el ID del partido
📋 PARA SABER QUÉ JSON USAR, necesito ver:
Las clases de modelo:
Candidato.java (especialmente los campos y relaciones)
PartidoPolitico.java
📋 CHECKLIST DE REQUERIMIENTOS CUMPLIDOS:
✅ Ya Completados:
API REST con Spring Boot
Entidades JPA (PartidoPolitico, Candidato, Voto)
Base de datos H2 en memoria
Repositorios Spring Data JPA
Servicios con lógica de negocio
Controladores REST funcionando
Tests unitarios pasando
Estructura de capas correcta
✅ ANÁLISIS SONARLINT
Ejecuta SonarLint en IntelliJ:
View → Tool Windows → SonarLint
Click derecho en el proyecto → SonarLint → Analyze
Resuelve cualquier issue o code smell

 CARACTERÍSTICAS DE LOS TESTS:
✅ CandidatoControllerTest cubre:
Crear candidato (POST)
Listar candidatos (GET)
Obtener candidato por ID (GET)
Eliminar candidato (DELETE)
Listar por partido (GET)
Buscar por nombre (GET)
Contar por partido (GET)
Validaciones de entrada
VotoControllerTest cubre:
Registrar voto (POST)
Obtener estadísticas (GET)
Contar votos por candidato (GET)
Contar votos por partido (GET)
Listar todos los votos (GET)
Contar total de votos (GET)
Manejo de errores
Validaciones de entrada
