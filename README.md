# GraphQL Server with Kotlin, Spring Boot, and Netflix DGS

A production-ready GraphQL server implementation using Kotlin, Spring Boot, and Netflix DGS framework. This project demonstrates the same functionality as the Node.js/Apollo tutorial but with a type-safe, enterprise-grade approach.

## 🚀 Features

- **Type-Safe**: Kotlin's compile-time type checking
- **Enterprise-Ready**: Spring Boot framework
- **Modern GraphQL**: Netflix DGS framework
- **GraphiQL UI**: Built-in GraphQL IDE
- **In-Memory Data**: Sample data loaded from JSON files
- **Simple & Clean**: Minimal boilerplate code

## 📋 Tech Stack

- **Language**: Kotlin 2.0.21
- **Framework**: Spring Boot 3.4.0
- **GraphQL**: Netflix DGS 4.9.1
- **Build Tool**: Gradle 9.4.0
- **Java**: 17+

## 🏗️ Project Structure

```
src/main/kotlin/com/example/graphql/
├── GraphqlApplication.kt           # Main application entry point
├── model/
│   ├── Student.kt                  # Student data class
│   └── College.kt                  # College data class
├── datafetcher/
│   ├── StudentDataFetcher.kt       # Student query resolvers
│   └── CollegeDataFetcher.kt       # College query resolvers
└── service/
    └── DataService.kt              # Data management service

src/main/resources/
├── application.yml                 # Spring Boot configuration
└── schema/
    └── schema.graphqls             # GraphQL schema definition

data/
├── students.json                   # Sample student data
└── colleges.json                   # Sample college data
```

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Gradle 9.4.0 (or use the included gradlew)

### Build & Run

```bash
# Build
./gradlew clean build

# Run
./gradlew bootRun
```

Server starts on `http://localhost:8080`

## 📚 Documentation

- **[QUICKSTART.md](QUICKSTART.md)** - Quick start guide with examples
- **[IMPLEMENTATION_SUMMARY.md](IMPLEMENTATION_SUMMARY.md)** - Detailed implementation guide
- **[COMPARISON_WITH_NODEJS.md](COMPARISON_WITH_NODEJS.md)** - Comparison with Node.js version

## 🔍 Available Queries

### Students
- `students` - Get all students
- `student(id: String!)` - Get student by ID

### Colleges
- `colleges` - Get all colleges
- `college(id: String!)` - Get college by ID

## 🧪 Testing

Access GraphiQL at: `http://localhost:8080/graphiql`

Or use cURL:
```bash
curl -X POST http://localhost:8080/graphql \
  -H "Content-Type: application/json" \
  -d '{"query": "{ students { id firstName lastName } }"}'
```

## ✅ Implementation Status

All 8 phases completed:
- ✅ Phase 1: Project Setup
- ✅ Phase 2: Data Models
- ✅ Phase 3: Data Files
- ✅ Phase 4: GraphQL Schema
- ✅ Phase 5: Data Service Layer
- ✅ Phase 6: Data Fetchers
- ✅ Phase 7: Main Application
- ✅ Phase 8: Testing

## 📝 Sample Data

### Students (3 records)
- S1001: Mohtashim Mohammad (col-102)
- S1002: Kannan Sudhakaran (col-101)
- S1003: Kiran Panigrahi (col-101)

### Colleges (2 records)
- col-101: AMU (Uttar Pradesh, 5.0 rating)
- col-102: CUSAT (Kerala, 4.5 rating)

## 🔧 Configuration

Edit `src/main/resources/application.yml` to customize:
- Server port (default: 8080)
- Logging levels
- GraphiQL settings

## 📦 Dependencies

- Spring Boot Starter Web
- Netflix DGS Spring Boot Starter
- Jackson (JSON processing)
- Kotlin Standard Library

## 🎯 Next Steps

To extend this implementation:
1. Add database integration (JPA/Hibernate)
2. Implement mutations for CRUD operations
3. Add authentication/authorization
4. Implement field resolvers for relationships
5. Add comprehensive error handling
6. Write unit and integration tests

## 📄 License

This is a learning project based on the TutorialsPoint GraphQL tutorial.

