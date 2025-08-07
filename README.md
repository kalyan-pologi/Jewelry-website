# 💎 Jewellery Website

A full-stack e-commerce jewellery website built with Spring Boot backend and React frontend, featuring JWT authentication, product management, and a modern user interface.

## 🚀 Features

### Backend (Spring Boot)
- **JWT Authentication** - Secure user login and registration
- **Product Management** - CRUD operations for jewellery products
- **Category Management** - Organize products by categories
- **User Management** - User registration, login, and profile management
- **Favorites System** - Users can add products to favorites
- **RESTful API** - Well-structured REST endpoints
- **Swagger Documentation** - API documentation with Springfox
- **MySQL Database** - Persistent data storage
- **Spring Security** - Secure authentication and authorization

### Frontend (React)
- **Modern UI/UX** - Beautiful and responsive design
- **Product Catalog** - Browse and search jewellery products
- **User Dashboard** - Personal account management
- **Shopping Cart** - Add items and manage cart
- **Favorites** - Save and view favorite products
- **Responsive Design** - Works on desktop, tablet, and mobile
- **Real-time Updates** - Dynamic content updates

## 🛠️ Tech Stack

### Backend
- **Java 11**
- **Spring Boot 2.7.4**
- **Spring Security**
- **Spring Data JPA**
- **MySQL Database**
- **JWT (JSON Web Tokens)**
- **Maven**
- **Swagger/Springfox**

### Frontend
- **React.js**
- **JavaScript (ES6+)**
- **CSS3**
- **HTML5**
- **npm**


## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Node.js 14 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

### Backend Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/kalyan-pologi/Jewelry-website.git
   cd Jewelry-website/Jewellery-website-backend-main
   ```

2. **Configure Database**
   - Create a MySQL database named `dummy_db2`
   - Update database credentials in `src/main/resources/application-dev.properties`

3. **Run the Spring Boot application**
   ```bash
   mvn spring-boot:run
   ```
   The backend will start on `http://localhost:8080`

4. **Access API Documentation**
   - Swagger UI: `http://localhost:8080/swagger-ui/`
   - API Endpoints: `http://localhost:8080/api/`

### Frontend Setup

1. **Navigate to frontend directory**
   ```bash
   cd JEWELLER-WEBSITE-frontend-main
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Start the React development server**
   ```bash
   npm start
   ```
   The frontend will start on `http://localhost:3000`


### API Configuration
The backend API runs on port 8080 by default. Update the frontend API base URL in the React services if needed.


## 🔐 Security Features

- **JWT Authentication** - Secure token-based authentication
- **Password Encryption** - BCrypt password hashing
- **CORS Configuration** - Cross-origin resource sharing
- **Input Validation** - Request validation and sanitization
- **Error Handling** - Comprehensive error responses

## 🎨 Frontend Features

- **Responsive Design** - Mobile-first approach
- **Modern UI Components** - Clean and intuitive interface
- **State Management** - React hooks for state management
- **API Integration** - RESTful API communication
- **Form Validation** - Client-side form validation
- **Loading States** - User-friendly loading indicators
