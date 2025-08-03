package org.example.BehaviouralDP.ChainOfResp;

public class Request {
    private String user;
    private String role;
    private String rateLimter;
    private String requestType;

    public Request(String user, String role, String rateLimter, String requestType) {
        this.user = user;
        this.role = role;
        this.rateLimter = rateLimter;
        this.requestType = requestType;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRateLimter() {
        return rateLimter;
    }

    public void setRateLimter(String rateLimter) {
        this.rateLimter = rateLimter;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    @Override
    public String toString() {
        return "Request{" +
                "user='" + user + '\'' +
                ", role='" + role + '\'' +
                ", rateLimter='" + rateLimter + '\'' +
                ", requestType='" + requestType + '\'' +
                '}';
    }
}
