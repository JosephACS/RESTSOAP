# Sistema de Contratación de Profesores - UTEQ

## 📋 Descripción

Sistema de gestión de contratación de profesores universitarios que implementa servicios web **REST** y **SOAP**, con integración a **Firebase** para sincronización en la nube.

**Autor:** Joseph Calderón Saltos  
**Universidad:** Universidad Técnica Estatal de Quevedo (UTEQ)  
**Asignatura:** Aplicaciones Web [111]  
**Docente:** Ing. Guerrero Ulloa Gleiston Ciceron  
**Periodo:** 2025-2026 SPA

---

##  Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Web** (REST)
- **Spring Web Services** (SOAP)
- **Spring Data JPA**
- **PostgreSQL**
- **Firebase Admin SDK**
- **Lombok**
- **Maven**

---

## 📁 Estructura del Proyecto

```
sistema-profesores/
├── src/main/java/com/uteq/profesores/
│   ├── SistemaProfesoresApplication.java    # Clase principal
│   ├── model/
│   │   └── Profesor.java                    # Entidad JPA
│   ├── repository/
│   │   └── ProfesorRepository.java          # Repositorio JPA
│   ├── service/
│   │   ├── ProfesorService.java             # Lógica de negocio
│   │   └── FirebaseService.java             # Integración Firebase
│   ├── controller/
│   │   └── ProfesorController.java          # Controlador REST
│   └── soap/
│       ├── gen/                             # Clases generadas desde XSD
│       │   ├── CalcularSalarioRequest.java
│       │   ├── CalcularSalarioResponse.java
│       │   ├── ValidarCredencialesRequest.java
│       │   └── ValidarCredencialesResponse.java
│       ├── SalarioService.java              # Lógica SOAP
│       ├── SalarioEndpoint.java             # Endpoint SOAP
│       └── WebServiceConfig.java            # Configuración SOAP
├── src/main/resources/
│   ├── application.properties               # Configuración
│   └── xsd/
│       └── profesores.xsd                   # Esquema SOAP
├── database.sql                             # Script base de datos
├── pom.xml                                  # Dependencias Maven
└── README.md                                # Este archivo
```

---

## ⚙️ Configuración Previa

### 1. Requisitos

- JDK 17 o superior
- PostgreSQL (con pgAdmin4)
- IntelliJ IDEA Community
- Postman (para pruebas)
- Cuenta de Firebase (gratis)

### 2. Crear Base de Datos PostgreSQL

Abre pgAdmin4 y ejecuta:

```sql
CREATE DATABASE sistema_profesores
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8';
```

Luego ejecuta el archivo `database.sql` para crear las tablas y datos de prueba.

### 3. Configurar Firebase

1. Ve a: https://console.firebase.google.com/
2. Crea un proyecto: "sistema-profesores-uteq"
3. Ve a **Project Settings** > **Service Accounts**
4. Click en **Generate new private key**
5. Descarga el archivo JSON de credenciales
6. Guárdalo como `firebase-credentials.json` en `src/main/resources/`

4. En Firebase Console:
   - Ve a **Realtime Database**
   - Click "Create Database"
   - Selecciona ubicación (us-central1)
   - Modo: "Start in test mode"
   - Copia la URL de tu base de datos (aparece arriba, algo como: `https://sistema-profesores-uteq-default-rtdb.firebaseio.com`)

### 4. Configurar application.properties

Edita `src/main/resources/application.properties`:

```properties
# POSTGRESQL (AJUSTA CON TUS DATOS)
spring.datasource.url=jdbc:postgresql://localhost:5432/sistema_profesores
spring.datasource.username=postgres
spring.datasource.password=TU_CONTRASEÑA_AQUI

# FIREBASE (AJUSTA CON TU URL)
firebase.credentials.path=src/main/resources/firebase-credentials.json
firebase.database.url=https://TU-PROYECTO-default-rtdb.firebaseio.com
```

---

## 🏃 Ejecutar el Proyecto

### Opción 1: Desde IntelliJ IDEA

1. Abre el proyecto en IntelliJ
2. Espera a que Maven descargue las dependencias
3. Click derecho en `SistemaProfesoresApplication.java` > **Run**
4. Verás los logs indicando que el servidor arrancó en el puerto 8080

### Opción 2: Desde Terminal

```bash
cd sistema-profesores
mvn clean install
mvn spring-boot:run
```

---

## 📡 Endpoints Disponibles

### Servicio REST (JSON)

**Base URL:** `http://localhost:8080/api/profesores`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/profesores` | Obtener todos los profesores |
| GET | `/api/profesores/{id}` | Obtener profesor por ID |
| GET | `/api/profesores/activos` | Obtener solo activos |
| GET | `/api/profesores/cedula/{cedula}` | Buscar por cédula |
| GET | `/api/profesores/estado/{estado}` | Filtrar por estado |
| GET | `/api/profesores/categoria/{categoria}` | Filtrar por categoría |
| GET | `/api/profesores/buscar?termino=` | Buscar por nombre |
| GET | `/api/profesores/estadisticas` | Estadísticas generales |
| POST | `/api/profesores` | Crear nuevo profesor |
| PUT | `/api/profesores/{id}` | Actualizar profesor |
| PATCH | `/api/profesores/{id}/estado` | Cambiar estado |
| DELETE | `/api/profesores/{id}/desactivar` | Desactivar (soft delete) |
| DELETE | `/api/profesores/{id}` | Eliminar permanentemente |

### Servicio SOAP (XML)

**WSDL:** `http://localhost:8080/ws/profesores.wsdl`  
**Endpoint:** `http://localhost:8080/ws`

**Operaciones:**
1. **CalcularSalario**: Calcula salario mensual docente
2. **ValidarCredenciales**: Valida títulos académicos

---

## 🧪 Pruebas con Postman

### 1. Pruebas REST

#### Crear un Profesor (POST)

```
POST http://localhost:8080/api/profesores
Content-Type: application/json
```

Body:
```json
{
    "cedula": "0945678901",
    "nombres": "Juan Carlos",
    "apellidos": "Pérez García",
    "fechaNacimiento": "1988-05-20",
    "email": "juan.perez@uteq.edu.ec",
    "telefono": "0965432109",
    "direccion": "Av. Walter Andrade, Quevedo",
    "tituloGrado": "Ingeniero en Sistemas",
    "universidadGrado": "Universidad Técnica Estatal de Quevedo",
    "anioGraduacion": 2012,
    "numeroRegistroProfesional": "REG-2012-55555",
    "categoriaAcademica": "Agregado",
    "anosExperiencia": 10,
    "horasSemanales": 30,
    "areaEspecializacion": "Inteligencia Artificial",
    "materiasImpartir": "IA, Machine Learning, Deep Learning",
    "salarioPropuesto": 2300.00
}
```

#### Obtener Todos (GET)

```
GET http://localhost:8080/api/profesores
```

#### Buscar por Cédula (GET)

```
GET http://localhost:8080/api/profesores/cedula/0912345678
```

#### Cambiar Estado (PATCH)

```
PATCH http://localhost:8080/api/profesores/1/estado
Content-Type: application/json
```

Body:
```json
{
    "estado": "CONTRATADO"
}
```

### 2. Pruebas SOAP

#### Calcular Salario

```
POST http://localhost:8080/ws
Content-Type: text/xml
```

Body:
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:soap="http://uteq.com/profesores/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:CalcularSalarioRequest>
         <soap:categoriaAcademica>Principal</soap:categoriaAcademica>
         <soap:anosExperiencia>12</soap:anosExperiencia>
         <soap:horasSemanales>35</soap:horasSemanales>
         <soap:tieneDoctorado>true</soap:tieneDoctorado>
         <soap:tieneMaestria>true</soap:tieneMaestria>
      </soap:CalcularSalarioRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Validar Credenciales

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:soap="http://uteq.com/profesores/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:ValidarCredencialesRequest>
         <soap:tituloGrado>Ingeniero en Sistemas</soap:tituloGrado>
         <soap:institucion>Universidad Técnica Estatal de Quevedo</soap:institucion>
         <soap:anioGraduacion>2010</soap:anioGraduacion>
         <soap:numeroRegistro>REG-2010-12345</soap:numeroRegistro>
      </soap:ValidarCredencialesRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

---

## 🔥 Integración con Firebase

El sistema sincroniza automáticamente los profesores con Firebase Realtime Database:

- ✅ Al **crear** un profesor, se guarda en PostgreSQL y Firebase
- ✅ Al **actualizar**, se sincroniza en ambos
- ✅ Al **eliminar**, se borra de ambos

**Ver datos en Firebase:**
1. Ve a Firebase Console
2. Click en "Realtime Database"
3. Verás la estructura: `profesores/{firebaseId}/{datos}`

---

## 📊 Estados de Contratación

- `POSTULANTE` - Profesor que acaba de postular
- `EN_REVISION` - Candidatura en revisión
- `APROBADO` - Aprobado para contratación
- `RECHAZADO` - Candidatura rechazada
- `CONTRATADO` - Profesor contratado activamente
- `INACTIVO` - Profesor desactivado

## 🎓 Categorías Académicas

- `Auxiliar` - Recién graduado (0-4 años experiencia)
- `Agregado` - Experiencia media (5-9 años)
- `Principal` - Alta experiencia (10-14 años)
- `Titular` - Máxima categoría (15+ años)

---

## 🐛 Solución de Problemas

### Error de conexión PostgreSQL

Verifica que PostgreSQL esté corriendo:
```bash
# Windows
pg_ctl status

# Linux/Mac
sudo systemctl status postgresql
```

### Error de Firebase

Si Firebase no funciona, la aplicación seguirá funcionando pero sin sincronización en la nube. Verifica:
- Que el archivo `firebase-credentials.json` existe
- Que la URL de Firebase es correcta
- Que las reglas de Firebase permiten lectura/escritura

### Puerto 8080 en uso

Si el puerto 8080 está ocupado, cámbialo en `application.properties`:
```properties
server.port=8081
```

---

## 📚 Documentación Adicional

- **Spring Boot:** https://spring.io/projects/spring-boot
- **Spring Web Services:** https://spring.io/projects/spring-ws
- **Firebase Admin SDK:** https://firebase.google.com/docs/admin/setup
- **PostgreSQL:** https://www.postgresql.org/docs/

---

## 👨‍💻 Autor

**Joseph Calderón Saltos**  
Estudiante de Ingeniería en Software  
Universidad Técnica Estatal de Quevedo  
Email: [tu_email@uteq.edu.ec]

---

## 📄 Licencia

Este proyecto es de uso académico para la asignatura de Aplicaciones Web.

---

## 🙏 Agradecimientos

- Ing. Guerrero Ulloa Gleiston Ciceron - Docente
- Universidad Técnica Estatal de Quevedo
- Facultad de Ciencias de la Computación y Diseño Digital
