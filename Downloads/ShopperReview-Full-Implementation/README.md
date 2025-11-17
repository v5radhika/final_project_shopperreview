ShopperReview - Full Implementation (backend + frontend)

Contents:
- backend/: Spring Boot app (entities, repos, services, controllers, security, data loader)
- frontend/: React + Vite app (pages, components, api util)

How to run backend:
- Update backend/src/main/resources/application.properties with your MySQL credentials
- From backend/: mvn spring-boot:run

How to run frontend:
- From frontend/: npm install && npm run dev

Notes:
- shopperreview.json in backend resources contains sample reviews. Replace with your 1000+ dataset if available.
- Bookmark endpoints are included as stubs; integrate Principal -> userId mapping for full behavior.
