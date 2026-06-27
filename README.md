# Bajaj Finserv Health Limited (BFHL) Qualifying Assessment REST API

This repository contains a complete, production-ready, highly optimized Java Spring Boot application built for the Bajaj Finserv Health Limited (BFHL) qualifying assessment. It implements the `/bfhl` and `/health` REST APIs in a clean, layered architecture with robust exception handling and comprehensive unit tests.

---

## 🚀 Live Demo & API Endpoints

*   **GET `/health`**: Returns the health status of the application.
*   **POST `/bfhl`**: Classifies input data into numbers, alphabets, and special characters, and processes them according to the requested business logic.

---

## 🛠️ Tech Stack

*   **Java 21** (fully compatible with JDK 17 to JDK 25)
*   **Spring Boot 3.3.0** (REST Controllers, Dependency Injection)
*   **Maven** (Build Tool)
*   **JUnit 5 & MockMvc** (Unit and integration testing)
*   **Docker** (Containerization for seamless deployment)

---

## 📂 Project Directory Structure

The project follows a standard layered architecture separating API controllers, DTOs, business services, and exception handlers:

```text
Bajaj/
├── pom.xml                     # Maven project configuration
├── Dockerfile                  # Multi-stage production Docker build
├── .dockerignore               # Docker ignore rules
├── postman_collection.json     # Postman collection for API testing
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── bajaj/
│   │   │           └── bfhl/
│   │   │               ├── BfhlApplication.java      # Application main runner
│   │   │               ├── controller/
│   │   │               │   ├── BfhlController.java   # POST /bfhl controller
│   │   │               │   └── HealthController.java # GET /health controller
│   │   │               ├── dto/
│   │   │               │   ├── BfhlRequest.java      # Request payload DTO
│   │   │               │   ├── BfhlResponse.java     # Response payload DTO
│   │   │               │   └── HealthResponse.java   # Health check response DTO
│   │   │               ├── service/
│   │   │               │   ├── BfhlService.java      # Service interface (SOLID)
│   │   │               │   └── impl/
│   │   │               │       └── BfhlServiceImpl.java # Service business logic implementation
│   │   │               ├── util/
│   │   │               │   └── BfhlUtil.java         # Classification and string manipulation utility
│   │   │               └── exception/
│   │   │                   ├── ErrorResponse.java    # Standardized error structure
│   │   │                   ├── InvalidDataException.java # Custom validation runtime exception
│   │   │                   └── GlobalExceptionHandler.java # @ControllerAdvice for centralized errors
│   │   └── resources/
│   │       └── application.properties                # Configuration (Ports, User profile metadata)
│   └── test/
│       └── java/
│           └── com/
│               └── bajaj/
│                   └── bfhl/
│                       ├── BfhlApplicationTests.java    # Boot context loading test
│                       ├── controller/
│                       │   ├── BfhlControllerTest.java  # MockMvc controller tests for POST /bfhl
│                       │   └── HealthControllerTest.java # MockMvc controller tests for GET /health
│                       └── service/
│                           └── BfhlServiceImplTest.java # JUnit 5 service layer logic tests
```

---

## ⚙️ Core Logic Implementations

### Classification & Parsing
1.  **Numbers**: Checks if characters match standard integers using regex `^-?\d+$`. Valid numbers are classified into:
    *   **Even Numbers**: Divisible by 2.
    *   **Odd Numbers**: Not divisible by 2.
    *   *Note*: The original string representation is kept in the response arrays.
2.  **Alphabets**: Checks if characters are letters using regex `^[a-zA-Z]+$`. All letters are collected, converted to uppercase in the `alphabets` response list, and individually split for generating the `concat_string`.
3.  **Special Characters**: Anything that is neither numeric nor alphabetic is classified here.

### Sum Calculation
*   All valid numbers are parsed into `java.math.BigInteger` to ensure arbitrary precision (prevents overflow for very large input integers) and summed. The final sum is returned as a string representation of the total (e.g. `"339"`).

### Alternating Case Concat Algorithm (`concat_string`)
1.  Extracts all individual alphabetic characters from the input strings (e.g. `["A", "ABCD"]` becomes `['A', 'A', 'B', 'C', 'D']`).
2.  Reverses the collected list of characters.
3.  Joins them by applying alternating case starting with **Uppercase** (Index 0 -> Upper, Index 1 -> Lower, Index 2 -> Upper, etc.).

---

## 🔧 Setup & Configuration

You can customize the metadata returned in the response (`user_id`, `email`, `roll_number`) by editing `src/main/resources/application.properties`:

```properties
bfhl.user.id=your_name_ddmmyyyy
bfhl.user.email=YOUR_EMAIL
bfhl.user.roll-number=YOUR_ROLL
```

---

## 💻 Build and Run Locally

Ensure you are in the project root directory containing the `mvnw` wrapper.

### 1. Build the application
To compile code and package the JAR, run:
```bash
./mvnw clean package
```

### 2. Run Unit Tests
To execute all 11 JUnit 5 test cases and MockMvc endpoint verifications:
```bash
./mvnw clean test
```

### 3. Start the Application
To run the Spring Boot application locally on port `8080`:
```bash
./mvnw spring-boot:run
```

---

## 🐳 Docker Build and Run

To run in an isolated container environment:

1.  **Build Docker Image**:
    ```bash
    docker build -t bfhl-api .
    ```
2.  **Run Container**:
    ```bash
    docker run -p 8080:8080 bfhl-api
    ```

---

## 🌐 API Specifications & Curl Examples

### 1. GET `/health`
Returns the status of the service. Used by hosting platforms to monitor application health.

*   **Request URL**: `http://localhost:8080/health`
*   **Method**: `GET`
*   **Sample Curl**:
    ```bash
    curl -X GET http://localhost:8080/health
    ```
*   **Response JSON (200 OK)**:
    ```json
    {
      "status": "UP",
      "message": "Application is running successfully"
    }
    ```

### 2. POST `/bfhl`
Processes and classifies elements.

*   **Request URL**: `http://localhost:8080/bfhl`
*   **Method**: `POST`
*   **Headers**: `Content-Type: application/json`
*   **Sample Curl (Example A)**:
    ```bash
    curl -X POST http://localhost:8080/bfhl \
      -H "Content-Type: application/json" \
      -d '{"data":["a","1","334","4","R","$"]}'
    ```
*   **Response JSON (200 OK)**:
    ```json
    {
      "is_success": true,
      "user_id": "your_name_ddmmyyyy",
      "email": "YOUR_EMAIL",
      "roll_number": "YOUR_ROLL",
      "odd_numbers": ["1"],
      "even_numbers": ["334","4"],
      "alphabets": ["A","R"],
      "special_characters": ["$"],
      "sum": "339",
      "concat_string": "Ra"
    }
    ```

*   **Sample Curl (Example B)**:
    ```bash
    curl -X POST http://localhost:8080/bfhl \
      -H "Content-Type: application/json" \
      -d '{"data":["2","a","y","4","&","-","*","5","92","b"]}'
    ```
*   **Response JSON (200 OK)**:
    ```json
    {
      "is_success": true,
      "user_id": "your_name_ddmmyyyy",
      "email": "YOUR_EMAIL",
      "roll_number": "YOUR_ROLL",
      "odd_numbers": ["5"],
      "even_numbers": ["2","4","92"],
      "alphabets": ["A","Y","B"],
      "special_characters": ["&","-","*"],
      "sum": "103",
      "concat_string": "ByA"
    }
    ```

*   **Sample Curl (Empty Payload)**:
    ```bash
    curl -X POST http://localhost:8080/bfhl \
      -H "Content-Type: application/json" \
      -d '{"data":[]}'
    ```
*   **Response JSON (200 OK)**:
    ```json
    {
      "is_success": true,
      "user_id": "your_name_ddmmyyyy",
      "email": "YOUR_EMAIL",
      "roll_number": "YOUR_ROLL",
      "odd_numbers": [],
      "even_numbers": [],
      "alphabets": [],
      "special_characters": [],
      "sum": "0",
      "concat_string": ""
    }
    ```

*   **Sample Curl (Invalid JSON / Bad Request)**:
    ```bash
    curl -X POST http://localhost:8080/bfhl \
      -H "Content-Type: application/json" \
      -d '{"invalid_field":[]}'
    ```
*   **Response JSON (400 Bad Request)**:
    ```json
    {
      "is_success": false,
      "error": "Bad Request",
      "message": "Data field must not be null"
    }
    ```

---

## 📬 Postman Collection Import

1.  Open Postman.
2.  Click **Import** in the top-left.
3.  Choose the `postman_collection.json` file located in the root of this project.
4.  Optionally, configure the collection variable `BASE_URL` if you deploy the project (default is `http://localhost:8080`).

---

## ☁️ Deployment Instructions

### Option 1: Render (Recommended)
1.  Create a free account on [Render](https://render.com/).
2.  Click **New +** and select **Web Service**.
3.  Connect your GitHub repository.
4.  Configure the settings:
    *   **Runtime**: `Docker` (automatically detects the `Dockerfile`)
    *   **Branch**: `main`
    *   **Region**: Select the closest region
    *   **Plan**: `Free`
5.  Under **Advanced**, click **Add Environment Variable** to override default configuration properties dynamically at runtime if desired:
    *   `BFHL_USER_ID`: `your_name_ddmmyyyy`
    *   `BFHL_USER_EMAIL`: `YOUR_EMAIL`
    *   `BFHL_USER_ROLL_NUMBER`: `YOUR_ROLL`
6.  Click **Deploy Web Service**. Render will build the Docker container and expose a public URL (e.g. `https://bfhl-api-xxxx.onrender.com`).

### Option 2: Railway
1.  Log in to [Railway.app](https://railway.app/).
2.  Click **New Project** -> **Deploy from GitHub repo**.
3.  Connect your repository.
4.  Railway will automatically detect the `Dockerfile` and configure port binding using the environment `PORT` variable.
5.  Optionally add environment variables in the **Variables** tab (`BFHL_USER_ID`, etc.).
6.  Generate a public domain from the **Settings** tab.
