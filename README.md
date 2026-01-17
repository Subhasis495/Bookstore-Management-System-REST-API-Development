# 📚 Bookstore API

A RESTful API for managing a bookstore with user authentication, book inventory, and order management built with Spring Boot.

## 🚀 Features

- **User Authentication & Authorization**
  - JWT-based authentication
  - Role-based access control (ADMIN, CUSTOMER)
  - User registration and login

- **Book Management**
  - CRUD operations for books
  - Search and filter books by title, author, genre
  - Pagination support
  - Stock management

- **Order Management**
  - Create orders with multiple items
  - View order history (customer-specific)
  - Admin order management
  - Order status tracking (PENDING, SHIPPED, DELIVERED)
  - Payment status tracking

- **API Documentation**
  - Swagger/OpenAPI documentation
  - Interactive API testing interface

## 🛠️ Tech Stack

- **Framework**: Spring Boot 3.4.1
- **Language**: Java 17
- **Database**: MySQL
- **Security**: Spring Security + JWT
- **Build Tool**: Maven
- **Documentation**: Swagger/OpenAPI 3

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+ (or use a cloud database)
- Git

## 🔧 Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/bookstore-api.git
cd bookstore-api
```

### 2. Database Setup

Create a MySQL database:

```sql
CREATE DATABASE bookstore_db;
```

Or the database will be created automatically if you have the `createDatabaseIfNotExist=true` option in your connection URL.

### 3. Configure Application

Copy the example properties file and update with your database credentials:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Edit `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=your_username
spring.datasource.password=your_password

# JWT Configuration (generate a secure secret key)
jwt.secret=your-secret-key-must-be-at-least-256-bits-long
jwt.expiration=86400000
```

### 4. Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## 📖 API Documentation

Once the application is running, access the Swagger UI at:

```
http://localhost:8080/swagger-ui/index.html
```

**Alternative URLs to try:**
- `http://localhost:8080/swagger-ui.html` (older versions)
- `http://localhost:8080/swagger-ui/` (redirects to index.html)

**OpenAPI JSON:**
```
http://localhost:8080/v3/api-docs
```

**OpenAPI YAML:**
```
http://localhost:8080/v3/api-docs.yaml
```

## 🔐 API Endpoints

### Authentication

- `POST /api/register` - Register a new user
- `POST /api/login` - Login and get JWT token

### Books (Public - GET only)

- `GET /api/books` - Get all books (with pagination and filters)
- `GET /api/books/{id}` - Get book by ID

### Books (Admin only)

- `POST /api/books` - Create a new book
- `PUT /api/books/{id}` - Update a book
- `DELETE /api/books/{id}` - Delete a book

### Orders

- `GET /api/orders` - Get all orders (Admin only)
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders/my-orders` - Get current user's orders (Customer only)
- `POST /api/orders` - Create a new order (Customer only)
- `PUT /api/orders/{id}/status` - Update order status (Admin only)

## 📝 Example Requests

### Register a User

```bash
curl -X POST http://localhost:8080/api/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "Password123",
    "role": "CUSTOMER"
  }'
```

### Login

```bash
curl -X POST http://localhost:8080/api/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "Password123"
  }'
```

### Create a Book (Admin)

```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "genre": "Programming",
    "isbn": "978-0132350884",
    "price": 29.99,
    "stockQuantity": 100,
    "description": "A handbook of agile software craftsmanship."
  }'
```

### Create an Order (Customer)

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "items": [
      {
        "bookId": 1,
        "quantity": 2
      }
    ]
  }'
```

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

## 📁 Project Structure

```
bookstore-api/
├── src/
│   ├── main/
│   │   ├── java/com/bookstore/api/
│   │   │   ├── config/          # Configuration classes
│   │   │   ├── controller/       # REST controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entity/          # JPA entities
│   │   │   ├── exception/       # Custom exceptions
│   │   │   ├── repository/      # Data access layer
│   │   │   ├── security/        # Security configuration
│   │   │   └── service/         # Business logic
│   │   └── resources/
│   │       └── application.properties
│   └── test/                    # Test files
├── pom.xml
└── README.md
```

## 🔒 Security

- JWT tokens are used for authentication
- Passwords are encrypted using BCrypt
- Role-based access control (RBAC)
- CORS can be configured in `SecurityConfig.java`

## 🌐 Deployment

### Free Hosting Options

#### 1. **Railway** (Recommended)
- **Database**: Railway provides MySQL addon
- **Deployment**: Connect your GitHub repo
- **URL**: https://railway.app

#### 2. **Render**
- **Database**: Render PostgreSQL (or external MySQL)
- **Deployment**: Connect GitHub, auto-deploy
- **URL**: https://render.com

#### 3. **Heroku** (Free tier discontinued, but still popular)
- **Database**: Heroku Postgres or ClearDB MySQL
- **Deployment**: Git push to Heroku
- **URL**: https://heroku.com

#### 4. **Fly.io**
- **Database**: External MySQL or PostgreSQL
- **Deployment**: CLI-based deployment
- **URL**: https://fly.io

#### 5. **Oracle Cloud (Always Free)**
- **Database**: MySQL on Oracle Cloud
- **Deployment**: VM-based deployment
- **URL**: https://cloud.oracle.com

### Deployment Steps (Railway Example)

1. **Create account** on Railway
2. **Create new project** → Deploy from GitHub
3. **Add MySQL service** → Get connection string
4. **Set environment variables**:
   - `SPRING_DATASOURCE_URL`
   - `SPRING_DATASOURCE_USERNAME`
   - `SPRING_DATASOURCE_PASSWORD`
   - `JWT_SECRET`
   - `JWT_EXPIRATION`
5. **Deploy** → Railway will build and run your app

### Environment Variables for Production

```bash
SPRING_DATASOURCE_URL=jdbc:mysql://host:port/database
SPRING_DATASOURCE_USERNAME=your_username
SPRING_DATASOURCE_PASSWORD=your_password
JWT_SECRET=your-secret-key-256-bits-minimum
JWT_EXPIRATION=86400000
SERVER_PORT=8080
```

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👤 Author

Your Name - [@yourusername](https://github.com/yourusername)

## 🙏 Acknowledgments

- Spring Boot team
- Spring Security team
- All contributors

---

⭐ If you find this project helpful, please give it a star!
