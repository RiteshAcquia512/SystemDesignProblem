package org.example.StackOverFlow2;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Answer implements Commentable, Voteable {
    private String answerId;
    private String content;
    private User user;
    private int voteCount;
    private List<Comment> comments;
    private Question question; // Reference to the question this answer belongs to
    private Date createdAt;

    public Answer(String content, User user, Question question) {
        this.answerId = UUID.randomUUID().toString();
        this.content = content;
        this.user = user;
        this.voteCount = 0; // Default vote count is 0
        this.comments = new ArrayList<>(); // Initialize comments to null
        this.createdAt = new Date(); // Automatically set the creation date to now
        this.question = question; // Set the question this answer belongs to
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public String getAnswerId() {
        return answerId;
    }

    public void setAnswerId(String answerId) {
        this.answerId = answerId;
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

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    @Override
    public String toString() {
        return "Answer{" +
                "answerId=" + answerId +
                ", content='" + content + '\'' +
                ", user=" + user +
                ", voteCount=" + voteCount +
                ", comments=" + comments +
                ", createdAt=" + createdAt +
                '}';
    }

    @Override
    public void addComment(Comment comment) {
        if (comment != null) {
            comments.add(comment);
            user.increaseReputation(Reputation.COMMENT); // Assuming COMMENT is a valid enum value
            System.out.println("Comment added: " + comment);
        } else {
            System.out.println("Comment cannot be null");
        }
    }

    @Override
    public Comment getComment(Long commentId) {
        for (Comment comment:comments) {
            if (comment.getCommentId().equals(commentId)) {
                return comment;
            }
        }

        return null;
    }

    @Override
    public void upVote() {
        voteCount++;
        user.increaseReputation(Reputation.UPVOTE); // Assuming VOTE is a valid enum value
        System.out.println("Upvoted! Current vote count: " + voteCount);

    }

    @Override
    public void downVote() {
        if (voteCount > 0) {
            voteCount--;
            user.increaseReputation(Reputation.DOWNVOTE); // Assuming VOTE is a valid enum value
            System.out.println("Downvoted! Current vote count: " + voteCount);
        } else {
            System.out.println("Cannot downvote, vote count is already zero.");
        }

    }
}
