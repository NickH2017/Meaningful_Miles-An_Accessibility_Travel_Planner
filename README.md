# Meaningful Miles - Vaadin Starter Project

This is a starter Vaadin + Spring Boot project for **Meaningful Miles**, an accessible travel planning prototype.

## What is included

- A **home page** with a vacation-style hero section and a short introduction
- A left-side navigation with tabs for:
  - Home
  - Hotels
  - Flights
  - Vehicles
- A **Hotels** page with sample hotel cards
- A **traveler profile selector** that changes each hotel's accessibility score
- Placeholder **Flights** and **Vehicles** views for later expansion

## Suggested next edits

- Replace the sample hotel records in `HotelService.java`
- Add user accounts and save profile preferences
- Connect scores to more detailed accessibility categories
- Add real images or branded graphics later

## Run locally

Make sure you have **Java 21** and **Maven** installed.

```bash
mvn spring-boot:run
```

Then open:

```text
http://localhost:8080
```

## Important note

This project uses the modern Vaadin Spring Boot setup pattern with:
- `vaadin-spring-boot-starter`
- `vaadin-bom`
- `vaadin-maven-plugin`

You can also generate similar projects through Vaadin Start and then drop these views into that scaffold.
