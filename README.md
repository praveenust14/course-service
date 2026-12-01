# ClassNight course service: capstone starter project

Community evening class catalogue. A small Spring Boot service with an in-memory H2 database.

## What is here

| Path | What it is |
|---|---|
| `pom.xml` | Maven build: Spring Boot web, data JPA, validation, H2 and test libraries |
| `src/main/resources/schema.sql` | The `courses` table |
| `src/main/resources/data.sql` | The courses for your session. Loaded at every start |
| `src/main/java/com/ust/capstone/Course.java` | The course class. You turn it into a JPA entity |
| `src/main/java/com/ust/capstone/CourseService.java` | The service interface. You write the class that implements it |
| `src/test/java/com/ust/capstone/CapstoneApplicationTests.java` | A supplied test that starts the application |
| `CapstoneCheck.java` | The check program. It calls your running service and prints the result lines |
| `debug/SeatReport.java` | A standalone program with defects, for the Diagnose checkpoint |

## Commands (run them in this folder)

```
mvn spring-boot:run          start the service on http://localhost:8080  (stop it with Ctrl+C)
java CapstoneCheck.java      run the check in a second terminal while the service is running
mvn test                     run the unit tests
java debug/SeatReport.java   run the standalone report program
```

The database is rebuilt from `schema.sql` and `data.sql` every time the service starts.
While the service is running you can look at the data at http://localhost:8080/h2-console
(JDBC URL `jdbc:h2:mem:coursedb`, user `sa`, no password).

Put your own classes in `src/main/java/com/ust/capstone` and your tests in `src/test/java/com/ust/capstone`.
Do not edit `pom.xml`, `schema.sql`, `data.sql` or the check program.
