package org.qkart.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
// import org.testng.annotations.Test;

public class Authorization {
    // @Test
    public void unauthorizedExample(){
        RequestSpecification http = RestAssured.given();

        Response res = http.get("https://postman-echo.com/basic-auth");

        ResponseBody resbody = res.body();

        //convert response body to string
        String responseBody = resbody.asString();

        //Print the body
        System.out.println("Data from Get API - " + responseBody);

        //The out put is unauthorized, we are going to solve this problem into next method.
    }

    public void basicAuthentication(){
        RequestSpecification http = RestAssured.given().auth().basic("postman","password");

        Response res = http.get("https://postman-echo.com/basic-auth");

        ResponseBody resbody = res.body();

        String responseBody = resbody.asString();

        System.out.println("Data from Get API - " + responseBody);
    }

    public void preemptiveAuth(){
        Response respo = RestAssured.given().auth().preemptive().basic("postman", "password").get("https://postman-echo.com/basic-auth");

        String respoBody = respo.body().asString();

        // String respoBody = respobody.asString();

        System.out.println("Data from Get API - " + respoBody);
    }

    public void digestAuth(){
        Response http = RestAssured.given().auth().digest("postman", "password").get("https://postman-echo.com/basic-auth");

        String body = http.body().asString();

        System.out.println("Data from Get API - " + body);
    }
}