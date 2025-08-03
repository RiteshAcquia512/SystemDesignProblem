package org.example.StackOverFlow;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Question implements Vote {
    // questionId, title, des, List<Answer>, totalVote, List<Tag>, userId, createdDate
    private String questionId;
    private String title;
    private String description;
    private int totalVote;
    private String userId;
    private String createdDate;
    private List<Tag> tags;
    private List<Answer> answers;

    public Question(String questionId, String title, String description, String userId,
                    List<Tag> tags) {
        this.questionId = questionId;
        this.title = title;
        this.description = description;
        this.totalVote = 0;
        this.userId = userId;
        this.createdDate = new Date().toString();
        this.tags = tags;
        this.answers = new ArrayList<>();
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }

    public void addAnswer(Answer answer){
        if (answer != null) {
            this.answers.add(answer);
            System.out.println("Answer added to question " + questionId);
        } else {
            System.out.println("Cannot add null answer to question " + questionId);
        }
    }

    @Override
    public String toString() {
        return "Question{" +
                "questionId='" + questionId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", totalVote=" + totalVote +
                ", userId='" + userId + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", tags=" + tags +
                ", answers=" + answers +
                '}';
    }

    @Override
    public void upvote() {
        this.totalVote++;
        System.out.println("Question " + questionId + " upvoted. Total votes: " + totalVote);
    }

    @Override
    public void downvote() {
        if (this.totalVote > 0) {
            this.totalVote--;
            System.out.println("Question " + questionId + " downvoted. Total votes: " + totalVote);
        } else {
            System.out.println("Cannot downvote. Total votes are already zero.");
        }
    }
}
