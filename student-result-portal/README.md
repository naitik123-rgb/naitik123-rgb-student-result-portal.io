# Student Result Portal – REST API

Built by **Naitik N. Taktode** | Java Full Stack Developer  
Spring Boot · Spring MVC · Hibernate (JPA) · MySQL · Maven · Postman

---

## Tech Stack

| Layer       | Technology                          |
|-------------|-------------------------------------|
| Language    | Java 17                             |
| Framework   | Spring Boot 3.2.5, Spring MVC       |
| ORM         | Hibernate via Spring Data JPA       |
| Database    | MySQL 8.x                           |
| Validation  | Bean Validation (@NotNull, @Size …) |
| Build Tool  | Maven                               |
| API Testing | Postman                             |

---

## How to Run Locally

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.x running on port 3306

### Step 1 – Configure Database
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_portal?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Step 2 – Run
```bash
mvn spring-boot:run
```
The API will start on `http://localhost:8080`  
Hibernate will auto-create the tables on first run (`ddl-auto=update`).

---

## API Endpoints

### Students

| Method | URL                        | Description           |
|--------|----------------------------|-----------------------|
| GET    | /api/students              | Get all students      |
| GET    | /api/students/{id}         | Get student by ID     |
| POST   | /api/students              | Create new student    |
| PUT    | /api/students/{id}         | Update student        |
| DELETE | /api/students/{id}         | Delete student        |

### Marks & Results

| Method | URL                                | Description              |
|--------|------------------------------------|--------------------------|
| POST   | /api/students/{studentId}/marks    | Add subject mark         |
| GET    | /api/students/{studentId}/marks    | Get all marks for student|
| PUT    | /api/marks/{markId}                | Update a mark            |
| DELETE | /api/marks/{markId}                | Delete a mark            |
| GET    | /api/students/{studentId}/result   | Calculate full result    |

---

## Postman – Step by Step Test Flow

### 1. Create a Student
**POST** `http://localhost:8080/api/students`  
Body (JSON):
```json
{
  "name": "Naitik Taktode",
  "rollNumber": "21ME001",
  "branch": "Mechanical Engineering",
  "semester": 8,
  "email": "naitiktaktode@gmail.com"
}
```
Expected: `201 Created` with student object including `id`.

### 2. Add Subject Marks (use the student ID from step 1, e.g. id=1)
**POST** `http://localhost:8080/api/students/1/marks`
```json
{ "subjectName": "Advanced Java", "marksObtained": 78, "totalMarks": 100 }
```
Repeat for more subjects:
```json
{ "subjectName": "Spring Framework", "marksObtained": 85, "totalMarks": 100 }
{ "subjectName": "Database Management", "marksObtained": 72, "totalMarks": 100 }
{ "subjectName": "Web Technologies", "marksObtained": 65, "totalMarks": 100 }
```

### 3. Calculate Result
**GET** `http://localhost:8080/api/students/1/result`

Expected response:
```json
{
  "studentId": 1,
  "studentName": "Naitik Taktode",
  "rollNumber": "21ME001",
  "branch": "Mechanical Engineering",
  "semester": 8,
  "subjects": [
    { "subjectName": "Advanced Java", "marksObtained": 78, "totalMarks": 100, "status": "PASS" },
    ...
  ],
  "totalMarksObtained": 300,
  "totalMaxMarks": 400,
  "percentage": 75.0,
  "grade": "B",
  "status": "PASS"
}
```

### 4. Test Validation (Bean Validation)
**POST** `http://localhost:8080/api/students` with invalid body:
```json
{ "name": "", "rollNumber": "", "semester": 9 }
```
Expected: `400 Bad Request` with detailed `validationErrors` map.

### 5. Test 404
**GET** `http://localhost:8080/api/students/999`  
Expected: `404 Not Found` with error message.

---

## Grade Scale

| Percentage | Grade | Remark      |
|-----------|-------|-------------|
| 90–100    | A+    | Outstanding |
| 80–89     | A     | Excellent   |
| 70–79     | B     | Very Good   |
| 60–69     | C     | Good        |
| 50–59     | D     | Average     |
| 40–49     | E     | Pass        |
| < 40      | F     | Fail        |

A student **FAILS** overall if any single subject is below 40%.

---

## How to Deploy

### Option 1 – Railway.app (Recommended – Free)
1. Push project to GitHub
2. Go to [railway.app](https://railway.app) → New Project → Deploy from GitHub
3. Add a MySQL plugin inside Railway
4. Set environment variables: `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`
5. Railway gives a public URL like `https://student-portal.up.railway.app`

### Option 2 – Render.com (Free tier)
1. Push to GitHub
2. Go to [render.com](https://render.com) → New Web Service
3. Set build command: `mvn clean package -DskipTests`
4. Set start command: `java -jar target/student-result-portal-1.0.0.jar`
5. Add a free PostgreSQL database (change driver in pom.xml accordingly)

### Option 3 – Local + Ngrok (Instant public URL for demo)
```bash
mvn spring-boot:run
ngrok http 8080
# Ngrok gives a temporary public URL — great for showing in interviews
```
