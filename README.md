# PsyHelp Web App

PsyHelp Web App is a Java Servlet/JSP web application for connecting users with psychologists.
The application supports user authentication, psychologist profiles, appointment booking, posts, comments, and a simple admin panel.

## Features

* User registration and login
* Session-based authentication
* User roles: regular user, psychologist, admin
* Psychologist profile management
* Appointment booking with psychologists
* Posts and comments
* Admin dashboard for managing users and psychologists
* PostgreSQL database integration
* Layered architecture with Servlets, Services, DAOs, and Models

## Tech Stack

* Java 9
* Java Servlets
* JSP / JSTL
* JDBC
* PostgreSQL
* Maven
* Lombok
* Jackson
* HTML / CSS / JavaScript

## Project Structure

```text
src/main/java/ru/itis/psyhelp
├── daos          # Data access layer
├── dtos          # Data transfer objects
├── filters       # Request filters and role access control
├── listeners     # Application initialization
├── models        # Domain models
├── services      # Business logic layer
├── servlets      # HTTP request handlers
└── utils         # Database schema

src/main/webapp
├── WEB-INF       # JSP views and web configuration
└── static        # CSS, JavaScript, images
```

## Database

The project uses PostgreSQL.

Database schema is located here:

```text
src/main/java/ru/itis/psyhelp/utils/db.sql
```

Before running the application, create a PostgreSQL database and execute the SQL script from `db.sql`.

Example:

```bash
psql -U postgres -d psyhelp -f src/main/java/ru/itis/psyhelp/utils/db.sql
```

## Configuration

Database connection is initialized in the application listener.

For local development, configure:

* database URL
* username
* password

Recommended approach: store database credentials in environment variables or in a local configuration file that is not committed to Git.

## Build

```bash
mvn clean package
```

After successful build, the WAR file will be created in the `target` directory.

## Run

Deploy the generated WAR file to Apache Tomcat.

Example:

```bash
cp target/psyhelp-web-app.war $TOMCAT_HOME/webapps/
```

Then open the application in your browser:

```text
http://localhost:8080/psyhelp-web-app
```

## Main Pages

* `/` — home page with posts
* `/register` — user registration
* `/login` — user login
* `/appointments/new` — create appointment
* `/appointments` — user appointments
* `/psychologist/profile` — psychologist profile
* `/admin/dashboard` — admin panel

## What I Practiced

While building this project, I practiced:

* Java web development without Spring Boot
* Servlet lifecycle and request handling
* JSP rendering
* Session-based authentication
* Role-based access control
* DAO and Service layers
* Working with PostgreSQL through JDBC
* Building WAR applications with Maven

## Future Improvements

* Move database configuration to environment variables
* Add unit and integration tests
* Add Docker Compose for PostgreSQL and Tomcat
* Improve validation and error handling
* Add REST API endpoints
* Improve UI and responsive layout
* Add password reset flow
* Add migration tool such as Liquibase or Flyway
