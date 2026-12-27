# MarketHub — Cross-Application REST API Integration

- **Student ID:** 73171
- **Partner student ID:** 73202
- **Partner application:** https://my-shop-fbaq.onrender.com
- **Partner repository:** https://github.com/bairus0308-star/my-shop
- **Our application:** PENDING DEPLOYMENT
- **Our repository:** https://github.com/Moyoshelton/markethub

MarketHub is a Java 17 / Spring Boot application with its own product database. It exposes CRUD through REST and calls the partner's public API from its backend. It does not access the partner database.

## API
`GET /api/products` returns only MarketHub-owned products:
```json
[{"id":1,"name":"Desk Lamp","price":49.90,"currency":"PLN"}]
```
- `GET /api/products`
- `GET /api/products/{id}`
- `POST /api/products` with `{ "name":"Desk Lamp", "price":49.90, "currency":"PLN" }`
- `PUT /api/products/{id}` with the same JSON shape
- `DELETE /api/products/{id}`

The home page retrieves `https://my-shop-fbaq.onrender.com/api/products` server-side and displays it in a separate Partner Shop section. The HTTP client has a 2-second connect timeout and 3-second read timeout. Network/HTTP/JSON errors are caught and return an empty external list, so local products continue to display.

## Run locally
Requires JDK 17+ and Maven 3.9+:
```bash
mvn spring-boot:run
```
Open http://localhost:8080.

## Environment variables
`PORT` (default 8080), `PARTNER_API_BASE_URL` (default partner URL), `DATABASE_URL` (default file-based H2), `DATABASE_USERNAME`, `DATABASE_PASSWORD`, `DATABASE_DRIVER`.

For PostgreSQL, use a JDBC URL and set `DATABASE_DRIVER=org.postgresql.Driver`.

## Architecture
```mermaid
flowchart LR
  Browser --> MarketHub[MarketHub Spring Boot]
  MarketHub --> LocalDB[(MarketHub database)]
  MarketHub -- GET /api/products --> Partner[Partner My Shop REST API]
  Partner --> PartnerDB[(Partner database)]
```
Each app reads/writes only its own database. All cross-application data is exchanged through REST/JSON.
