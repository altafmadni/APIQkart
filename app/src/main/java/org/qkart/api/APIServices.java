package org.qkart.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class APIServices {
    
    public void getProducts() {
        // Define base URI and Path
        RestAssured.baseURI = "https://crio-qkart-frontend-qa.vercel.app/";
        // RestAssured.basePath = "/api/v1/products";

        // Create the request
        RequestSpecification http = RestAssured.given();
        
        // Execute the GET request
        Response res = http.get();

        // Print results to the console
        int statusCode = res.getStatusCode();
        System.out.println("Status Code: " + statusCode);
        
        if (statusCode == 200) {
            System.out.println("Success! Products fetched.");
            // System.out.println(res.getBody().asPrettyString());
        } else {
            System.out.println("Failure. API returned: " + statusCode);
        }
    }

    public void getAPITask(){
        //Base URI
        RestAssured.baseURI = "https://qkart-qa-backend.labs.crio.do";
        RestAssured.basePath = "/api/v1/products";

        //create a request 
        RequestSpecification http = RestAssured.given();

        //get the response
        Response response1 = http.get();

        int statusCode = response1.getStatusCode();

        System.out.println("Status code is: " + statusCode);

        if(statusCode == 200){
            System.out.println("success");
        }
        else{
            System.out.println("Failed");
        }
    }

    public void getwithParams(){
        RestAssured.baseURI = "https://qkart-qa-backend.labs.crio.do";
        RestAssured.basePath = "/api/v1/products/search?value=book";

        RequestSpecification httpsWithParam = RestAssured.given().queryParam("value", "book");

        Response response2 = httpsWithParam.get();

        int statusCode = response2.getStatusCode();
        System.out.println("Status Code: " + statusCode);

        if(statusCode == 200){
            System.out.println("Success");
        }
        else{
            System.out.println("Failed");
        }
    }
}