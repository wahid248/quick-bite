# QuickBite

QuickBite is a food delivery platform that connects restaurants, customers,
and delivery drivers — similar in spirit to services like Uber Eats.

## Project Overview

QuickBite creates a centralized platform that brings all these pieces together:

- **Restaurants** can list their menus and receive orders
- **Customers** can browse, order, and track food deliveries
- **Delivery drivers** can pick up orders and earn money
- **Platform** manages everything from payment to delivery tracking

## How It Works

### For Restaurants
- List their menu items
- Receive orders from customers
- Manage their business operations
- Track performance metrics

### For Customers
- Browse restaurants and menus
- Place orders for food delivery
- Track their order status in real-time
- Pay securely for their meals

### For Delivery Drivers
- Accept delivery jobs from the platform
- Pick up orders from restaurants
- Deliver food to customers
- Earn money for completed deliveries

## Architecture

**Modular monolith first.** The backend is a single deployable Spring Boot
application composed of independent domain modules. Each module owns its own
domain logic; inter-module coupling goes through explicit interfaces, not
shared tables. Extraction into separate services happens only when a module
earns it (ownership boundaries, scaling pressure) — never preemptively.

```
backend/
├── app/                      # executable: bootstrap, wiring, HTTP layer
└── modules/
    └── restaurant/           # first domain module
frontend/                     # web client (later phase)
```

Stack: Java 25 · Spring Boot · Gradle (multi-module, Kotlin DSL) ·
PostgreSQL · Redis · Flyway.

## Roadmap

1. **Phase 1 — Foundation:** application skeleton, first domain module
   (restaurants), PostgreSQL + Flyway migrations
2. **Phase 2 — Core domain:** customers, orders, drivers; Redis caching;
   testing strategy
3. **Phase 3 — Scale hardening:** load testing and performance optimization
4. **Phase 4 — Distribution:** service extraction where justified,
   Kubernetes, AWS deployment

## Project Goals

This project is a learning platform for:

- **Java / Spring Boot** proficiency, transferred from a deep .NET background
- **Modular monolith architecture** — module boundaries, dependency direction,
  and when (not whether) to extract services
- **Database evolution** with Flyway migrations
- **Caching and concurrency** with Redis
- **Load testing** and performance optimization (later phases)
- **Real-world business challenges** in delivery platforms

## Key Features

### Core Functionality
- Restaurant menu management
- Customer order placement and tracking
- Driver job assignment and delivery tracking
- Payment processing system
- Real-time notifications

### Advanced Features (later phases)
- Business analytics and reporting
- Rating and review system
- Fraud detection mechanisms
- Multi-region deployment capabilities
- Auto-scaling under load

## Stretch Targets (Phase 3+)

Aspirational load-testing goals for the scale-hardening phase — not current
design targets:

- **50,000+ orders per hour**
- **10,000+ active drivers** competing for jobs
- **Real-time matching algorithms** under high concurrency
- **Distributed system scaling** challenges

## Getting Started

Requires JDK 25 (the Gradle wrapper is committed; nothing else to install).

```bash
./gradlew projects          # list modules
./gradlew build             # compile + test everything
./gradlew :backend:app:bootRun   # run the application (once the app module has a main class)
```

Progress, decisions, and conventions are tracked in [JOURNEY.md](JOURNEY.md).
