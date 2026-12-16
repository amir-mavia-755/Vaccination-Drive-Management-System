# Vaccination Drive Management System

A beginner-friendly Java Web Application developed to manage patient registration, vaccination slot booking, vaccination verification, and certificate generation.

## Project Overview

The Vaccination Drive Management System provides a simple web interface for managing vaccination-related activities.

It allows users to:
- Register patients.
- Book vaccination slots.
- Verify vaccination completion.
- Generate vaccination certificates.
- View registered patients.

## Technologies Used

- Java 17
- Java Servlets
- HTML5
- CSS3
- Apache Maven
- Apache Tomcat 10.1

## Project Structure

```text
JAVA mini project/
├── pom.xml
├── README.md
├── docs/
│   └── PROJECT_GUIDE.md
└── src/
    └── main/
        ├── java/com/vaccination/
        │   └── PatientServlet.java
        └── webapp/
            ├── index.html
            ├── style.css
            └── script.js
```

## How to Run

1. Install JDK 17.
2. Install Apache Maven.
3. Install Apache Tomcat 10.1.
4. Open the project folder in VS Code.
5. Build the project:

```bash
mvn clean package
```

6. Copy the generated WAR file from the `target` folder into Tomcat's `webapps` folder.
7. Start Tomcat.
8. Open:

```text
http://localhost:8080/Vaccination-Project-1.0/
```

## Important Note

This is an educational mini-project. Patient information is stored temporarily using Java arrays. No database or permanent storage is implemented.

The generated certificate is a demonstration certificate and is not an official medical document.