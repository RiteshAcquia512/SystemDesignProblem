package org.example.StackOverFlow;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class User {
    //userId, userName, userEmail,List<QuestionsId>, List<AnswerId> , List<CommentId>, score, createdDate
    private String userId;
    private String userName;
    private String userEmail;
    private int score;
    private String createdDate;
    private List<String> questionsId;
    private List<String> answerId;
    private List<String> commentId;

    public User(String userId, String userName, String userEmail) {
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.score = 0;
        this.createdDate = new Date().toString();
        this.questionsId = new ArrayList<>();
        this.answerId = new ArrayList<>();
        this.commentId = new ArrayList<>();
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

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public List<String> getQuestionsId() {
        return questionsId;
    }

    public void setQuestionsId(List<String> questionsId) {
        this.questionsId = questionsId;
    }

    public void addQuestionId(String questionId) {
        this.questionsId.add(questionId);
    }

    public List<String> getAnswerId() {
        return answerId;
    }

    public void setAnswerId(List<String> answerId) {
        this.answerId = answerId;
    }

    public void addAnswerId(String answerId) {
        this.answerId.add(answerId);
    }

    public List<String> getCommentId() {
        return commentId;
    }

    public void setCommentId(List<String> commentId) {
        this.commentId = commentId;
    }

    public void addCommentId(String commentId) {
        this.commentId.add(commentId);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", score=" + score +
                ", createdDate='" + createdDate + '\'' +
                ", questionsId=" + questionsId +
                ", answerId=" + answerId +
                ", commentId=" + commentId +
                '}';
    }
}
