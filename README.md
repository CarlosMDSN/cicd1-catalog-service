## Lab 9 – Mockito and MockMvc Testing

### Overview

In this lab, I implemented unit tests using Mockito and controller tests using MockMvc for the Catalog microservice.

### Running the tests

```powershell
.\mvnw.cmd test
```

To perform a full build and verification:

```powershell
.\mvnw.cmd clean verify
```

### Test results

- Mockito: 4/4 tests passed.
- MockMvc: 4/4 tests passed.
- Full Maven build: BUILD SUCCESS.

### Reflection Questions

**1. What is the difference between @Mock and @MockitoBean?**

`@Mock` creates a mock object for unit testing without loading the Spring application context. `@MockitoBean` replaces a Spring bean with a mock inside the Spring application context.

**2. Why does ProductServiceTest require two mocked repositories?**

ProductService depends on ProductRepository and CategoryRepository. Both repositories are mocked to test the service independently without connecting to a real database.

**3. Why is checking HTTP 200 alone not enough?**

HTTP 200 only confirms that the request was successful. Checking the JSON response ensures that the correct data and structure are returned.

**4. Why do we verify that save() is never called when the category is unknown?**

This ensures that an invalid product is not saved when its category does not exist. It also confirms that the service correctly rejects invalid requests.

**5. Would these tests detect an incorrect JPQL JOIN query?**

No. The repositories and service are mocked in these tests, so the actual JPQL query is not executed. A JPA integration test using a database would be required to verify the query.