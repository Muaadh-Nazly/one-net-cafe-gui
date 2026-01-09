# Test Directory

This directory contains the JUnit test suite and validation utilities for the Internet Café Inventory Management System.

## 📁 Structure

```
Test/
├── com/example/cw_test_1601/
│   ├── InputsTest.java          # Input validation test cases
│   └── LoginTest.java           # Login functionality tests
└── [Test validators]
    ├── AIDValidator.java        # Add Item Details validator
    └── LoginValidator.java      # Login validator
```

## 🧪 Test Coverage

### Input Validation Tests (`InputsTest.java`)

Comprehensive test suite covering all input validation scenarios:

#### Item Code Validation
- ✅ Valid 3-digit codes (e.g., "001", "004")
- ❌ Invalid codes with letters (e.g., "C001")
- ❌ Empty codes

#### Item Name Validation
- ✅ Valid names (e.g., "Speaker")
- ❌ Names exceeding 20 characters
- ❌ Empty names

#### Brand Validation
- ✅ Valid brands (e.g., "Samsung")
- ❌ Brands exceeding 20 characters
- ❌ Empty brands

#### Price Validation
- ✅ Valid decimal prices (e.g., "4500.9")
- ❌ Non-numeric prices (e.g., "Two")
- ❌ Empty prices

#### Quantity Validation
- ✅ Valid integer quantities (e.g., "45")
- ❌ Non-numeric quantities (e.g., "fourteen")
- ❌ Empty quantities

#### Category Validation
- ✅ Valid categories (e.g., "Speakers")
- ❌ Categories exceeding 20 characters
- ❌ Empty categories

#### Date Validation
- ✅ Valid dates (e.g., "2023-05-03")
- ❌ Invalid months (e.g., "2023-13-03")
- ❌ Invalid days (e.g., "2023-12-32")
- ❌ Future dates (e.g., "2025-12-31")
- ❌ Empty dates

#### Image Path Validation
- ✅ Valid image paths with supported formats (.jpg, .jpeg, .png)
- ❌ Invalid image formats (e.g., .gif)
- ❌ Empty image paths

### Login Tests (`LoginTest.java`)

Tests for authentication functionality:
- Valid credentials
- Invalid username
- Invalid password
- Edge cases

## 🚀 Running Tests

### Using Maven
```bash
mvn test
```

### Using IDE
- **IntelliJ IDEA:** Right-click on test class → Run
- **Eclipse:** Right-click → Run As → JUnit Test
- **VS Code:** Use Java Test Runner extension

### Running Specific Tests
```bash
mvn test -Dtest=InputsTest
mvn test -Dtest=LoginTest
```

## 📊 Test Results

All tests should pass with:
- ✅ **Input Validation:** 20+ test cases
- ✅ **Login Tests:** Multiple scenarios
- ✅ **Edge Cases:** Boundary conditions covered

## 🔍 Validator Classes

### `AIDValidator.java`
Contains validation methods for Add Item Details form:
- `validateCode(String code)`
- `validateName(String name)`
- `validateBrand(String brand)`
- `validatePrice(String price)`
- `validateQuantity(String quantity)`
- `validateCategory(String category)`
- `validateDate(String date)`
- `validateImagePath(String imagePath)`

### `LoginValidator.java`
Contains validation methods for login functionality:
- Username validation
- Password validation
- Credential matching

## 📝 Test Best Practices

1. **Test Naming:** Descriptive names indicating what is being tested
2. **Arrange-Act-Assert:** Clear test structure
3. **Edge Cases:** Testing boundary conditions
4. **Negative Tests:** Ensuring invalid inputs are rejected
5. **Isolation:** Each test is independent

## 🎯 Coverage Goals

- ✅ **Unit Tests:** All validation methods
- ✅ **Integration Tests:** Login flow
- ✅ **Edge Cases:** Boundary conditions
- ✅ **Error Handling:** Invalid input scenarios

---

**Note:** These tests ensure the robustness and reliability of the application's input validation and authentication mechanisms.

