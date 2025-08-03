package org.example.StackOverFlow2;

public enum Reputation {
    QUESTION(10),
    ANSWER(5),
    COMMENT(2),
    UPVOTE(1),
    DOWNVOTE(-1);
    private final int points;

    Reputation(int points) {
        this.points = points;
    }

    public int getPoints() {
        return points;
    }
}
