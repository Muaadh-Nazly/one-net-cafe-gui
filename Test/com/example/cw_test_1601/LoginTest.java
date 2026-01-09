package com.example.cw_test_1601;

import Test.LoginValidator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    public void validLogin(){
        String userName ="The Boss";
        String password ="TheBoss1970";
        boolean expectedOutput=true;
        LoginValidator validator=new LoginValidator();
        boolean actualOutput=validator.validateLogin(userName,password);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void invalidLoginName(){
        String userName ="John Doe";
        String password ="TheBoss1970";
        boolean expectedOutput=false;
        LoginValidator validator=new LoginValidator();
        boolean actualOutput=validator.validateLogin(userName,password);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void invalidLoginPassword(){
        String userName ="The Boss";
        String password ="JohnDoe1790";
        boolean expectedOutput=false;
        LoginValidator validator=new LoginValidator();
        boolean actualOutput=validator.validateLogin(userName,password);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void invalidBoth(){
        String userName ="John Doe";
        String password ="JohnDoe1790";
        boolean expectedOutput=false;
        LoginValidator validator=new LoginValidator();
        boolean actualOutput=validator.validateLogin(userName,password);
        assertEquals(expectedOutput, actualOutput);
    }
}