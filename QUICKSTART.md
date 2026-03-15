# Quick Start Guide

## Prerequisites

- Java 17 or higher
- Gradle 9.4.0 (or use the included gradlew)

## Installation & Running

### 1. Build the Project
```bash
./gradlew clean build
```

### 2. Run the Server
```bash
./gradlew bootRun
```

The server will start on `http://localhost:8080`

### 3. Access GraphiQL
Open your browser and go to:
```
http://localhost:8080/graphiql
```

## Testing Queries

### In GraphiQL UI
Copy and paste any of these queries into the GraphiQL editor:

**Get all students:**
```graphql
{
  students {
    id
    firstName
    lastName
    email
    collegeId
  }
}
```

**Get all colleges:**
```graphql
{
  colleges {
    id
    name
    location
    rating
  }
}
```

**Get specific student:**
```graphql
{
  student(id: "S1001") {
    id
    firstName
    lastName
    email
  }
}
```

**Get specific college:**
```graphql
{
  college(id: "col-101") {
    id
    name
    location
    rating
  }
}
```

### Via cURL
```bash
curl -X POST http://localhost:8080/graphql \
  -H "Content-Type: application/json" \
  -d '{"query": "{ students { id firstName lastName } }"}'
```

## Project Files

- `src/main/kotlin/` - Kotlin source code
- `src/main/resources/schema/schema.graphqls` - GraphQL schema
- `data/` - JSON data files
- `build.gradle.kts` - Gradle build configuration

## Troubleshooting

**Port already in use?**
Change the port in `src/main/resources/application.yml`:
```yaml
server:
  port: 8081
```

**Build fails?**
Make sure you have Java 11+ installed:
```bash
java -version
```

## Next Steps

See `IMPLEMENTATION_SUMMARY.md` for detailed documentation and `COMPARISON_WITH_NODEJS.md` for comparison with the Node.js implementation.

