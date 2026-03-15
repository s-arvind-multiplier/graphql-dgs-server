plugins {
    kotlin("jvm") version "2.0.21"
    kotlin("plugin.spring") version "2.0.21"
    id("org.springframework.boot") version "3.4.0"
    id("io.spring.dependency-management") version "1.1.6"
}

group = "com.example"
version = "1.0.0"
java.sourceCompatibility = JavaVersion.VERSION_17

repositories {
    mavenCentral()
}

dependencies {
    // Spring Boot Web
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Spring for GraphQL — provides /graphql endpoint, GraphiQL UI, and spring.graphql.* auto-config
    implementation("org.springframework.boot:spring-boot-starter-graphql")

    // Netflix DGS — spring-graphql-integrated starter (compatible with Spring Boot 3.x)
    // NOTE: DGS 11.x requires Spring Boot 4. Stay on 9.x for Spring Boot 3.4.
    implementation("com.netflix.graphql.dgs:graphql-dgs-spring-graphql-starter:9.1.3")

    // Kotlin
    implementation("org.jetbrains.kotlin:kotlin-stdlib")
    implementation("org.jetbrains.kotlin:kotlin-reflect")

    // JSON Processing (Kotlin-aware Jackson)
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

    // Logging
    implementation("org.springframework.boot:spring-boot-starter-logging")

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    kotlinOptions {
        freeCompilerArgs = listOf("-Xjsr305=strict")
        jvmTarget = "17"
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

