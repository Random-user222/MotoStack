# 🏍️ MotoStack

MotoStack is a robust E-commerce REST API built with **Spring Boot**, designed for motorcycle enthusiasts. It manages a dual-inventory system for both motorcycles and riding gear, featuring automated order processing and customer loyalty tracking.

## 🚀 Key Features

* **Dual Catalog Management**: Specialized endpoints for both Motorcycle Brands and Equipment Brands.
* **Smart Order System**: 
    * Automated stock deduction upon purchase.
    * Validation to prevent orders when stock is insufficient.
* **Customer Loyalty Tracking**: Automatically increments a `totalItemsBought` counter for users after every successful order.
* **Order History**: Dedicated tracking to view a complete history of orders filtered by User ID.
* **Status Management**: Update and track order progress (e.g., PENDING, SHIPPED, DELIVERED).
* **API Documentation**: Fully interactive documentation using **Swagger UI**.

## 🛠️ Tech Stack

* **Language**: Java 21
* **Framework**: Spring Boot 3.x
* **Database**: Spring Data JPA (MySQL/PostgreSQL)
* **Tooling**: Lombok, Maven, MapStruct (optional)
* **Documentation**: SpringDoc OpenAPI (Swagger)

## 📋 API Overview

### 👤 Users
- `POST /api/users` - Register a new customer.
- `GET /api/users/{id}` - Retrieve user profile and loyalty stats.
- `GET /api/orders/users/{userId}/history` - **Order History Tracking** for a specific user.

### 📦 Brands (Inventory)
- `GET /api/motorcycles/brands` - List all motorcycle manufacturers.
- `GET /api/equipment/brands` - List all gear/apparel brands.

### 🛒 Orders
- `POST /api/orders` - Place a new order (triggers stock update & loyalty counter).
- `PUT /api/orders/{id}/status` - Update the shipping status of an order.

## ⚙️ Installation & Setup

1. **Clone the repository**:
   ```bash
   git clone [https://github.com/Random-user222/MotoStack.git](https://github.com/Random-user222/MotoStack.git)
