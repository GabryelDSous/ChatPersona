# Chat Persona
REST API for creating AI-powered characters and managing persistent conversations. Users can create custom personas, start conversations, and interact with AI-generated responses while preserving chat history. The application follows Clean Architecture principles and integrates with modern LLM providers.

## Technologies
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL
- Maven
- Flyway
- Spring AI

## Features
- User registration and authentication
- JWT-based authorization
- Create, update and delete characters
- Search characters by name
- Start conversations with characters
- Persistent chat history stored in PostgreSQL
- AI-generated responses through Spring AI
- Role-based access control
- Update and delete conversation message
- Empty messages interpreted as "continue previous response"


## User
| Method | Endpoit | Description |
|---|---|---|
| POST | /users/register | User Register |
| POST | /users/login | User Login |
| GET | /users/me | Get current use |
| DELETE | /users/me | Delete current user |

## Character 
| Method | Endpoit | Description |
|---|---|---|
| POST | /characters | Create character |
| GET | /characters?name= | List character by name |
| PUT | /characters/{id} | Update character by id |
| DELETE | /characters/{id} | Delete character by id |

## Conversation
| Method | Endpoit | Description |
|---|---|---|
| POST | /conversations | Start conversation |
| GET | /conversations/me | List my conversations |
| DELETE | /conversations/{id} | Delete conversation by id |

## Message
| Method | Endpoit | Description |
|---|---|---|
| POST | /conversation/{id}/messages | Send a message |
| PUT | /conversation/{id}/messages/{messageId} | Update messages |
| DELETE | /conversations/{id}/messages/{messageId} | Delete message |

## JSON Requests
### User Registration
`POST: users/register`
```JSON
{
    "name":"First User",
    "email":"firstuser@email.com",
    "password":"12345abc"
}
```
### User Login
`POST: users/login`
```JSON
{
    "email":"firstuser@email.com",
    "password":"12345abc"
}
```

### Character Creation
`POST: /characters`
```JSON
{
    "name":"Character Name",
    "tagline":"This is my character",
    "description":"Character is a Java Junior Developer",
    "greeting":"*(I'm building a new project)* Hello {{user}}."
}
```

### Conversation Create
`POST: /conversations`
```JSON
{
    "characterId":"2c96bf3c-f80d-4fc7-803b-aafc030fea74"
}
```
### Send Message
`POST: conversations/{id}/messages`
```JSON
{
    "content":"Hello, what are you doing"
}
```

## Project Architecture
The project follows Clean Architecture principles.

```text
src
├── user
│   ├── domain
│   ├── application
│   └── infrastructure
│
├── character
│   ├── domain
│   ├── application
│   └── infrastructure
│
└── conversation
    ├── domain
    ├── application
    └── infrastructure
```

## How to Run the Project
### Requirements
- Java 21
- Maven
- PostgreSQL
- AI API Key

### Clone project
```BASH
https://github.com/GabryelDSous/ChatPersona.git
```
### Configure `application.properties`
```properties
spring.application.name=ChatPersona
spring.datasource.url=jdbc:postgresql://localhost:5432/chatpersona
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}

spring.ai.openai.api-key=${YOUR_API_KEY}
spring.ai.openai.base-url=https://api.groq.com/openai
spring.ai.openai.chat.options.model=llama-3.3-70b-versatile

spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.options.model=llama3

spring.jpa.hibernate.ddl-auto=validate

jwt.secret=${JWT_SECRET}
```

### Run the Application
```bash
mvn spring-boot:run
```

## Future Improvements
- Multiple AI providers
- User personas
- Web frontend
