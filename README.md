# JSON to CSV Desktop

Aplicación de escritorio en **Java 17** que convierte archivos **JSON** de Historias de Usuario en archivos **CSV** utilizando **Jackson** y **OpenCSV**.

---

## 🚀 Requisitos
- Java 17 o superior
- Apache Maven 3.8+
- IntelliJ IDEA (opcional, para desarrollo)

---

## 📂 Estructura del Proyecto
json-to-csv-desktop/
├── data/
│ ├── sample-userstories.json # Archivo JSON de ejemplo
│ └── output/
│ └── userstories.csv # Archivo CSV generado
├── src/
│ └── main/java/com/technoready/j2c/
│ ├── UserStory.java
│ ├── JsonReader.java
│ ├── CsvWriter.java
│ ├── ConverterService.java
│ └── UserStoriesApp.java
├── pom.xml
└── README.md

---

## ▶️ Ejecución

### Desde IntelliJ IDEA
1. Abrir el proyecto en IntelliJ.
2. Ejecutar la clase `UserStoriesApp`.
3. El archivo generado estará en `data/output/userstories.csv`.

### Desde consola con Maven
```bash
mvn clean compile exec:java -Dexec.mainClass="com.technoready.j2c.UserStoriesApp"
