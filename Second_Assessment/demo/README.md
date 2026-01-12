# QuickShip Logistics Hub - Backend Assessment

Run with Maven:

```bash
./mvnw spring-boot:run
```

Login to obtain a token:

POST /login
Body:
{
  "username": "manager",
  "password": "managerpass"
}

Response contains `token` and `role`.

Use the token as `Authorization: Bearer <token>`.

POST /packages (MANAGER only)
Body:
{
  "destination": "City A",
  "weight": 12.5,
  "deliveryType": "STANDARD"
}

Returns 202 Accepted with created package (status PENDING). After ~3s the background scanner sets status to SORTED.

GET /analytics/revenue (MANAGER + DRIVER)
Returns total revenue for SORTED packages (weight * 2.5 each).

Swagger UI: http://localhost:8080/swagger-ui.html
