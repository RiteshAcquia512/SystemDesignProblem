package org.example.StackOverFlow2;

import java.util.Date;
import java.util.UUID;

public class Comment {
    private String commentId;
    private String content;
    private User user; // Assuming a User class exists
    private Date createdAt;

    public Comment(String content,User user) {
        this.commentId = UUID.randomUUID().toString();
        this.content = content;
        this.user = user; // User is not set, can be set later
        this.createdAt = new Date(); // Automatically set the creation date to now
    }

    public String getCommentId() {
        return commentId;
    }

    public void setCommentId(String commentId) {
        this.commentId = commentId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "commentId=" + commentId +
                ", content='" + content + '\'' +
                ", createdAt=" + createdAt +
                ", user=" + (user != null ? user.getUserName() : "No User") +
                '}';
    }
}
