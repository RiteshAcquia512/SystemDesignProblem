package org.example.BehaviouralDP.ChainOfResp;

public abstract class RequestHandler {
    protected RequestHandler nextHandler;

    public void setNextHandler(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleRequest(Request request);

//    protected void passToNext(String request) {
//        if (nextHandler != null) {
//            nextHandler.handleRequest(request);
//        } else {
//            System.out.println("No handler available for request: " + request);
//        }
//    }
}
