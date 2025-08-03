package org.example.StackOverFlow2;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Question implements Voteable, Commentable {
    private String questionId;
    private String title;
    private String content;
    private User user;
    private int voteCount;
    private List<Answer> answers;
    private List<Comment> comments;
    private Date createdAt;
    private List<Tag> tags;

    public Question(String title, String content, User user,List<Tag> tags) {
        this.questionId = UUID.randomUUID().toString();;
        this.title = title;
        this.content = content;
        this.user = user;
        this.voteCount = 0; // Default vote count is 0
        this.createdAt = new Date(); // Automatically set the creation date to now
        this.answers = new ArrayList<>(); // Initialize answers to null
        this.comments = new ArrayList<>(); // Initialize comments to null
        this.tags = tags; // Initialize tags to null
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

    public int getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

    @Override
    public String toString() {
        return "Question{" +
                "questionId=" + questionId +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", user=" + user +
                ", voteCount=" + voteCount +
                ", answers=" + answers +
                ", comments=" + comments +
                ", createdAt=" + createdAt +
                ", tags=" + tags +
                '}';
    }

    @Override
    public void addComment(Comment comment) {
        if (comment != null) {
            this.comments.add(comment);
            // Optionally, you can also increase the reputation of the user who made the comment
            this.user.increaseReputation(Reputation.COMMENT);
            System.out.println("Comment added: " + comment);
        }
    }

    @Override
    public Comment getComment(Long commentId) {
        for (Comment comment : comments) {
            if (comment.getCommentId().equals(commentId)) {
                return comment;
            }
        }
        return null; // Return null if no comment with the given ID is found
    }

    @Override
    public void upVote() {
        this.voteCount++;
        this.user.increaseReputation(Reputation.UPVOTE);
    }

    @Override
    public void downVote() {
        if (this.voteCount > 0) {
            this.voteCount--;
            this.user.increaseReputation(Reputation.DOWNVOTE);
        }
    }

    public void addAnswer(Answer answer) {
        if (answer != null) {
            this.answers.add(answer);
            // Optionally, you can also increase the reputation of the user who provided the answer
            this.user.increaseReputation(Reputation.ANSWER);
            System.out.println("Answer added: " + answer);
        }
    }
}
