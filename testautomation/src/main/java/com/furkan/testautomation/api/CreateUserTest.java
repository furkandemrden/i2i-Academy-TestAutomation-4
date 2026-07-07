package com.furkan.testautomation.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest {

    public static void main(String[] args) {

        String body = """
                {
                    "title":"Test Automation",
                    "body":"REST Assured Homework",
                    "userId":1
                }
                """;

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("https://jsonplaceholder.typicode.com/posts");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println(response.getBody().asPrettyString());

        if(response.getStatusCode()==201){
            System.out.println("POST Test Passed");
        }else{
            System.out.println("POST Test Failed");
        }

    }
}