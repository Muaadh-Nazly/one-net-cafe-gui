package com.example.cw_test_1601;

import Test.AIDValidator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputsTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    public void validCode() {
        String code = "004";
        boolean expected = true;
        AIDValidator validator = new AIDValidator();
        boolean actual = validator.validateCode(code);
        assertEquals(expected, actual);
    }
    @Test
    public void inValidCode1() {
        String code = "C001";
        boolean expected = false;
        AIDValidator validator = new AIDValidator();
        boolean actual = validator.validateCode(code);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidCode2() {
        String code = "";
        boolean expected = false;
        AIDValidator validator = new AIDValidator();
        boolean actual = validator.validateCode(code);
        assertEquals(expected, actual);
    }

    @Test
    public void validateName(){
        String name = "Speaker";
        boolean expected = true;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateName(name);

        assertEquals(expected, actual);
    }

    @Test
    public void inValidName1(){
        String name = "Speakers with Double Audio";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateName(name);

        assertEquals(expected, actual);
    }

    @Test
    public void inValidNme2(){
        String name = "";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateName(name);
        assertEquals(expected, actual);
    }

    @Test
    public void validBrand(){
        String brand = "Samsung";
        boolean expected = true;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateBrand(brand);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidBrand1(){
        String brand = "Asus Quad Core 5th Generation";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateBrand(brand);
        assertEquals(expected, actual);
    }
    @Test
    public void inValidBrand2(){
        String brand = "";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateBrand(brand);
        assertEquals(expected, actual);
    }


    @Test
    public void validPrice(){
        String price = "4500.9";
        boolean expected = true;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validatePrice(price);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidPrice1(){
        String price = "Two";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validatePrice(price);
        assertEquals(expected, actual);
    }
    @Test
    public void inValidPrice2(){
        String price = "";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validatePrice(price);
        assertEquals(expected, actual);
    }


    @Test
    public void validQuantity(){
        String quantity = "45";
        boolean expected = true;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateQuantity(quantity);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidQuantity1(){
        String quantity = "fourteen";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateQuantity(quantity);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidQuantity2(){
        String quantity = "";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateQuantity(quantity);
        assertEquals(expected, actual);
    }

    @Test
    public void validCategory(){
        String category="Speakers";
        boolean expected = true;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateCategory(category);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidCategory1(){
        String category="Speakers with Double";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateCategory(category);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidCategory2(){
        String category="";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateCategory(category);
        assertEquals(expected, actual);
    }

    @Test
    public void validDate(){
        String date="2023-05-03";
        boolean expected = true;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateDate(date);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidDate1(){
        String date="2023-13-03";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateDate(date);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidaDate2(){
        String date="2023-12-32";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateDate(date);
        assertEquals(expected, actual);
    }
    @Test
    public void inValidaDate3(){
        String date="2025-12-31";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateDate(date);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidaDate4(){
        String date="";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateDate(date);
        assertEquals(expected, actual);
    }

    @Test
    public void validImage(){
        String image="/Users/com/example1/images/download.jpg";
        boolean expected = true;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateImagePath(image);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidImage1(){
        String image="/Users/com/example1/images/download.gif";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateImagePath(image);
        assertEquals(expected, actual);
    }

    @Test
    public void inValidImage2(){
        String image="";
        boolean expected = false;
        AIDValidator aidValidator=new AIDValidator();
        boolean actual = aidValidator.validateImagePath(image);
        assertEquals(expected, actual);
    }


}
