# JSON to CSV Desktop

Desktop application in **Java 17** that converts **JSON** files of User Stories into **CSV** files using **Jackson** and **OpenCSV**.

---

## 🚀 Requirements
- Java 17 or higher
- Apache Maven 3.8+
- IntelliJ IDEA (optional, for development)

---

## 📂 Project Structure
json-to-csv-desktop/
├── data/
│ ├── sample-userstories.json # Sample JSON file
│ └── output/
│ └── userstories.csv # Generated CSV file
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

## ▶️ Execution

### From IntelliJ IDEA
1. Open the project in IntelliJ.
2. Run the class `UserStoriesApp`.
3. The generated file will be located at `data/output/userstories.csv`.

### From Maven Console
```bash
mvn clean compile exec:java -Dexec.mainClass="com.technoready.j2c.UserStoriesApp"

---


