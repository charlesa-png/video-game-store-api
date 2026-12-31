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
- Wrote JUnit and Mockito tests for product search and stock updates. Test execution is still pending.

## User Stories

- As a customer, I want to view all available categories so that I can browse products by category
- As an administrator, I want to create, update, and delete categories so that I can manage the store's product organization
- As a customer, I want product searches and filters to return accurate results so that I can find the products I'm looking for
- As an administrator, I want product stock changes to save correctly so that inventory information stays accurate

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/org/yearup/ECommerceApplication.java`. 
5. Right-click inside the file and choose Run 'ECommerceApplication'.
6. Use Insomnia to send API requests to http://localhost:8080.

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

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/menu.png)

![One feature in action](images/feature.png)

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

- Complete application startup and verify the endpoints, permissions, and unit tests.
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
