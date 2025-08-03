package org.example.StackOverFlow;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Answer implements Vote {
    // 	answerId, des, List<Comment>, totalVote, createdDate, userId, createdDate
    private String answerId;
    private String description;
    private int totalVote;
    private String userId;
    private String createdDate;
    private List<Comment> comments;

    public Answer(String answerId, String description, String userId) {
        this.answerId = answerId;
        this.description = description;
        this.totalVote = 0;
        this.userId = userId;
        this.createdDate = new Date().toString();
        this.comments = new ArrayList<>();
    }

    public String getAnswerId() {
        return answerId;
    }

    public void setAnswerId(String answerId) {
        this.answerId = answerId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getTotalVote() {
        return totalVote;
    }

    public void setTotalVote(int totalVote) {
        this.totalVote = totalVote;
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

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public void addComment(Comment comment) {
        this.comments.add(comment);
        System.out.println("Comment added to answer with ID: " + answerId);
    }

    @Override
    public String toString() {
        return "Answer{" +
                "answerId='" + answerId + '\'' +
                ", description='" + description + '\'' +
                ", totalVote=" + totalVote +
                ", userId='" + userId + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", comments=" + comments +
                '}';
    }

    @Override
    public void upvote() {
        this.totalVote++;
        System.out.println("Answer with ID: " + answerId + " has been upvoted. Total votes: " + totalVote);
    }

    @Override
    public void downvote() {
        if (this.totalVote > 0) {
            this.totalVote--;
            System.out.println("Answer with ID: " + answerId + " has been downvoted. Total votes: " + totalVote);
        } else {
            System.out.println("Cannot downvote. Total votes are already zero.");
        }
    }
}
