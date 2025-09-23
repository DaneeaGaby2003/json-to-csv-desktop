# Verification Checklist – Sprint 3

This document validates that the project **JSON to CSV Desktop** meets all functional, quality, and documentation requirements for Sprint 3.

---

## ✅ Functional Verification (What and Why)

- [x] **JSON File Reading**  
  *What:* The program reads a JSON file with user stories.  
  *Why:* Ensures that the input data source works correctly.

- [x] **Mapping Data to `UserStory`**  
  *What:* Each JSON object is transformed into an instance of the `UserStory` class.  
  *Why:* Guarantees that information is structured and ready for export.

- [x] **Priority Normalization**  
  *What:* Priority values are standardized to High/Medium/Low.  
  *Why:* Provides consistent formatting for reporting and analysis.

- [x] **Default Value for `status`**  
  *What:* If the `status` field is missing in JSON, the value `Pending` is assigned.  
  *Why:* Prevents missing data and ensures CSV consistency.

- [x] **CSV File Generation**  
  *What:* The program writes user stories into a CSV file with headers.  
  *Why:* Allows the data to be opened and analyzed in Excel or other tools.

- [x] **Delimiter Configuration**  
  *What:* The CSV delimiter can be defined by parameter (`--delim ,` or `--delim ;`).  
  *Why:* Provides flexibility depending on user requirements.

- [x] **Configurable Parameters (CLI / app.properties)**  
  *What:* Input/output paths and delimiter can be defined via command line or configuration file.  
  *Why:* Improves usability and portability of the application.

---

## ✅ Quality Verification (What and Why)

- [x] **Java 17 + Maven Compilation**  
  *What:* The project builds successfully with Maven.  
  *Why:* Ensures compatibility with the required environment.

- [x] **Unit Tests Execution (`mvn test`)**  
  *What:* JUnit tests were implemented to validate main flow and common errors.  
  *Why:* Confirms correct behavior and maintainability of the code.

- [x] **JavaDoc Generation (`mvn javadoc:javadoc`)**  
  *What:* Classes and methods are documented with JavaDoc.  
  *Why:* Helps other developers understand and maintain the project.

- [x] **Use of `.gitignore`**  
  *What:* Files such as `target/` and `.idea/` are excluded from the repo.  
  *Why:* Keeps the repository clean from unnecessary files.

---

## ✅ Documentation Verification (What and Why)

- [x] **Updated README**  
  *What:* A section was added describing the transformation algorithm and configurable parameters.  
  *Why:* Provides clear instructions on how the project works.

- [x] **Verification Checklist (this file)**  
  *What:* A document that confirms all requirements were validated.  
  *Why:* Evidence that all functionalities and quality criteria were checked.

- [x] **Updated GitHub Repository**  
  *What:* Source code, sample data, and documentation are published on GitHub.  
  *Why:* Core deliverable for Sprint 3.

# JSON to CSV Desktop

Develop a solution that allows data to be converted from one format to another automatically, reliably, and reusable.

---

## Sprint 3 – Transformation Algorithm & Parameters

### Transformation Algorithm
1. **Read JSON**: The application reads an array of user stories in JSON format.
2. **Map Data**: Each JSON object is mapped into a `UserStory` object.
3. **Validation**:
    - `id` is required (the process fails if missing).
    - `priority` values are normalized to High/Medium/Low.
    - If `status` is missing, the default `Pending` is assigned.
4. **Write CSV**: Data is exported into a CSV file with columns:  
   `ID, Title, Description, Priority, StoryPoints, Status`.

### Configurable Parameters
- **Command-line arguments**:  
- **Configuration file** (`src/main/resources/app.properties`):
```properties
inputJson=data/input/sample-userstories.json
outputCsv=data/output/userstories.csv
delimiter=,
