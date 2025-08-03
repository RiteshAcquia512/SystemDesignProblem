package org.example.BehaviouralDP.ChainOfResp;

public class RequestTypeHandler extends RequestHandler {

    @Override
    public void handleRequest(Request request) {
        if (request.getRequestType() == null || request.getRequestType().isEmpty()) {
            System.out.println("Request type is not defined.");
        } else if (!"GET".equalsIgnoreCase(request.getRequestType()) && !"POST".equalsIgnoreCase(request.getRequestType())) {
            System.out.println("Unsupported request type: " + request.getRequestType());
        } else {
            System.out.println("Processing request of type: " + request.getRequestType());
            if (nextHandler != null) {
                nextHandler.handleRequest(request);
            }
        }
    }
}
