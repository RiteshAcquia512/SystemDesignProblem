package org.example.StackOverFlow;

import java.util.Date;

public class Comment {
    // 	commentId, des, userId, createdDate
    private String commentId;
    private String description;
    private String userId;
    private String createdDate;


    public Comment(String commentId, String description, String userId) {
        this.commentId = commentId;
        this.description = description;
        this.userId = userId;
        this.createdDate = new Date().toString();
    }

    public String getCommentId() {
        return commentId;
    }

    public void setCommentId(String commentId) {
        this.commentId = commentId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "commentId='" + commentId + '\'' +
                ", description='" + description + '\'' +
                ", userId='" + userId + '\'' +
                ", createdDate='" + createdDate + '\'' +
                '}';
    }
}
