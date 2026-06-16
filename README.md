# Airbnb-Like Property Booking Backend

## Project Overview

Airbnb-Like Property Booking Backend is a RESTful Spring Boot application that enables hosts to list 
rental properties and guests to search, book, and review properties. The system handles property 
availability, booking lifecycle management, booking validation, review management, and property 
statistics while preventing overlapping bookings.

---

## Features

### User Management

* Register Host and Guest users
* View user details
* Update user information
* Delete users
* Fetch all Hosts and Guests

### Property Management

* Create property listings
* Update property details
* Delete properties
* View property details
* Search properties by location
* Filter properties by price range
* Fetch popular properties

### Property Availability

* Add availability periods
* Update availability dates
* Delete availability
* Check property availability

### Booking Management

* Create booking requests
* Validate booking availability
* Prevent overlapping bookings
* Calculate total booking price
* Booking lifecycle management:

    * REQUESTED
    * CONFIRMED
    * CANCELLED
    * COMPLETED
* View booking history
* Cancel bookings
* Complete bookings

### Review Management

* Add property reviews
* View property reviews
* Calculate average property rating
* Allow reviews only after completed stays

### Statistics

* Property booking statistics
* Total bookings
* Revenue calculation
* Average ratings
* Popular property reports

---

## Technology Stack

| Technology      | Version           |
|-----------------|-------------------|
| Java            | 17                |
| Spring Boot     | 3.x               |
| Spring Data JPA | Latest            |
| Hibernate       | ORM               |
| MySQL           | 8+                |
| Maven           | Build Tool        |
| Lombok          | Code Reduction    |
| Swagger OpenAPI | API Documentation |
| SLF4J           | Logging           |

---

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.propertybooking
│   │       ├── controller
│   │       ├── service
│   │       │   ├── impl
│   │       ├── repository
│   │       ├── entity
│   │       ├── dto
│   │       │   ├── request
│   │       │   └── response
│   │       ├── mapper
│   │       ├── exception
│   │       ├── enums
│   │       ├── config
│   │
│   └── resources
│       ├── application.properties
│       ├── data.sql
│       └── schema.sql

```

---

## Database Entities

### User

```text
id
name
email
role
createdAt
```

### Property

```text
id
title
description
location
pricePerNight
hostId
createdAt
```

### PropertyAvailability

```text
id
propertyId
availableFrom
availableTo
```

### Booking

```text
id
propertyId
guestId
startDate
endDate
totalPrice
status
createdAt
```

### Review

```text
id
propertyId
guestId
rating
comment
createdAt
```

---

## Enum Types

### UserRole

```java
HOST
GUEST;
```

### BookingStatus

```java
REQUESTED
CONFIRMED;
CANCELLED
COMPLETED;
```

---

## Booking Validation Rules

### Availability Validation

* Property must be available during requested dates.
* Booking dates must fall within availability range.

### Overlapping Booking Validation

The system prevents multiple bookings for the same property during overlapping periods.

Example:

```text
Existing Booking:
10 Jun - 15 Jun

New Booking:
12 Jun - 14 Jun

Result:
Booking Rejected
```

---

## API Endpoints

### User APIs

| Method | Endpoint                 |
|--------|--------------------------|
| POST   | /api/users               |
| GET    | /api/users               |
| GET    | /api/users/{id}          |
| GET    | /api/users/hosts         |
| GET    | /api/users/guests        |
| GET    | /api/users/email/{email} |
| PUT    | /api/users/{id}          |
| DELETE | /api/users/{id}          |

---

### Property APIs

| Method | Endpoint                      |
|--------|-------------------------------|
| POST   | /api/properties               |
| GET    | /api/properties               |
| GET    | /api/properties/{id}          |
| GET    | /api/properties/search        |
| GET    | /api/properties/price         |
| GET    | /api/properties/popular       |
| GET    | /api/properties/location      |
| GET    | /api/properties/host/{hostId} |
| PUT    | /api/properties/{id}          |
| DELETE | /api/properties/{id}          |

---

### Availability APIs

| Method | Endpoint                                |
|--------|-----------------------------------------|
| POST   | /api/availability                       |
| GET    | /api/availability                       |
| GET    | /api/availability/{id}                  |
| GET    | /api/availability/property/{propertyId} |
| PUT    | /api/availability/{id}                  |
| DELETE | /api/availability/{id}                  |

---

### Booking APIs

| Method | Endpoint                         |
|--------|----------------------------------|
| POST   | /api/bookings                    |
| GET    | /api/bookings                    |
| GET    | /api/bookings/{id}               |
| PUT    | /api/bookings/{id}/cancel        |
| PUT    | /api/bookings/{id}/complete      |
| GET    | /api/bookings/host/{hostId}      |
| GET    | /api/bookings/guest/{guestId}    |
| GET    | /api/bookings/stats/{propertyId} |
| GET    | /api/bookings/popular            |
| DELETE | /api/bookings/{id}               |

---

### Review APIs

| Method | Endpoint                                  |
|--------|-------------------------------------------|
| POST   | /api/reviews                              |
| GET    | /api/reviews                              |
| GET    | /api/reviews/{id}                         |
| GET    | /api/reviews/property/{propertyId}        |
| GET    | /api/reviews/property/{propertyId}/rating |
| GET    | /api/reviews/property/{guestId}           |
| PUT    | /api/reviews/{id}                         |
| DELETE | /api/reviews/{id}                         |

---

## Entity Relationship Diagram

![ER Diagram](docs/ER-Diagram.png)

---

## Swagger Documentation

After running the application:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

---

## MySQL Configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/property_booking_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=create-drop

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.sql.init.mode=always
spring.jpa.defer-datasource-initialization=true
```

---

## Running the Project

### Clone Repository

```bash
git clone https://github.com/sachinrk40/Airbnb-Like-Property-Booking-Backend.git
```

### Navigate

```bash
cd airbnb-property-booking
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

---

## Testing Flow

### Step 1

Create Host User

### Step 2

Create Guest User

### Step 3

Create Property

### Step 4

Add Property Availability

### Step 5

Search Property

### Step 6

Create Booking

### Step 7

Complete Booking

### Step 8

Add Review

### Step 9

View Statistics


---

## Author

Sachin

Advanced Spring Boot Assignment

Airbnb-Like Property Booking Backend
