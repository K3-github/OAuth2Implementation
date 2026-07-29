# Spring Boot OAuth2 Google Login

A Spring Boot application demonstrating OAuth2 authentication using Google.

## Features

- OAuth2 Login using Google
- Spring Security Integration
- Public and Protected REST APIs
- Secure configuration using Environment Variables

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Security
- OAuth2 Client
- Maven

## Project Structure

```
src
 ├── config
 ├── controller
 └── resources
```

## API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /api/public | Public API |
| GET | /api/private | Protected API (Requires Login) |

## Configuration

Create the following environment variables:

```text
GOOGLE_CLIENT_ID=your_client_id
GOOGLE_CLIENT_SECRET=your_client_secret
```

## Run

```bash
mvn spring-boot:run
```

Then open:

```
http://localhost:8080/api/public
```

or

```
http://localhost:8080/api/private
```

The private endpoint redirects to Google Login.

## Author

Krishnveer Bhagod
