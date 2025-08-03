package org.example.BehaviouralDP.ChainOfResp;

public class RequestDemo {
    public static void main(String[] args) {
        // Create a request
        Request request = new Request("user1", "admin", "enabled", "GET");

        // Create handlers
        RequestHandler authHandler = new AuthHandler();
        RequestHandler authorizationHandler = new AuthorizationHandler();
        RequestHandler requestTypeHandler = new RequestTypeHandler();
        RequestHandler rateLimitHandler = new RateLimitHandler();
        // Set up the chain of responsibility

        authHandler.setNextHandler(authorizationHandler);
        authorizationHandler.setNextHandler(requestTypeHandler);
        requestTypeHandler.setNextHandler(rateLimitHandler);

        authHandler.handleRequest(request);
    }
}
