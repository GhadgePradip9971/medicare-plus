## Authentication Flow and Swagger Security Design

### 1. Authentication Mechanisms

The project distinguishes between Spring Security's default HTTP Basic authentication and MediCare Plus JWT authentication.

The default generated Spring Security user is not a registered MediCare Plus patient account.

### 2. Patient Registration

Patient registration begins through Auth Service.

Endpoint:
`POST /api/v1/auth/register`

The Auth Service validates the registration request, encrypts the password using BCrypt, assigns the PATIENT role and stores the account in `medicare_auth_db`.

### 3. Patient Login

Endpoint:
`POST /api/v1/auth/login`

The Authentication Service verifies the submitted credentials and generates a JWT access token after successful authentication.

### 4. Patient Profile

Patient healthcare profile information is managed separately by Patient Service.

Auth Service and Patient Service maintain independent databases. The services reference the user's identity through an identifier rather than sharing database tables.

### 5. Swagger Security

Swagger UI and OpenAPI documentation endpoints will be publicly accessible during development.

Registration and login endpoints will also be public.

Protected endpoints will require JWT Bearer authentication after JWT security integration is implemented.

### 6. Intended Testing Flow

1. Open Swagger UI.
2. Register a test patient.
3. Log in using the registered credentials.
4. Obtain the JWT access token.
5. Use the Swagger Authorize option to provide the Bearer token.
6. Test protected endpoints.

### 7. Security Considerations

- Do not use Spring Security's generated default user as a patient account.
- Do not expose JWT signing secrets.
- Do not store plain-text passwords.
- Do not share databases between microservices.

**Status:** Architecture and authentication flow agreed; complete after security configuration and integration testing.