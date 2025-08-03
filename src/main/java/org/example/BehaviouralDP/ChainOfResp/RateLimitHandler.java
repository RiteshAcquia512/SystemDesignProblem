package org.example.BehaviouralDP.ChainOfResp;

public class RateLimitHandler extends RequestHandler {

    @Override
    public void handleRequest(Request request) {
        if (request.getRateLimter() == null || request.getRateLimter().isEmpty()) {
            System.out.println("Rate limiting failed: Rate limiter is not defined.");
        } else if (!"enabled".equalsIgnoreCase(request.getRateLimter())) {
            System.out.println("Rate limiting failed: Rate limiter is disabled.");
        } else {
            System.out.println("Rate limiting successful for user: " + request.getUser());
            if (nextHandler != null) {
                nextHandler.handleRequest(request);
            }
        }
    }
}
