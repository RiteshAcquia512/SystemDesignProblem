package org.example.BehaviouralDP.ChainOfResp;

public class AuthHandler extends RequestHandler{
    @Override
    public void handleRequest(Request request) {
        if (request.getUser() == null || request.getUser().isEmpty()) {
            System.out.println("Authentication failed: User is not authenticated.");
        } else {
            System.out.println("Authentication successful for user: " + request.getUser());
            if (nextHandler != null) {
                nextHandler.handleRequest(request);
            }
        }
    }
}
