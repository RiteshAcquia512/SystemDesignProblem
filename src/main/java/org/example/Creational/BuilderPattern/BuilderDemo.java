package org.example.Creational.BuilderPattern;

public class BuilderDemo {
    public static void main(String[] args) {
        // Create a Car using the Builder pattern
        HttpRequest request = new HttpRequest.Builder("https://api.example.com/data")
                .setMethod("GET")
                .addHeader("Accept", "application/json")
                .setBody(null)
                .build();

        System.out.println(request);

        HttpRequest req2 = new HttpRequest.Builder("https://api.example.com/data")
                .setMethod("POST")
                .addHeader("Content-Type", "application/json")
                .setBody("{\"key\":\"value\"}")
                .addQueryParam("id", "123")
                .setTimeout(10000)
                .build();

        System.out.println(req2);
    }
}
