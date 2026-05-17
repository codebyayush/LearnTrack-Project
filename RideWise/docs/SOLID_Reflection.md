# SOLID Reflection

- Single Responsibility: each class focuses on one domain concern.
- Open/Closed: new ride matching or fare strategies can be added without modifying existing service code.
- Liskov Substitution: strategy implementations can replace their interfaces safely.
- Interface Segregation: services depend only on strategy interfaces they use.
- Dependency Inversion: `RideService` depends on abstractions (`RideMatchingStrategy`, `FareStrategy`) rather than concrete implementations.
