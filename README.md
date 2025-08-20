# CRUD Student App with Docker

A simple Spring Boot CRUD application for managing students, containerized with Docker and deployed on **Render** using **Docker Hub**.

---

## 🚀 Features
- Create, Read, Update, Delete (CRUD) operations on Student entity
- RESTful APIs built with **Spring Boot**
- **PostgreSQL** as database
- **Dockerized** application for easy deployment
- Deployed live on **Render**

---

## 🛠️ Tech Stack
- **Backend:** Java, Spring Boot, Spring Data JPA, Hibernate
- **Database:** PostgreSQL
- **Containerization:** Docker
- **Deployment:** Render (via Docker Hub)

---

## ⚙️ Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/Raaz2/crudappwithdocker.git
cd crudappwithdocker
````

### 2. Build the Project

```bash
./mvnw clean package
```

### 3. Run Locally (without Docker)

```bash
java -jar target/crudstudentappwithdocker-0.0.1-SNAPSHOT.jar
```

### 4. Run with Docker

```bash
docker build -t crudstudentappwithdocker .
docker run -p 8080:8080 crudstudentappwithdocker
```

---

## 🌐 API Endpoints

| Method | Endpoint         | Description            |
| ------ | ---------------- | ---------------------- |
| GET    | `/students`      | Get all students       |
| GET    | `/students/{id}` | Get student by ID      |
| POST   | `/students`      | Add a new student      |
| PUT    | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete a student       |

---

## 📦 Environment Variables (Render)

Make sure to set the following environment variables in **Render**:

```env
SPRING_DATASOURCE_URL=jdbc:postgresql://<your-postgres-host>:5432/<db-name>
SPRING_DATASOURCE_USERNAME=<your-username>
SPRING_DATASOURCE_PASSWORD=<your-password>
SPRING_JPA_HIBERNATE_DDL_AUTO=update
```

---

## 📌 Deployment

* The app is deployed on Render via Docker image from Docker Hub.
* Once pushed to Docker Hub, Render automatically pulls the latest image.

---

## 👨‍💻 Author

* **Rajeev Ranjan**
  [GitHub](https://github.com/Raaz2)
