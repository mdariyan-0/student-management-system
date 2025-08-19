# 📚 Student Management System (Spring Boot + MySQL)

A **RESTful Student Management API** built with **Spring Boot**, **Hibernate (JPA)**, and **MySQL**.  
This system allows users (teachers) to **register, log in, generate tokens, and manage student records** with secure session-based authentication.  

---

## 🚀 Features
- User authentication with **session tokens**.  
- **CRUD operations** for students (Add, Update, Delete, Fetch).  
- Batch student addition.  
- Secure access: Only logged-in users with valid tokens can manage students.  
- Integrated with MySQL using **Spring Data JPA & Hibernate ORM**.  

---

## ⚙️ Tech Stack
- **Backend**: Java, Spring Boot, Spring Data JPA, Hibernate ORM  
- **Database**: MySQL  
- **Authentication**: Session Token-based login/logout  
- **Tools**: Maven, JDBC, Postman  

---

## 🔐 Authentication Flow
1. **Register** → Create a new user.  
2. **Produce Token** → Generate a session token (with name, email, password).  
3. **Login** → Authenticate using credentials + token.  
4. **Use Token** → Access student APIs with session token.  
5. **AutoLogin / Logout** → Manage session lifecycle.  

---

## 📌 API Endpoints  

### 👤 Auth APIs
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/api/register` | Registers a new user in DB |
| POST | `/auth/api/produceToken` | Generates a session token after registration |
| POST | `/auth/api/login` | Logs in the user with name, email, password, and token |
| POST | `/auth/api/logout` | Logs out the user and clears session token |
| POST | `/auth/api/autoLogin` | Auto logins if token is still active |

---

## 🧪 Auth Examples  

### Register User  
**Request**
```
POST /auth/api/register
{
  "name": "teacher1",
  "email": "teacher1@example.com",
  "password": "password123"
}
```
**Response**
```
{
  "message": "User registered successfully",
  "userId": 1
}
```

### Produce Token  
**Request**
```
POST /auth/api/produceToken
{
  "name": "teacher1",
  "email": "teacher1@example.com",
  "password": "password123"
}
```
**Response**
```
{
  "message": "Token generated successfully",
  "token": "session_token_here"
}
```

### Login User  
**Request**
```
POST /auth/api/login
{
  "name": "teacher1",
  "email": "teacher1@example.com",
  "password": "password123",
  "token": "session_token_here"
}
```
**Response**
```
{
  "message": "Login successful",
  "userId": 1,
  "token": "session_token_here"
}
```

### Auto Login  
**Request**
```
POST /auth/api/autoLogin
{
  "email": "teacher1@example.com",
  "token": "session_token_here"
}
```
**Response**
```
{
  "message": "Auto login successful",
  "userId": 1
}
```

### Logout  
**Request**
```
POST /auth/api/logout
{
  "email": "teacher1@example.com",
  "token": "session_token_here"
}
```
**Response**
```
{
  "message": "Logout successful"
}
```

---

### 👨‍🎓 Student APIs (requires valid session token)  
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/students/getAll/{token}` | Fetch all students for the logged-in user |
| POST | `/students/add` | Add a single student |
| PUT | `/students/modify/{rollno}` | Update a student’s details |
| POST | `/students/add/batch` | Add multiple students in one request |
| GET | `/students/get/{rollno}` | Fetch a single student by roll number |
| DELETE | `/students/delete/{rollno}` | Delete a student by roll number |

---

## 🧪 Student API Examples  

### Add Student  
**Request**
```
POST /students/add
{
  "name": "John Doe",
  "rollno": 101,
  "marks": 88
}
```
**Response**
```
{
  "student": {
    "name": "John Doe",
    "rollno": 101,
    "marks": 88
  },
  "responseDTO": {
    "requestType": "ADD",
    "fulfilled": true,
    "message": "Student added successfully"
  }
}
```

### Add Batch of Students  
**Request**
```
POST /students/add/batch
[
  { "name": "John Doe", "rollno": 101, "marks": 88 },
  { "name": "Jane Smith", "rollno": 102, "marks": 92 }
]
```
**Response**
```
{
  "students": [
    { "name": "John Doe", "rollno": 101, "marks": 88 },
    { "name": "Jane Smith", "rollno": 102, "marks": 92 }
  ],
  "responseDTO": {
    "requestType": "BATCH_ADD",
    "fulfilled": true,
    "message": "Batch of students added successfully"
  }
}
```

### Modify Student  
**Request**
```
PUT /students/modify/101
{
  "name": "John Doe Updated",
  "rollno": 101,
  "marks": 90
}
```
**Response**
```
{
  "student": {
    "name": "John Doe Updated",
    "rollno": 101,
    "marks": 90
  },
  "responseDTO": {
    "requestType": "UPDATE",
    "fulfilled": true,
    "message": "Student updated successfully"
  }
}
```

### Get All Students (using token)  
**Request**
```
GET /students/getAll/session_token_here
```
**Response**
```
{
  "students": [
    { "name": "John Doe", "rollno": 101, "marks": 88 },
    { "name": "Jane Smith", "rollno": 102, "marks": 92 }
  ],
  "responseDTO": {
    "requestType": "FETCH_ALL",
    "fulfilled": true,
    "message": "All students fetched successfully"
  }
}
```

### Delete Student  
**Request**
```
DELETE /students/delete/101
```
**Response**
```
{
  "student": {
    "name": "John Doe",
    "rollno": 101,
    "marks": 88
  },
  "responseDTO": {
    "requestType": "DELETE",
    "fulfilled": true,
    "message": "Student deleted successfully"
  }
}
```

---

## 🛠️ Installation & Setup
1. Clone the repo:  
   ```bash
   git clone https://github.com/mdariyan-0/student-management-system.git
   cd student-management-system
   ```

2. Configure **application.properties**:  
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
   spring.datasource.username=yourUsername
   spring.datasource.password=yourPassword
   spring.jpa.hibernate.ddl-auto=update
   ```

3. Run the project:  
   ```bash
   mvn spring-boot:run
   ```

4. API base URL:  
   ```
   http://localhost:8080
   ```

---

## 📝 Future Improvements
- Role-based access control (Teacher/Admin).  
- JWT authentication instead of session tokens.  
- React.js frontend integration.  
- Docker setup for deployment.  

---

## 👤 Author
**Md Ariyan**  
- 📧 [Email](mailto:ariyanmd922@gmail.com)  
- 💻 [GitHub](https://github.com/mdariyan-0)  
- 🌐 [LinkedIn](https://www.linkedin.com/in/md-ariyan-585a31309/)  

---
