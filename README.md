# Online Pet Adoption Center (PawsConnect)

A Java web application where users can browse pets, search with filters, apply to
adopt a pet and track their application. The admin can add/delete pets and
approve or reject applications.

## Technologies
- Java (Servlets + JSP)
- JDBC with H2 database (runs inside the project, no installation needed)
- Embedded Apache Tomcat (web server starts from the code)
- Maven
- JUnit 4 (automated tests)

## Features
- Register / Login / Logout (passwords stored as SHA-256 hash)
- Roles: USER and ADMIN (a Servlet Filter protects the pages)
- Pet search filters: name/breed, type, gender, max age
- Apply to adopt a pet
- Application tracking: Pending / Approved / Rejected
- Admin: add pet, delete pet, approve / reject applications
- Input validation and error page

## Project structure
```
src/main/java/com/pawsconnect
    Main.java        starts the database and web server
    model/           User, Pet, Application
    dao/             DBConnection, DatabaseSetup, UserDAO, PetDAO, ApplicationDAO (JDBC)
    servlet/         Login, Register, Logout, PetList, AddPet, DeletePet, Apply,
                     MyApplications, AdminApplications
    filter/          AuthFilter (login + admin check)
    util/            PassUtil (password hashing)
src/main/resources   schema.sql (tables), data.sql (sample data)
src/main/webapp      JSP pages, style.css, WEB-INF/web.xml
src/test/java        JUnit tests
```

## Requirements
- JDK 8 or higher
- Maven (or an IDE like IntelliJ / Eclipse which already has Maven)

## How to run
**Option 1 - Command line**
```
mvn compile exec:java
```
**Option 2 - IDE (IntelliJ / Eclipse)**
1. Open the project folder (open the `pom.xml` as a Maven project).
2. Wait for the dependencies to download.
3. Run `src/main/java/com/pawsconnect/Main.java`.

Then open **http://localhost:8080/** in your browser.

## Run the tests
```
mvn test
```

## Logins
- Admin: `admin@paws.com` / `admin123`
- Users: click Register
