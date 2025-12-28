package org.qkart.api;

// import org.testng.annotations.Test;

public class App {
    
    public static void main(String[] args) {
        System.out.println("Starting QKart API Client...");
        
        // Initialize the new service class
        //APIServices api = new APIServices();
        
        // Call the method
        // api.getProducts();
        // api.getAPITask();
        // api.getwithParams();

        //Authentication and authorization
        Authorization auth = new Authorization();
        // auth.unauthorizedExample();
        // auth.basicAuthentication();
        // auth.preemptiveAuth();
        auth.digestAuth();
    }
}
