# Video Game Store API

A Spring Boot backend API for an online video game store.

## Description of the Project

The Video Game Store API allows customers to browse video games and gaming accessories, view product categories, 
and filter products by category, price, and subcategory. Administrators can manage products and categories. 
The project builds on an existing e-commerce application using Spring Boot and MySQL. My work focused on implementing 
category management and fixing product search and stock update bugs.


## Features

Authentication
- POST /register — Register a new user.
- POST /login — Log in and receive an authentication token.

Products
- GET /products — Retrieve products with optional search filters.
- GET /products/{id} — Retrieve a specific product.
- POST /products — Create a product (admin).
- PUT /products/{id} — Update a product (admin).
- DELETE /products/{id} — Delete a product (admin).

Categories
- GET /categories — Retrieve all categories.
- GET /categories/{id} — Retrieve a specific category.
- GET /categories/{id}/products — Retrieve products in a category.
- POST /categories — Create a category (admin).
- PUT /categories/{id} — Update a category (admin).
- DELETE /categories/{id} — Delete a category (admin).

Bug fixes and testing
- Removed the featured-only filter from product searches.
- Added the missing stock setter to the product update method.
- Wrote JUnit and Mockito tests for product search and stock updates. 
- Tested API endpoints and role-based authorization using Insomnia.
- Verified that the website successfully retrieves and displays products from the database.

## User Stories

- As a customer, I want to view all available categories so that I can browse products by category
- As an administrator, I want to create, update, and delete categories so that I can manage the store's product organization
- As a customer, I want product searches and filters to return accurate results so that I can find the products I'm looking for
- As an administrator, I want product stock changes to save correctly so that inventory information stays accurate

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>
- MySQL
- Insomnia

### Running the application using PowerShell

From the backend project directory, run:

```powershell
.\mvnw.cmd spring-boot:run
```

### Running the website

1. Open the capstone-client-videogamestore folder in a separate IntelliJ window.
2. Open index.html.
3. Click the browser icon in the editor to launch the website.
4. Keep the Spring Boot backend running on port 8080 while using the website.

### Running unit tests

From the backend project directory, run:

```powershell
.\mvnw.cmd "-Dtest=ProductServiceTest" test
```

### Data and configuration

- Database: videogamestore
- MySQL port: 3306
- Default API port: 8080
- Connection settings: src/main/resources/application.properties

## Technologies Used

- Java 17
- IntelliJ IDEA
- Spring Boot
- MySQL
- JUnit
- Mockito
- Insomnia

## Demo

### Video Game Store
![Homepage](images/homepage.png)

### Category Management
![Get categories](images/categories.png)
![Create category](images/create-category.png)
![Update category](images/update-category.png)

### Product Stock Update
![Stock update](images/stock-update.png)

### Unit Testing
![Passing unit tests](images/unit-tests.png)

## A piece of code I am proud of


```java
public Category update(int categoryId, Category category)
{
    Category existingCat = categoryRepository.findById(categoryId).orElseThrow();

    existingCat.setName(category.getName());
    existingCat.setDescription(category.getDescription());

    return categoryRepository.save(existingCat);
}
```

I chose this method because it helped me understand how the service and repository work together. It retrieves the 
existing category, copies the new information onto it, and saves it while keeping its original ID.

## Future Work

- Implement shopping cart functionality.
- Allow users to view and update their profiles.
- Implement checkout and order processing.
- Add a wishlist feature.
- Allow customers to leave product reviews.

## Resources

- Java YearUp Fall 2026 hub: https://raymaroun.github.io/yearup-java-fall2026/
- Workbook 8 – REST APIs with Spring Boot
- Capstone 3 – E-Commerce API and Site
- VisualHub - https://raymaroun.github.io/yearup-java-fall2026/week-12/index.html#04-inside-your-api

## Author

- Amanda Charles

## Thanks

- Thank you to Raymond for your help over these past 12 weeks
- Thank you all for your attention!
