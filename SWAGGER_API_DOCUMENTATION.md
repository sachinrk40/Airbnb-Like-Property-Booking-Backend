# Swagger API Documentation

# Airbnb-Like Property Booking Backend

## Base URL

```http
http://localhost:8080
```

## Swagger UI

```http
http://localhost:8080/swagger-ui/index.html
```

## OpenAPI JSON

```http
http://localhost:8080/v3/api-docs
```

---

# User APIs

## Create User (Host)

### Endpoint

```http
POST /api/users
```

### Request Body

```json
{
  "name": "Sachin Kudari",
  "email": "sachin.host@gmail.com",
  "role": "HOST"
}
```

### Response

```json
{
  "id": 1,
  "name": "Sachin Kudari",
  "email": "sachin.host@gmail.com",
  "role": "HOST"
}
```

---

## Create User (Guest)

```http
POST /api/users
```

### Request

```json
{
  "name": "Amit Verma",
  "email": "amit@gmail.com",
  "role": "GUEST"
}
```

---

## Get All Users

```http
GET /api/users
```

---

## Get User By Id

```http
GET /api/users/1
```

---

## Get All Hosts

```http
GET /api/users/hosts
```

---

## Get All Guests

```http
GET /api/users/guests
```

---

## Get User By Email

```http
GET /api/users/email/sachin.host@gmail.com
```

---

## Update User

```http
PUT /api/users/1
```

### Request

```json
{
  "name": "Sachin Updated",
  "email": "sachin.host@gmail.com",
  "role": "HOST"
}
```

---

## Delete User

```http
DELETE /api/users/1
```

---

# Property APIs

## Create Property

```http
POST /api/properties
```

### Request Body

```json
{
  "title": "Luxury Apartment Bangalore",
  "description": "Luxury apartment near HITEC City",
  "location": "Bangalore",
  "pricePerNight": 4500,
  "hostId": 1
}
```

### Response

```json
{
  "id": 1,
  "title": "Luxury Apartment Bangalore",
  "location": "Bangalore",
  "pricePerNight": 4500
}
```

---

## Get All Properties

```http
GET /api/properties
```

---

## Get Property By Id

```http
GET /api/properties/1
```

---

## Search Property By Location

```http
GET /api/properties/search?location=Bangalore
```

---

## Search By Price Range

```http
GET /api/properties/price?minPrice=1000&maxPrice=10000
```

---

## Popular Properties

```http
GET /api/properties/popular
```

---

## Properties By Location

```http
GET /api/properties/location?location=Hyderabad
```

---

## Properties By Host

```http
GET /api/properties/host/1
```

---

## Update Property

```http
PUT /api/properties/1
```

### Request

```json
{
  "title": "Updated Apartment",
  "description": "Updated Description",
  "location": "Bangalore",
  "pricePerNight": 5500,
  "hostId": 1
}
```

---

## Delete Property

```http
DELETE /api/properties/1
```

---

# Availability APIs

## Create Availability

```http
POST /api/availability
```

### Request Body

```json
{
  "propertyId": 1,
  "availableFrom": "2026-06-01",
  "availableTo": "2026-12-31"
}
```

---

## Get All Availability

```http
GET /api/availability
```

---

## Get Availability By Id

```http
GET /api/availability/1
```

---

## Get Availability By Property

```http
GET /api/availability/property/1
```

---

## Update Availability

```http
PUT /api/availability/1
```

### Request

```json
{
  "propertyId": 1,
  "availableFrom": "2026-08-01",
  "availableTo": "2026-12-31"
}
```

---

## Delete Availability

```http
DELETE /api/availability/1
```

---

# Booking APIs

## Create Booking

```http
POST /api/bookings
```

### Request

```json
{
  "propertyId": 1,
  "guestId": 2,
  "startDate": "2026-07-10",
  "endDate": "2026-07-12"
}
```

### Successful Response

```json
{
  "id": 1,
  "propertyId": 1,
  "guestId": 2,
  "totalPrice": 9000,
  "status": "CONFIRMED"
}
```

---

## Get All Bookings

```http
GET /api/bookings
```

---

## Get Booking By Id

```http
GET /api/bookings/1
```

---

## Cancel Booking

```http
PUT /api/bookings/1/cancel
```

### Response

```json
{
  "message": "Booking cancelled successfully"
}
```

---

## Complete Booking

```http
PUT /api/bookings/1/complete
```

### Response

```json
{
  "message": "Booking completed successfully"
}
```

---

## Get Host Bookings

```http
GET /api/bookings/host/1
```

---

## Get Guest Bookings

```http
GET /api/bookings/guest/2
```

---

## Get Property Statistics

```http
GET /api/bookings/stats/1
```

### Response

```json
{
  "propertyId": 1,
  "propertyTitle": "Luxury Apartment Bangalore",
  "totalBookings": 5,
  "confirmedBookings": 2,
  "completedBookings": 2,
  "cancelledBookings": 1,
  "totalRevenue": 45000,
  "averageRating": 4.8
}
```

---

## Get Popular Properties Statistics

```http
GET /api/bookings/popular
```

---

## Delete Booking

```http
DELETE /api/bookings/1
```

---

# Review APIs

## Create Review

```http
POST /api/reviews
```

### Request

```json
{
  "propertyId": 1,
  "guestId": 2,
  "rating": 5,
  "comment": "Excellent stay and hospitality"
}
```

### Response

```json
{
  "id": 1,
  "rating": 5,
  "comment": "Excellent stay and hospitality"
}
```

---

## Get All Reviews

```http
GET /api/reviews
```

---

## Get Review By Id

```http
GET /api/reviews/1
```

---

## Get Reviews By Property

```http
GET /api/reviews/property/1
```

---

## Get Average Rating

```http
GET /api/reviews/property/1/rating
```

### Response

```json
{
  "averageRating": 4.8
}
```

---

## Get Reviews By Guest

```http
GET /api/reviews/property/2
```

---

## Update Review

```http
PUT /api/reviews/1
```

### Request

```json
{
  "propertyId": 1,
  "guestId": 2,
  "rating": 4,
  "comment": "Good stay"
}
```

---

## Delete Review

```http
DELETE /api/reviews/1
```

---

# Validation Examples

## Invalid Email

### Request

```json
{
  "email": "invalid-email"
}
```

### Response

```json
{
  "message": "Validation Failed",
  "errors": {
    "email": "must be a valid email"
  }
}
```

---

## Overlapping Booking Validation

### Existing Booking

```text
Property : 1
10-Aug-2026 to 15-Aug-2026
```

### New Booking Request

```json
{
  "propertyId": 1,
  "guestId": 3,
  "startDate": "2026-06-12",
  "endDate": "2026-08-14"
}
```

### Response

```json
{
  "message": "Property already booked for selected dates"
}
```

---

# Booking Lifecycle

```text
REQUESTED
    ↓
CONFIRMED
    ↓
COMPLETED

OR

REQUESTED
    ↓
CONFIRMED
    ↓
CANCELLED
```

---

# HTTP Status Codes

| Status Code | Description           |
| ----------- | --------------------- |
| 200         | Success               |
| 201         | Created               |
| 400         | Validation Error      |
| 404         | Resource Not Found    |
| 409         | Booking Conflict      |
| 500         | Internal Server Error |

---

# Recommended Testing Flow

## Step 1

Create Host User

## Step 2

Create Guest User

## Step 3

Create Property

## Step 4

Create Property Availability

## Step 5

Search Property

## Step 6

Create Booking

## Step 7

View Booking Details

## Step 8

Complete Booking

## Step 9

Create Review

## Step 10

Get Average Rating

## Step 11

Get Property Statistics

## Step 12

Get Popular Properties

---

# Project Information

Project Name: Airbnb-Like Property Booking Backend

Technology Stack:

* Java 17
* Spring Boot 3
* Spring Data JPA
* Hibernate
* MySQL
* Swagger OpenAPI
* Lombok
* Maven
* SLF4J Logging

Author: Sachin
