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

## 📁 Project Structure

```
JEWELLERY-WEBSITE/
├── Jewellery-website-backend-main/     # Spring Boot Backend
│   ├── src/main/java/com/jewellery/
│   │   ├── config/                     # Configuration classes
│   │   ├── controller/                  # REST controllers
│   │   ├── model/                      # Entity classes
│   │   ├── repository/                  # Data access layer
│   │   ├── service/                    # Business logic
│   │   └── Jwt/                       # JWT authentication
│   └── src/main/resources/
│       └── application.properties      # Database configuration
├── JEWELLER-WEBSITE-frontend-main/     # React Frontend
│   ├── src/
│   │   ├── components/                 # React components
│   │   ├── pages/                      # Page components
│   │   ├── services/                   # API services
│   │   └── images/                     # Static images
│   └── public/                         # Public assets
└── README.md
```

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

## 🔧 Configuration

### Database Configuration
Update `application-dev.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/dummy_db2
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### API Configuration
The backend API runs on port 8080 by default. Update the frontend API base URL in the React services if needed.

## 📚 API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `GET /api/auth/profile` - Get user profile

### Products
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Categories
- `GET /api/categories` - Get all categories
- `POST /api/categories` - Create new category

### Favorites
- `GET /api/favorites` - Get user favorites
- `POST /api/favorites` - Add to favorites
- `DELETE /api/favorites/{id}` - Remove from favorites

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

## 🐛 Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Ensure MySQL is running
   - Check database credentials in `application-dev.properties`
   - Verify database `dummy_db2` exists

2. **Port Already in Use**
   - Change backend port in `application-dev.properties`
   - Change frontend port by setting `PORT=3001` before `npm start`

3. **CORS Issues**
   - Backend CORS is configured for `http://localhost:3000`
   - Update CORS configuration if using different frontend URL

4. **JWT Token Issues**
   - Check JWT secret in backend configuration
   - Ensure proper token format in requests

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Kalyan Pologi**
- GitHub: [@kalyan-pologi](https://github.com/kalyan-pologi)

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- React team for the amazing frontend library
- MySQL for the reliable database system
- All contributors and supporters

---

⭐ **Star this repository if you found it helpful!**