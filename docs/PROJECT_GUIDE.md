# Project Development Guide

## 1. Project Objective

The objective is to develop a simple web-based vaccination drive management system using Java Servlets.

## 2. Frontend

### index.html
Contains the forms for:
- Patient registration
- Vaccination slot booking
- Admin verification
- Certificate generation
- Viewing registered patients

### style.css
Provides the styling, layout, colours, spacing and responsive design.

### script.js
Reserved for JavaScript functionality. The current application does not require JavaScript logic.

## 3. Backend

### PatientServlet.java

This is the main backend file.

It extends `HttpServlet` and handles HTTP requests.

#### Arrays Used

The application uses arrays to store:

- Patient names
- Ages
- Phone numbers
- Vaccine names
- Vaccination dates
- Vaccination times
- Vaccination completion status

The `count` variable tracks the number of registered patients.

#### doPost()

Handles the following actions:

1. `register` – Registers a new patient.
2. `book` – Books a vaccination slot.
3. `complete` – Marks vaccination as completed.
4. `certificate` – Generates a demonstration certificate.

#### doGet()

Displays the registered patient information.

## 4. Maven Configuration

The `pom.xml` file contains project configuration.

Important settings:

- Java source version: 17
- Java target version: 17
- Packaging: WAR
- Jakarta Servlet API: 6.0.0

## 5. Build Process

Run:

```bash
mvn clean package
```

Maven compiles the Java code and packages the application into:

```text
target/Vaccination-Project-1.0.war
```

## 6. Deployment Using Tomcat

1. Copy the WAR file into Tomcat's `webapps` folder.
2. Start Tomcat using:

```bash
catalina.bat run
```

3. Open the application in a browser:

```text
http://localhost:8080/Vaccination-Project-1.0/
```

## 7. Application Workflow

Patient Registration  
↓  
Vaccination Slot Booking  
↓  
Admin Verification  
↓  
Certificate Generation

## 8. Current Limitations

- No database connectivity.
- Patient data is stored temporarily in arrays.
- Data disappears when the application restarts.
- No authentication system for administrators.
- Certificates are for demonstration purposes only.

## 9. Future Improvements

- Integrate MySQL database.
- Add administrator login.
- Add patient login.
- Implement individual patient record deletion.
- Add improved certificate verification.
- Improve input validation.