# MediCare Plus – Security Architecture

## 1. Overview
MediCare Plus uses Spring Security and JWT-based stateless authentication. Users register and log in through the Auth Service. After successful authentication, the service generates a signed JWT access token.

## 2. Technologies
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- BCrypt password hashing
- JJWT
- Maven

## 3. Authentication architecture
The client communicates with AuthController through REST APIs.

Registration flow:
1. Receive registration details.
2. Validate the request.
3. Normalize the email.
4. Encode the password using BCrypt.
5. Assign PATIENT role by default.
6. Save the user in MySQL.
7. Return a safe registration response.

Login flow:
1. Receive login credentials.
2. Find the user by email.
3. Verify the password using BCrypt.
4. Check account status.
5. Generate a signed JWT.
6. Return the access token.

## 4. JWT request authentication
Protected requests include an Authorization Bearer token.

JwtAuthenticationFilter:
1. Extracts the token.
2. Extracts the email claim.
3. Loads the user through CustomUserDetailsService.
4. Validates token signature, expiration, identity and account status.
5. Creates an authenticated Spring Security principal.
6. Stores authentication in SecurityContextHolder.

## 5. Authorization architecture
The application defines four roles:
- PATIENT
- DOCTOR
- ADMIN
- BILLING_STAFF

Role authorities use the ROLE_ prefix. URL-level and method-level authorization are implemented using Spring Security.

## 6. Security principles
- Passwords are never stored in plain text.
- Public registration assigns PATIENT by default.
- Privileged roles must be assigned through controlled administrative processes.
- JWT requests are stateless.
- Tokens must have valid signatures and expiration.
- Business services must enforce their own authorization.
- Patient data access must also enforce record ownership.

## 7. Remaining implementation
- Role-based authorization verification.
- Authenticated user profile endpoint.
- Swagger Bearer authentication.
- Global exception handling.
- Postman API testing.
- Final documentation and verification.

## 8. Current status
JWT generation, login integration, database-backed user lookup and JWT request filter have been implemented. Further verification and the remaining six implementation steps are pending.
---------------------------------------------------------