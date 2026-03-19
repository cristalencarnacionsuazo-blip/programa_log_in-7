# Sistema de Login con Java y Base de Datos

Tres scripts completos para un sistema de login: consola, interfaz gráfica y base de datos.

---

## 📋 Archivos Incluidos

1. **database.sql** - Script de base de datos
2. **LoginConsola.java** - Login por línea de comandos
3. **LoginGUI.java** - Login con interfaz gráfica (Swing)

---

## 🔧 Requisitos

- Java JDK 8 o superior
- MySQL o MariaDB instalado
- Driver MySQL JDBC: `mysql-connector-java-8.0.x.jar`

---

## 📦 Instalación

### 1. Crear la Base de Datos

Abre MySQL y ejecuta el contenido de `database.sql`:

```bash
mysql -u root -p < database.sql
```

O en MySQL directamente:

```sql
SOURCE database.sql;
```

### 2. Descargar MySQL JDBC Driver

Descarga el driver de: https://dev.mysql.com/downloads/connector/j/

O ejecuta:
```bash
# En Windows (PowerShell)
Invoke-WebRequest -Uri "https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-java-8.0.33.jar" -OutFile "mysql-connector-java.jar"
```

---

## 🚀 Compilación y Ejecución

### Compilar (agregar el driver JDBC al classpath):

**Windows:**
```bash
javac -cp mysql-connector-java.jar LoginConsola.java
javac -cp mysql-connector-java.jar LoginGUI.java
```

### Ejecutar:

**Version Consola:**
```bash
java -cp .;mysql-connector-java.jar LoginConsola
```

**Version GUI:**
```bash
java -cp .;mysql-connector-java.jar LoginGUI
```

---

## 📝 Usuarios de Prueba

Después de ejecutar database.sql, tienes estos usuarios:

| Usuario | Contraseña | Email |
|---------|-----------|-------|
| admin | admin123 | admin@example.com |
| usuario1 | pass123 | usuario1@example.com |
| juan | juan456 | juan@example.com |

---

## ⚙️ Configuración de Conexión

Edita estos parámetros en ambos archivos Java si es necesario:

```java
private static final String URL = "jdbc:mysql://localhost:3306/login_db";
private static final String USER = "root";
private static final String PASSWORD = "";
```

- **URL**: Servidor MySQL (localhost:3306)
- **USER**: Usuario de MySQL (por defecto: root)
- **PASSWORD**: Contraseña de MySQL (dejar vacío si no hay)

---

## 🎯 Funcionalidades

### LoginConsola:
- ✓ Iniciar sesión
- ✓ Registrar nuevo usuario
- ✓ Ver lista de usuarios
- ✓ Menú interactivo

### LoginGUI:
- ✓ Interfaz gráfica intuitiva
- ✓ Login y registro
- ✓ Listar usuarios (popup)
- ✓ Cerrar sesión

---

## 🛠️ Troubleshooting

**Error: "No se puede conectar a MySQL"**
- Verifica que MySQL esté corriendo
- Revisa usuario/contraseña en el código

**Error: "ClassNotFoundException"**
- Asegúrate de incluir el driver JDBC en el classpath

**Error: "Database 'login_db' no existe"**
- Ejecuta el script database.sql nuevamente

---

## 📌 Notas

- Las contraseñas se guardan en texto plano (usa hashing en producción)
- La aplicación usa validaciones SQL básicas
- Recomendado usar PreparedStatements para evitar SQL Injection (ya implementado ✓)
