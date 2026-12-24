# EDUSPHERE Testing Guide

## Added tests
- `StudentServiceTest`: Student service validation, duplicate email, search and deletion.
- `CourseServiceTest`: Course service validation and duplicate checks.
- `ResultServiceTest`: Result validation and grade persistence.
- `ResultGradeTest`: Grade boundary calculations.
- `RepositoryIntegrationTest`: JPA repository persistence using an isolated in-memory H2 database.

## Run
From the project root:

```bash
mvn clean test
```

Run only unit tests:

```bash
mvn -Dtest=StudentServiceTest,CourseServiceTest,ResultServiceTest,ResultGradeTest test
```

Run repository integration tests:

```bash
mvn -Dtest=RepositoryIntegrationTest test
```

The H2 database is in-memory and used only during tests. It does not connect to or modify the normal MySQL database.

## Important
These test files have been added based on the source in the supplied ZIP. Execute the commands in your local IntelliJ terminal to obtain actual pass/fail results. Do not report tests as passed until Maven finishes successfully. If any test fails, share the full Maven error output so the test can be corrected.
