package org.example.StackOverFlow2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class StackOverFlow {

    // Singleton instance
    private static StackOverFlow instance;
    private final Map<String, User> users;
    private final Map<String, Question> questions;
    private final Map<String, Answer> answers;
    private final Map<String, Tag> tags;

    private StackOverFlow() {
        // Constructor can be used for initialization if needed
        users = new ConcurrentHashMap<>();
        questions = new ConcurrentHashMap<>();
        answers = new ConcurrentHashMap<>();
        tags = new ConcurrentHashMap<>();
    }

    public static StackOverFlow getInstance() {
        if (instance == null) {
            instance = new StackOverFlow();
        }
        return instance;
    }

    public Question postQuestion(String userId, String title, String content, List<String> questionTags) {
        User author = users.get(userId);
        List<Tag> tagList = new ArrayList<>();
        for (String qTag: questionTags) {
            Tag tag = tags.getOrDefault(qTag, new Tag(qTag));
            tagList.add(tag);
            tags.put(tag.getTagId(), tag);
        }
        Question question = new Question( title, content,author, tagList);
        questions.put(question.getQuestionId(), question);
        author.increaseReputation(Reputation.QUESTION);
        return question;
    }

    public Answer postAnswer(String userId, String content, String questionId) {
        User author = users.get(userId);
        Question question = questions.get(questionId);
        if (question == null) {
            throw new IllegalArgumentException("Question not found");
        }
        Answer answer = new Answer(content, author, question);
        answers.put(answer.getAnswerId(), answer);
        question.addAnswer(answer);
        author.increaseReputation(Reputation.ANSWER);
        return answer;

    }

    public User createUser(String name, String email) {
        User user = new User( name, email);
        users.put(user.getUserId(), user);
        System.out.println("User List: " + users);
        return user;
    }

    public Comment addComment(String userId, Commentable commentable, String content){
        User author = users.get(userId);
        if (author == null) {
            throw new IllegalArgumentException("User not found");
        }
        Comment comment = new Comment(content, author);
        commentable.addComment(comment);
        return comment;
    }

    public void upVote(Voteable voteable) {
        voteable.upVote();
    }

    public void downVote(Voteable voteable) {
        voteable.downVote();
    }


    public int userReputation(User user) {
        return user.getReputation();
    }

    public List<Question> searchQuestions(String query) {
        return questions.values().stream()
                .filter(q -> q.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                        q.getContent().toLowerCase().contains(query.toLowerCase()) ||
                        q.getTags().stream().anyMatch(t -> t.getName().equalsIgnoreCase(query)))
                .collect(Collectors.toList());
    }

    public List<Question> getQuestionsByUser(String userId) {
        User user = users.get(userId);
        return questions.values().stream()
                .filter(q -> q.getUser().equals(user))
                .toList();
    }
}
