package com.restful.booker.testbase;


import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class TestBase {


        @BeforeClass
        public static void init() {
            RestAssured.baseURI = "https://restful-booker.herokuapp.com";
            RestAssured.basePath = "/booking"; // optional
        }
    }