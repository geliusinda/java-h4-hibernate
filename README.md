# Java Flyway CRUD Homework

This project is a Java Gradle application that works with an H2 database using JDBC and Flyway migrations.

## Features

- Gradle project
- H2 database
- JDBC connection
- Flyway migrations
- Client CRUD service
- Input validation
- Gradle Wrapper

## Flyway migrations

The project uses Flyway to run database migrations automatically.

Migration files:

src/main/resources/db/migration/V1__init_db.sql  
src/main/resources/db/migration/V2__populate_db.sql

## ClientService methods

The ClientService class supports CRUD operations for clients:

long create(String name)  
String getById(long id)  
void setName(long id, String name)  
void deleteById(long id)  
List<Client> listAll()

The service validates client names and client IDs. If input data is incorrect, an exception is thrown.

## How to run

Build the project:

.\gradlew.bat clean build

Run the application:

.\gradlew.bat run

After running the application, Flyway applies migrations and the program tests client CRUD operations.

## Expected result

The application should show Flyway logs for two migrations:

Migrating schema "PUBLIC" to version "1 - init db"  
Migrating schema "PUBLIC" to version "2 - populate db"  
Successfully applied 2 migrations

Then it should print the result of client CRUD operations:

All clients:  
Created client id:  
Client by id:  
Updated client:  
Clients after delete:  
BUILD SUCCESSFUL
