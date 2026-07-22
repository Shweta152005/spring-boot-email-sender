# Spring Boot Email Sender

## Description

A Spring Boot application that demonstrates sending emails using Spring Mail (JavaMailSender). The application exposes a REST API to send an email with a predefined subject and message.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Mail
- Maven

## Features

- Send email using Gmail SMTP
- REST API implementation
- JavaMailSender integration
- Simple and lightweight project

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   ├── controller/
│   │   └── EmailVerificationApplication.java
│   └── resources/
│       └── application.properties.example
```

## API Endpoint

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /send | Sends an email |

## Configuration

Create an `application.properties` file using the provided `application.properties.example`.

Example:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

## How to Run

1. Clone the repository.

```bash
git clone https://github.com/Shweta152005/spring-boot-email-sender.git
```

2. Open the project in Eclipse or IntelliJ IDEA.

3. Configure your Gmail email address and App Password.

4. Run the Spring Boot application.

5. Open your browser or Postman and access:

```
http://localhost:8080/send
```

6. The application sends an email to the configured recipient.

## Future Improvements

- Send email to dynamic recipients
- HTML email support
- Email attachments
- OTP generation
- Email verification using tokens
- Swagger/OpenAPI documentation

## Author

**Shweta Patil**

- GitHub: https://github.com/Shweta152005
- LinkedIn: https://www.linkedin.com/in/shwetapatil05/