# Yatra Marg Portal – User Authentication

## Overview
Yatra Marg Portal is a Spring Boot-based authentication module that provides secure user registration, login, and authentication functionality. It allows users to access the portal using traditional email/password authentication as well as Google OAuth2 login.

## Features

- User Registration
- User Login
- Secure Password Encryption
- JWT-based Authentication
- Google OAuth2 Authentication
- Role-based Authorization (if configured)
- MySQL Database Integration
- Secure API Access
- Environment Variable-based Configuration

## Tech Stack

- **Backend:** Java, Spring Boot
- **Security:** Spring Security, JWT, OAuth2
- **Database:** MySQL
- **ORM:** Spring Data JPA, Hibernate
- **Build Tool:** Maven
- **Authentication:** Password and Google OAuth2

## Authentication Flow

### 1. User Registration
- User provides registration details.
- Password is encrypted before storing in the database.
- User information is saved in MySQL.

### 2. User Login
- User submits email and password.
- Spring Security validates the credentials.
- JWT token is generated after successful authentication.
- The token is used to access protected APIs.

### 3. Google OAuth2 Login
- Users can log in using their Google account.
- Google OAuth2 handles identity verification.
- After successful authentication, the application processes the authenticated user's details.

### 4. JWT Authentication
- Client sends the JWT token with subsequent API requests.
- Spring Security validates the token.
- Authenticated users can access authorized resources.

## Configuration

Sensitive information is managed using environment variables instead of hardcoding credentials.

Configure the following environment variables:

| Variable | Description |
|---|---|
| DB_URL | MySQL database URL |
| DB_USERNAME | MySQL username |
| DB_PASSWORD | MySQL password |
| JWT_SECRET_KEY | JWT signing secret |
| GOOGLE_CLIENT_ID | Google OAuth Client ID |
| GOOGLE_CLIENT_SECRET | Google OAuth Client Secret |

## Run Locally

**1. Clone the repository**

```bash
git clone https://github.com/2Pallavi/Nashik.git
```

**2. Open the project**

Import the project into IntelliJ IDEA as a Maven project.

**3. Configure environment variables**

Set the required database, JWT, and Google OAuth environment variables.

**4. Run the application**

```bash
mvn spring-boot:run
```

**5. Access the application**

```text
http://localhost:8084
```

## Security Practices

- Passwords are stored in encrypted/hashed form.
- JWT secrets are managed through environment variables.
- Google OAuth credentials are not committed to GitHub.
- Protected APIs require authentication.
- Sensitive configuration values are excluded from source control.

## Author

**Pallavi Chaudhari**

B.Tech Computer Science and Engineering

GitHub: [2Pallavi](https://github.com/2Pallavi)
