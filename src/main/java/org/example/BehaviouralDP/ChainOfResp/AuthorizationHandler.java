package org.example.BehaviouralDP.ChainOfResp;

public class AuthorizationHandler extends RequestHandler {

    @Override
    public void handleRequest(Request request) {
        if (request.getRole() == null || request.getRole().isEmpty()) {
            System.out.println("Authorization failed: User role is not defined.");
        } else if (!"admin".equalsIgnoreCase(request.getRole())) {
            System.out.println("Authorization failed: User does not have admin privileges.");
        } else {
            System.out.println("Authorization successful for user with role: " + request.getRole());
            if (nextHandler != null) {
                nextHandler.handleRequest(request);
            }
        }
    }
}
