# 📋 CORRECCIONES PARA CORRER EL PROYECTO

## ✅ Archivos Generados

1. **`bd_gestion_biblioteca.sql`** - Script completo de base de datos
   - Ubicación: Raíz del proyecto
   - Importar en phpMyAdmin

---

## 🔧 1. Configurar Base de Datos

### Opción A: Usando phpMyAdmin

1. Abre **phpMyAdmin** (http://localhost/phpmyadmin)
2. Click en **"Importar"**
3. Selecciona el archivo: `bd_gestion_biblioteca.sql`
4. Click **"Continuar"**
5. ✅ Base de datos creada con datos de prueba

### Opción B: Línea de comandos

```bash
mysql -u root -p < bd_gestion_biblioteca.sql
```

---

## 🔧 2. Actualizar persistence.xml

**Archivo:** `src/main/resources/META-INF/persistence.xml`

**Cambiar:**

```xml
<!-- ANTES (solo tiene Libro) -->
<class>model.Libro</class>

<!-- DESPUÉS (agregar todas las entidades) -->
<class>model.Libro</class>
<class>model.Usuario</class>
<class>model.Prestamo</class>
<class>model.Login</class>
```

**Archivo completo corregido:**

```xml
<?xml version="1.0" encoding="UTF-8"?>
<persistence xmlns="https://jakarta.ee/xml/ns/persistence"
             xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
             version="3.0"
             xsi:schemaLocation="
             https://jakarta.ee/xml/ns/persistence
             https://jakarta.ee/xml/ns/persistence/persistence_3_0.xsd">

    <persistence-unit name="bibliotecaPU" transaction-type="RESOURCE_LOCAL">

        <provider>org.hibernate.jpa.HibernatePersistenceProvider</provider>

        <!-- TODAS LAS ENTIDADES -->
        <class>model.Libro</class>
        <class>model.Usuario</class>
        <class>model.Prestamo</class>
        <class>model.Login</class>

        <properties>
            <!-- Driver -->
            <property name="jakarta.persistence.jdbc.driver"
                      value="com.mysql.cj.jdbc.Driver"/>

            <!-- URL - AJUSTAR SI USAS OTRO HOST/PUERTO -->
            <property name="jakarta.persistence.jdbc.url"
                      value="jdbc:mysql://localhost:3306/bd_gestion_biblioteca?serverTimezone=America/Lima"/>

            <!-- Usuario de MySQL -->
            <property name="jakarta.persistence.jdbc.user"
                      value="root"/>

            <!-- Contraseña (vacío en XAMPP por defecto) -->
            <property name="jakarta.persistence.jdbc.password"
                      value=""/>

            <!-- Dialecto -->
            <property name="hibernate.dialect"
                      value="org.hibernate.dialect.MariaDBDialect"/>

            <!-- NO AUTO-CREAR TABLAS (ya las importaste) -->
            <property name="hibernate.hbm2ddl.auto"
                      value="validate"/>

            <!-- Mostrar SQL en consola -->
            <property name="hibernate.show_sql"
                      value="true"/>

            <property name="hibernate.format_sql"
                      value="true"/>
        </properties>

    </persistence-unit>
</persistence>
```

---

## 🔧 3. Compilar el Proyecto

### En Eclipse:

1. **Click derecho** en el proyecto
2. **Run As** → **Maven build...**
3. En **Goals** escribir: `clean package`
4. Click **Run**

### En Terminal:

```bash
cd /ruta/a/Gestion-de-Bibliotecas-Maven-
mvn clean package
```

✅ Si todo está bien, verás: **BUILD SUCCESS**

---

## 🔧 4. Desplegar en Tomcat

### Desde Eclipse (con plugin de Tomcat):

1. Click derecho en el proyecto
2. **Run As** → **Run on Server**
3. Seleccionar **Tomcat 10**
4. Click **Finish**

### Manual:

1. Copia el archivo: `target/LibraryManagement.war`
2. Pégalo en: `C:\Program Files\Apache Tomcat\webapps\`
   (o donde tengas instalado Tomcat)
3. Inicia Tomcat
4. Abre: http://localhost:8080/LibraryManagement/login.jsp

---

## 🔧 5. Credenciales de Prueba

Después de importar la BD, puedes usar:

**Usuario:** `admin`  
**Contraseña:** `admin123`

o

**Usuario:** `juan.perez`  
**Contraseña:** `password123`

---

## ⚠️ Errores Comunes y Soluciones

### Error: "Cannot connect to database"

**Causa:** MySQL no está corriendo o configuración incorrecta

**Solución:**
1. Inicia XAMPP y arranca MySQL
2. Verifica que el puerto sea 3306
3. Verifica usuario/contraseña en `persistence.xml`

---

### Error: "Unknown entity: model.Usuario"

**Causa:** Falta agregar la entidad en `persistence.xml`

**Solución:** Agrega `<class>model.Usuario</class>` (ver paso 2)

---

### Error: "Table 'usuarios' doesn't exist"

**Causa:** No importaste el archivo SQL

**Solución:** Importa `bd_gestion_biblioteca.sql` en phpMyAdmin

---

### Error: Build fails con "maven-war-plugin"

**Causa:** Versión desactualizada del plugin

**Solución:** Ya está corregido en el `pom.xml` (versión 3.3.2)

---

## 📊 Estructura de la Base de Datos

```
bd_gestion_biblioteca
├── usuarios (3 registros de prueba)
├── libros (5 libros de ejemplo)
├── login (3 usuarios de login)
├── prestamos (3 préstamos activos)
├── vista_prestamos_activos (vista)
├── vista_libros_disponibles (vista)
├── sp_registrar_prestamo (procedimiento)
└── sp_devolver_libro (procedimiento)
```

---

## 🚀 Pasos Rápidos (Resumen)

1. ✅ Importar `bd_gestion_biblioteca.sql` en phpMyAdmin
2. ✅ Actualizar `persistence.xml` (agregar todas las entidades)
3. ✅ Ejecutar: `mvn clean package`
4. ✅ Copiar `target/LibraryManagement.war` a Tomcat
5. ✅ Abrir: http://localhost:8080/LibraryManagement/login.jsp
6. ✅ Login con: admin / admin123

---

## 📞 ¿Problemas?

Si algo falla:
1. Verifica que MySQL esté corriendo
2. Revisa los logs de Tomcat en: `logs/catalina.out`
3. Verifica que todas las dependencias de Maven se descargaron
4. Asegúrate de usar **Java 17** (configurado en el proyecto)

---

**✨ ¡Listo! Tu proyecto debería estar corriendo.**
