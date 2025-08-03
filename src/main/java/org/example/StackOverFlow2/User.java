package org.example.StackOverFlow2;

import java.util.UUID;

public class User {
    private String userId;
    private String userName;
    private String userEmail;
    private int reputation;

    public User(String userName, String userEmail) {
        this.userId = UUID.randomUUID().toString();;
        this.userName = userName;
        this.userEmail = userEmail;
        this.reputation = 0;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public int getReputation() {
        return reputation;
    }

    public void setReputation(int reputation) {
        this.reputation = reputation;
    }

    // q-> 10, ans->5, comment->2, vote->1
    public void increaseReputation(Reputation reputationType) {
        System.out.println("Increasing reputation for user: " + userName + " by " + reputationType.getPoints());
        this.reputation += reputationType.getPoints();
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", reputation=" + reputation +
                '}';
    }
}
