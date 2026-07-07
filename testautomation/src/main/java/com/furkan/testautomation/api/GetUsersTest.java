package com.furkan.testautomation.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetUsersTest {

    public static void main(String[] args) {

        Response response = RestAssured
                .given()
                .when()
                .get("https://jsonplaceholder.typicode.com/users");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println(response.getBody().asPrettyString());

        if(response.getStatusCode()==200){
            System.out.println("GET Test Passed");
        }else{
            System.out.println("GET Test Failed");
        }

    }
}